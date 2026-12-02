package com.example.data

import androidx.compose.runtime.Immutable
import com.example.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

@Immutable
data class RemoteUpdateInfo(
    val versionCode: Int,
    val versionName: String,
    val releaseUrl: String,
    val notes: String,
)

sealed interface UpdateCheckState {
    data object Idle : UpdateCheckState
    data object Checking : UpdateCheckState
    data object NoRepoConfigured : UpdateCheckState
    data class UpToDate(val currentVersion: String) : UpdateCheckState
    data class UpdateAvailable(val info: RemoteUpdateInfo) : UpdateCheckState
    data class Error(val message: String) : UpdateCheckState
}

object UpdateChecker {

    private val repoRegex = Regex("^[A-Za-z0-9_.-]+/[A-Za-z0-9_.-]+$")

    fun isValidRepoFormat(repo: String): Boolean = repoRegex.matches(repo.trim())

    suspend fun checkLatestRelease(rawRepo: String): UpdateCheckState = withContext(Dispatchers.IO) {
        val repo = rawRepo.trim()
        if (repo.isEmpty()) return@withContext UpdateCheckState.NoRepoConfigured
        if (!isValidRepoFormat(repo)) {
            return@withContext UpdateCheckState.Error("Formato inválido. Usa usuario/repositorio.")
        }

        val currentCode = BuildConfig.VERSION_CODE
        val currentName = BuildConfig.VERSION_NAME

        // Uses GitHub's /releases/latest/download/ redirect so it works with every versioned tag (v2.0.1, v2.1.0, etc.)
        val manifestUrl = "https://github.com/$repo/releases/latest/download/version.json"
        val manifestResult = runCatching { fetchJson(manifestUrl) }.getOrNull()

        if (manifestResult != null) {
            val remoteCode = manifestResult.optInt("versionCode", -1)
            val remoteName = manifestResult.optString("versionName", "").ifBlank { "nueva" }
            val releaseUrl = sanitizeGithubUrl(
                manifestResult.optString("releaseUrl", ""),
                fallback = "https://github.com/$repo/releases/latest",
            )
            val notes = manifestResult.optString(
                "notes",
                "Hay una nueva versión compilada y validada lista en GitHub Releases.",
            )

            return@withContext if (remoteCode > currentCode) {
                UpdateCheckState.UpdateAvailable(
                    RemoteUpdateInfo(
                        versionCode = remoteCode,
                        versionName = remoteName,
                        releaseUrl = releaseUrl,
                        notes = notes,
                    )
                )
            } else {
                UpdateCheckState.UpToDate(currentName)
            }
        }

        // Fallback to GitHub public Releases API if version.json doesn't exist yet
        val apiUrl = "https://api.github.com/repos/$repo/releases/latest"
        val apiResult = runCatching { fetchJson(apiUrl) }.getOrNull()
        if (apiResult != null) {
            val tagOrTitle = apiResult.optString("name", "").ifBlank {
                apiResult.optString("tag_name", "")
            }
            val htmlUrl = sanitizeGithubUrl(
                apiResult.optString("html_url", ""),
                fallback = "https://github.com/$repo/releases",
            )
            val remoteVersion = Regex("""v?(\d+\.\d+(?:\.\d+)?)""")
                .find(tagOrTitle)?.groupValues?.getOrNull(1)
            val isNewer = remoteVersion != null && isSemanticVersionNewer(remoteVersion, currentName)

            return@withContext if (isNewer) {
                UpdateCheckState.UpdateAvailable(
                    RemoteUpdateInfo(
                        versionCode = currentCode + 1,
                        versionName = remoteVersion,
                        releaseUrl = htmlUrl,
                        notes = "Nueva release publicada en GitHub.",
                    )
                )
            } else {
                UpdateCheckState.UpToDate(currentName)
            }
        }

        UpdateCheckState.Error("No se pudo comprobar (sin conexión o repositorio privado).")
    }

    private fun fetchJson(urlStr: String): JSONObject? {
        val conn = (URL(urlStr).openConnection() as HttpURLConnection).apply {
            requestMethod = "GET"
            connectTimeout = 7000
            readTimeout = 7000
            instanceFollowRedirects = true
            setRequestProperty("Accept", "application/json")
            setRequestProperty("User-Agent", "AcademiaRAG-Android/${BuildConfig.VERSION_NAME}")
        }
        return try {
            if (conn.responseCode in 200..299) {
                val body = conn.inputStream.bufferedReader().use { it.readText() }
                JSONObject(body)
            } else {
                null
            }
        } finally {
            conn.disconnect()
        }
    }

    private fun sanitizeGithubUrl(candidate: String, fallback: String): String {
        return if (candidate.startsWith("https://github.com/")) candidate else fallback
    }

    private fun isSemanticVersionNewer(remote: String, local: String): Boolean {
        val rParts = remote.split(".").map { it.toIntOrNull() ?: 0 }
        val lParts = local.split(".").map { it.toIntOrNull() ?: 0 }
        val maxLen = maxOf(rParts.size, lParts.size)
        for (i in 0 until maxLen) {
            val r = rParts.getOrElse(i) { 0 }
            val l = lParts.getOrElse(i) { 0 }
            if (r != l) return r > l
        }
        return false
    }
}
