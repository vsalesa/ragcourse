package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.courseDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "rag_academy_progress"
)

data class PersistedCourseProgress(
    val currentStep: Int = 0,
    val visitedSteps: Set<Int> = setOf(0),
    val quizAnswers: Map<Int, Int> = emptyMap(),
    val checkedChecklistIds: Set<Int> = emptySet(),
    val darkThemeOverride: Boolean? = null,
)

class CourseProgressStore(private val context: Context) {

    private object Keys {
        val CURRENT_STEP = intPreferencesKey("current_step")
        val VISITED_STEPS = stringPreferencesKey("visited_steps")
        val QUIZ_ANSWERS = stringPreferencesKey("quiz_answers")
        val CHECKLIST_IDS = stringPreferencesKey("checklist_ids")
        val DARK_THEME = booleanPreferencesKey("dark_theme")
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

        val quizMap = prefs[Keys.QUIZ_ANSWERS]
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

        val checklistSet = prefs[Keys.CHECKLIST_IDS]
            ?.split(",")
            ?.mapNotNull { it.toIntOrNull() }
            ?.toSet()
            ?: emptySet()

        PersistedCourseProgress(
            currentStep = step,
            visitedSteps = visited,
            quizAnswers = quizMap,
            checkedChecklistIds = checklistSet,
            darkThemeOverride = prefs[Keys.DARK_THEME],
        )
    }

    suspend fun saveStep(step: Int, visited: Set<Int>) {
        context.courseDataStore.edit { prefs ->
            prefs[Keys.CURRENT_STEP] = step
            prefs[Keys.VISITED_STEPS] = visited.sorted().joinToString(",")
        }
    }

    suspend fun saveQuizAnswers(answers: Map<Int, Int>) {
        context.courseDataStore.edit { prefs ->
            prefs[Keys.QUIZ_ANSWERS] = answers.entries.joinToString(",") { "${it.key}:${it.value}" }
        }
    }

    suspend fun saveChecklistIds(ids: Set<Int>) {
        context.courseDataStore.edit { prefs ->
            prefs[Keys.CHECKLIST_IDS] = ids.sorted().joinToString(",")
        }
    }

    suspend fun saveDarkTheme(darkTheme: Boolean) {
        context.courseDataStore.edit { prefs ->
            prefs[Keys.DARK_THEME] = darkTheme
        }
    }
}
