package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.AnimationSpeed
import com.example.model.AppThemeMode
import com.example.model.DepthLevel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.courseDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "rag_academy_v2_progress"
)

data class PersistedCourseProgress(
    val currentStep: Int = 0,
    val visitedSteps: Set<Int> = setOf(0),
    val xpPoints: Int = 25,
    val awardedXpEvents: Set<String> = setOf("visit_0"),
    val bestExamScore: Int = 0,
    val examAnswers: Map<Int, Int> = emptyMap(),
    val themeMode: AppThemeMode = AppThemeMode.CYBER_DARK,
    val depthLevel: DepthLevel = DepthLevel.INTERMEDIATE,
    val animationSpeed: AnimationSpeed = AnimationSpeed.X1_0,
    val soundEffectsEnabled: Boolean = true,
    val examTimerEnabled: Boolean = false,
    val githubRepo: String = "",
    val autoCheckUpdates: Boolean = true,
)

class CourseProgressStore(private val context: Context) {

    private object Keys {
        val CURRENT_STEP = intPreferencesKey("current_step")
        val VISITED_STEPS = stringPreferencesKey("visited_steps")
        val XP_POINTS = intPreferencesKey("xp_points")
        val XP_EVENTS = stringPreferencesKey("xp_events")
        val BEST_EXAM_SCORE = intPreferencesKey("best_exam_score")
        val EXAM_ANSWERS = stringPreferencesKey("exam_answers")
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val DEPTH_LEVEL = stringPreferencesKey("depth_level")
        val ANIM_SPEED = stringPreferencesKey("anim_speed")
        val SOUND_ENABLED = booleanPreferencesKey("sound_enabled")
        val EXAM_TIMER_ENABLED = booleanPreferencesKey("exam_timer_enabled")
        val GITHUB_REPO = stringPreferencesKey("github_repo")
        val AUTO_CHECK_UPDATES = booleanPreferencesKey("auto_check_updates")
    }

    val progressFlow: Flow<PersistedCourseProgress> = context.courseDataStore.data.map { prefs ->
        val step = (prefs[Keys.CURRENT_STEP] ?: 0).coerceIn(0, RagCourseRepository.modules.lastIndex)
        val visited = prefs[Keys.VISITED_STEPS]
            ?.split(",")
            ?.mapNotNull { it.toIntOrNull() }
            ?.toSet()
            ?.plus(0)
            ?.plus(step)
            ?: setOf(0, step)

        val events = prefs[Keys.XP_EVENTS]
            ?.split("|")
            ?.filter { it.isNotBlank() }
            ?.toSet()
            ?.plus("visit_0")
            ?: setOf("visit_0")

        val answersMap = prefs[Keys.EXAM_ANSWERS]
            ?.split(",")
            ?.mapNotNull { entry ->
                val parts = entry.split(":")
                if (parts.size == 2) {
                    val q = parts[0].toIntOrNull()
                    val a = parts[1].toIntOrNull()
                    if (q != null && a != null) q to a else null
                } else {
                    null
                }
            }
            ?.toMap()
            ?: emptyMap()

        val theme = prefs[Keys.THEME_MODE]?.let { raw ->
            AppThemeMode.entries.firstOrNull { it.name == raw }
        } ?: AppThemeMode.CYBER_DARK

        val depth = prefs[Keys.DEPTH_LEVEL]?.let { raw ->
            DepthLevel.entries.firstOrNull { it.name == raw }
        } ?: DepthLevel.INTERMEDIATE

        val speed = prefs[Keys.ANIM_SPEED]?.let { raw ->
            AnimationSpeed.entries.firstOrNull { it.name == raw }
        } ?: AnimationSpeed.X1_0

        PersistedCourseProgress(
            currentStep = step,
            visitedSteps = visited,
            xpPoints = prefs[Keys.XP_POINTS] ?: 25,
            awardedXpEvents = events,
            bestExamScore = prefs[Keys.BEST_EXAM_SCORE] ?: 0,
            examAnswers = answersMap,
            themeMode = theme,
            depthLevel = depth,
            animationSpeed = speed,
            soundEffectsEnabled = prefs[Keys.SOUND_ENABLED] ?: true,
            examTimerEnabled = prefs[Keys.EXAM_TIMER_ENABLED] ?: false,
            githubRepo = prefs[Keys.GITHUB_REPO] ?: "",
            autoCheckUpdates = prefs[Keys.AUTO_CHECK_UPDATES] ?: true,
        )
    }

    suspend fun saveProgress(
        step: Int,
        visited: Set<Int>,
        xpPoints: Int,
        xpEvents: Set<String>,
    ) {
        context.courseDataStore.edit { prefs ->
            prefs[Keys.CURRENT_STEP] = step
            prefs[Keys.VISITED_STEPS] = visited.sorted().joinToString(",")
            prefs[Keys.XP_POINTS] = xpPoints
            prefs[Keys.XP_EVENTS] = xpEvents.sorted().joinToString("|")
        }
    }

    suspend fun saveExamState(
        answers: Map<Int, Int>,
        bestScore: Int,
        xpPoints: Int,
        xpEvents: Set<String>,
    ) {
        context.courseDataStore.edit { prefs ->
            prefs[Keys.EXAM_ANSWERS] = answers.entries.joinToString(",") { "${it.key}:${it.value}" }
            prefs[Keys.BEST_EXAM_SCORE] = bestScore
            prefs[Keys.XP_POINTS] = xpPoints
            prefs[Keys.XP_EVENTS] = xpEvents.sorted().joinToString("|")
        }
    }

    suspend fun saveThemeMode(mode: AppThemeMode) {
        context.courseDataStore.edit { it[Keys.THEME_MODE] = mode.name }
    }

    suspend fun saveDepthLevel(level: DepthLevel) {
        context.courseDataStore.edit { it[Keys.DEPTH_LEVEL] = level.name }
    }

    suspend fun saveAnimationSpeed(speed: AnimationSpeed) {
        context.courseDataStore.edit { it[Keys.ANIM_SPEED] = speed.name }
    }

    suspend fun saveSoundEnabled(enabled: Boolean) {
        context.courseDataStore.edit { it[Keys.SOUND_ENABLED] = enabled }
    }

    suspend fun saveExamTimerEnabled(enabled: Boolean) {
        context.courseDataStore.edit { it[Keys.EXAM_TIMER_ENABLED] = enabled }
    }

    suspend fun saveGithubRepo(repo: String) {
        context.courseDataStore.edit { it[Keys.GITHUB_REPO] = repo.trim() }
    }

    suspend fun saveAutoCheckUpdates(enabled: Boolean) {
        context.courseDataStore.edit { it[Keys.AUTO_CHECK_UPDATES] = enabled }
    }

    suspend fun resetAllProgress() {
        context.courseDataStore.edit { prefs ->
            prefs[Keys.CURRENT_STEP] = 0
            prefs[Keys.VISITED_STEPS] = "0"
            prefs[Keys.XP_POINTS] = 25
            prefs[Keys.XP_EVENTS] = "visit_0"
            prefs[Keys.BEST_EXAM_SCORE] = 0
            prefs[Keys.EXAM_ANSWERS] = ""
        }
    }
}
