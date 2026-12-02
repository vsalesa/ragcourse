package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.CourseProgressStore
import com.example.data.RagCourseRepository
import com.example.model.ChunkDemoMode
import com.example.model.QueryDemoMode
import com.example.model.RagCourseUiState
import com.example.model.RagDemoMode
import com.example.model.SearchDemoMode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class RagCourseViewModel(
    private val progressStore: CourseProgressStore,
) : ViewModel() {

    private val _uiState = MutableStateFlow(RagCourseUiState())
    val uiState: StateFlow<RagCourseUiState> = _uiState.asStateFlow()

    val totalSteps: Int = RagCourseRepository.modules.size

    init {
        viewModelScope.launch {
            val saved = progressStore.progressFlow.first()
            _uiState.update { state ->
                state.copy(
                    currentStep = saved.currentStep,
                    visitedSteps = saved.visitedSteps,
                    quizAnswers = saved.quizAnswers,
                    checkedChecklistIds = saved.checkedChecklistIds,
                    darkThemeOverride = saved.darkThemeOverride,
                )
            }
        }
    }

    fun goToStep(index: Int) {
        val clamped = index.coerceIn(0, totalSteps - 1)
        val updatedVisited = _uiState.value.visitedSteps + clamped
        _uiState.update { it.copy(currentStep = clamped, visitedSteps = updatedVisited) }
        viewModelScope.launch {
            progressStore.saveStep(clamped, updatedVisited)
        }
    }

    fun nextStep() {
        val current = _uiState.value.currentStep
        if (current < totalSteps - 1) {
            goToStep(current + 1)
        } else {
            goToStep(0)
        }
    }

    fun prevStep() {
        val current = _uiState.value.currentStep
        if (current > 0) {
            goToStep(current - 1)
        }
    }

    fun setRagDemoMode(mode: RagDemoMode) {
        _uiState.update { it.copy(ragDemoMode = mode) }
    }

    fun setChunkDemoMode(mode: ChunkDemoMode) {
        _uiState.update { it.copy(chunkDemoMode = mode) }
    }

    fun setSearchDemoMode(mode: SearchDemoMode) {
        _uiState.update { it.copy(searchDemoMode = mode) }
    }

    fun setQueryDemoMode(mode: QueryDemoMode) {
        _uiState.update { it.copy(queryDemoMode = mode) }
    }

    fun toggleRerank() {
        _uiState.update { it.copy(isReranked = !it.isReranked) }
    }

    fun answerQuiz(questionId: Int, optionIndex: Int) {
        if (_uiState.value.quizAnswers.containsKey(questionId)) return
        val updated = _uiState.value.quizAnswers + (questionId to optionIndex)
        _uiState.update { it.copy(quizAnswers = updated) }
        viewModelScope.launch {
            progressStore.saveQuizAnswers(updated)
        }
    }

    fun resetQuiz() {
        _uiState.update { it.copy(quizAnswers = emptyMap()) }
        viewModelScope.launch {
            progressStore.saveQuizAnswers(emptyMap())
        }
    }

    fun toggleChecklistItem(itemId: Int) {
        val current = _uiState.value.checkedChecklistIds
        val updated = if (itemId in current) current - itemId else current + itemId
        _uiState.update { it.copy(checkedChecklistIds = updated) }
        viewModelScope.launch {
            progressStore.saveChecklistIds(updated)
        }
    }

    fun toggleDarkTheme(currentlyDark: Boolean) {
        val next = !currentlyDark
        _uiState.update { it.copy(darkThemeOverride = next) }
        viewModelScope.launch {
            progressStore.saveDarkTheme(next)
        }
    }

    class Factory(private val store: CourseProgressStore) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return RagCourseViewModel(store) as T
        }
    }
}
