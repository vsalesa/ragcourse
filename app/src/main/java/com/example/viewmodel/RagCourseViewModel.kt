package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.BuildConfig
import com.example.data.CourseProgressStore
import com.example.data.RagCourseRepository
import com.example.data.UpdateCheckState
import com.example.data.UpdateChecker
import com.example.model.AnimationSpeed
import com.example.model.AppThemeMode
import com.example.model.ChunkStrategyMode
import com.example.model.DepthLevel
import com.example.model.EncoderVisualMode
import com.example.model.PreRetrievalTechnique
import com.example.model.RagCourseUiState
import com.example.util.SoundEffectsPlayer
import com.example.util.UiSoundType
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class RagCourseViewModel(
    private val progressStore: CourseProgressStore,
    private val soundPlayer: SoundEffectsPlayer,
) : ViewModel() {

    private val _uiState = MutableStateFlow(RagCourseUiState())
    val uiState: StateFlow<RagCourseUiState> = _uiState.asStateFlow()

    val totalSteps: Int = RagCourseRepository.modules.size
    private var examTimerJob: Job? = null

    init {
        viewModelScope.launch {
            val saved = progressStore.progressFlow.first()
            val effectiveRepo = saved.githubRepo.ifBlank { BuildConfig.GITHUB_REPO }
            _uiState.update { state ->
                state.copy(
                    currentStep = saved.currentStep,
                    visitedSteps = saved.visitedSteps,
                    xpPoints = saved.xpPoints,
                    awardedXpEvents = saved.awardedXpEvents,
                    bestExamScore = saved.bestExamScore,
                    examAnswers = saved.examAnswers,
                    themeMode = saved.themeMode,
                    depthLevel = saved.depthLevel,
                    animationSpeed = saved.animationSpeed,
                    soundEffectsEnabled = saved.soundEffectsEnabled,
                    examTimerEnabled = saved.examTimerEnabled,
                    githubRepo = effectiveRepo,
                    autoCheckUpdates = saved.autoCheckUpdates,
                )
            }
            syncExamTimerIfNeeded()
            if (saved.autoCheckUpdates && effectiveRepo.isNotBlank()) {
                checkForUpdates(silent = true)
            }
        }
    }

    private fun playSound(type: UiSoundType) {
        soundPlayer.play(type, _uiState.value.soundEffectsEnabled)
    }

    fun awardLabXp(eventKey: String, amount: Int = 15) {
        val state = _uiState.value
        if (eventKey in state.awardedXpEvents) return
        val nextEvents = state.awardedXpEvents + eventKey
        val nextXp = state.xpPoints + amount
        _uiState.update { it.copy(xpPoints = nextXp, awardedXpEvents = nextEvents) }
        viewModelScope.launch {
            progressStore.saveProgress(state.currentStep, state.visitedSteps, nextXp, nextEvents)
        }
    }

    fun goToStep(index: Int) {
        val clamped = index.coerceIn(0, totalSteps - 1)
        val state = _uiState.value
        val updatedVisited = state.visitedSteps + clamped
        val eventKey = "visit_$clamped"
        val isNewVisit = eventKey !in state.awardedXpEvents
        val nextXp = if (isNewVisit) state.xpPoints + 25 else state.xpPoints
        val nextEvents = state.awardedXpEvents + eventKey

        playSound(if (isNewVisit) UiSoundType.SUCCESS else UiSoundType.CLICK)

        _uiState.update {
            it.copy(
                currentStep = clamped,
                visitedSteps = updatedVisited,
                xpPoints = nextXp,
                awardedXpEvents = nextEvents,
            )
        }
        viewModelScope.launch {
            progressStore.saveProgress(clamped, updatedVisited, nextXp, nextEvents)
        }
        syncExamTimerIfNeeded()
    }

    fun nextStep() {
        val current = _uiState.value.currentStep
        if (current < totalSteps - 1) goToStep(current + 1) else goToStep(0)
    }

    fun prevStep() {
        val current = _uiState.value.currentStep
        if (current > 0) goToStep(current - 1)
    }

    // Module 2
    fun selectRadarQuery(index: Int) {
        playSound(UiSoundType.TOGGLE)
        _uiState.update { it.copy(selectedRadarQueryIndex = index.coerceIn(0, 2)) }
        awardLabXp("lab_radar_$index", 15)
    }

    fun selectChunkStrategy(mode: ChunkStrategyMode) {
        playSound(UiSoundType.TOGGLE)
        _uiState.update { it.copy(chunkStrategy = mode) }
        awardLabXp("lab_chunk_${mode.name}", 10)
    }

    // Module 3
    fun updateRrfK(k: Int) {
        val clamped = k.coerceIn(1, 100)
        _uiState.update { it.copy(rrfK = clamped) }
        if (clamped <= 5 || clamped >= 80) {
            awardLabXp("lab_rrf_k", 20)
        }
    }

    fun updateVectorWeight(percent: Int) {
        val clamped = percent.coerceIn(0, 100)
        _uiState.update { it.copy(vectorWeightPercent = clamped) }
        if (clamped <= 25 || clamped >= 75) {
            awardLabXp("lab_rrf_weight", 15)
        }
    }

    // Module 4
    fun selectBusinessCase(index: Int) {
        playSound(UiSoundType.CLICK)
        _uiState.update { it.copy(selectedBusinessCaseIndex = index.coerceIn(0, 2)) }
        awardLabXp("lab_case_$index", 10)
    }

    fun selectPreRetrievalTab(tab: PreRetrievalTechnique) {
        playSound(UiSoundType.TOGGLE)
        _uiState.update { it.copy(selectedPreRetrievalTab = tab) }
        awardLabXp("lab_preret_${tab.name}", 10)
    }

    // Module 5
    fun selectEncoderVisualMode(mode: EncoderVisualMode) {
        playSound(UiSoundType.TOGGLE)
        _uiState.update { it.copy(encoderVisualMode = mode) }
        awardLabXp("lab_encoder_${mode.name}", 15)
    }

    fun toggleRerank() {
        val next = !_uiState.value.isReranked
        playSound(if (next) UiSoundType.SUCCESS else UiSoundType.CLICK)
        _uiState.update { it.copy(isReranked = next) }
        if (next) awardLabXp("lab_rerank_exec", 25)
    }

    fun updateCragCutoff(cutoff: Float) {
        val clamped = cutoff.coerceIn(0f, 0.95f)
        val prev = _uiState.value.cragCutoff
        _uiState.update { it.copy(cragCutoff = clamped) }
        if (clamped >= 0.85f && prev < 0.85f) {
            playSound(UiSoundType.ERROR)
            awardLabXp("lab_crag_cutoff", 20)
        }
    }

    // Module 6
    fun toggleAntiLostInMiddle() {
        val next = !_uiState.value.antiLostInMiddle
        playSound(if (next) UiSoundType.SUCCESS else UiSoundType.TOGGLE)
        _uiState.update { it.copy(antiLostInMiddle = next) }
        if (next) awardLabXp("lab_lost_middle", 20)
    }

    // Module 7
    fun replayGraphAnimation() {
        playSound(UiSoundType.TOGGLE)
        _uiState.update { it.copy(graphReplayToken = it.graphReplayToken + 1) }
        awardLabXp("lab_graph_replay", 20)
    }

    // Module 8 Exam
    fun answerExamQuestion(questionId: Int, optionIndex: Int) {
        val state = _uiState.value
        if (state.examAnswers.containsKey(questionId) || state.examTimeExpired) return
        val question = RagCourseRepository.examQuestions.firstOrNull { it.id == questionId } ?: return
        val isCorrect = optionIndex == question.correctIndex

        playSound(if (isCorrect) UiSoundType.SUCCESS else UiSoundType.ERROR)

        val updatedAnswers = state.examAnswers + (questionId to optionIndex)
        val currentScore = RagCourseRepository.examQuestions.count { q ->
            updatedAnswers[q.id] == q.correctIndex
        }
        val nextBest = maxOf(state.bestExamScore, currentScore)
        val xpEvent = "exam_q_$questionId"
        val grantXp = isCorrect && xpEvent !in state.awardedXpEvents
        val nextXp = if (grantXp) state.xpPoints + 40 else state.xpPoints
        val nextEvents = if (grantXp) state.awardedXpEvents + xpEvent else state.awardedXpEvents

        val finishedAll = updatedAnswers.size >= RagCourseRepository.examQuestions.size
        if (finishedAll) {
            examTimerJob?.cancel()
        }

        _uiState.update {
            it.copy(
                examAnswers = updatedAnswers,
                bestExamScore = nextBest,
                xpPoints = nextXp,
                awardedXpEvents = nextEvents,
                examTimerRunning = if (finishedAll) false else it.examTimerRunning,
            )
        }

        viewModelScope.launch {
            progressStore.saveExamState(updatedAnswers, nextBest, nextXp, nextEvents)
        }
    }

    fun resetExam() {
        playSound(UiSoundType.CLICK)
        examTimerJob?.cancel()
        _uiState.update {
            it.copy(
                examAnswers = emptyMap(),
                examSecondsLeft = 180,
                examTimeExpired = false,
                examTimerRunning = false,
            )
        }
        val state = _uiState.value
        viewModelScope.launch {
            progressStore.saveExamState(emptyMap(), state.bestExamScore, state.xpPoints, state.awardedXpEvents)
        }
        syncExamTimerIfNeeded()
    }

    private fun syncExamTimerIfNeeded() {
        val state = _uiState.value
        val onExamScreen = state.currentStep == 7
        val shouldRun = onExamScreen &&
            state.examTimerEnabled &&
            !state.examTimeExpired &&
            state.examAnswers.size < RagCourseRepository.examQuestions.size

        if (!shouldRun) {
            examTimerJob?.cancel()
            examTimerJob = null
            if (state.examTimerRunning) {
                _uiState.update { it.copy(examTimerRunning = false) }
            }
            return
        }

        if (examTimerJob?.isActive == true) return
        _uiState.update { it.copy(examTimerRunning = true) }
        examTimerJob = viewModelScope.launch {
            while (true) {
                delay(1000L)
                val cur = _uiState.value
                if (cur.currentStep != 7 || !cur.examTimerEnabled || cur.examAnswers.size >= RagCourseRepository.examQuestions.size) {
                    _uiState.update { it.copy(examTimerRunning = false) }
                    break
                }
                val nextSeconds = (cur.examSecondsLeft - 1).coerceAtLeast(0)
                if (nextSeconds == 0) {
                    playSound(UiSoundType.ERROR)
                    _uiState.update {
                        it.copy(
                            examSecondsLeft = 0,
                            examTimerRunning = false,
                            examTimeExpired = true,
                        )
                    }
                    break
                } else {
                    _uiState.update { it.copy(examSecondsLeft = nextSeconds) }
                }
            }
        }
    }

    // Settings Actions
    fun setThemeMode(mode: AppThemeMode) {
        playSound(UiSoundType.TOGGLE)
        _uiState.update { it.copy(themeMode = mode) }
        viewModelScope.launch { progressStore.saveThemeMode(mode) }
    }

    fun setDepthLevel(level: DepthLevel) {
        playSound(UiSoundType.TOGGLE)
        _uiState.update { it.copy(depthLevel = level) }
        viewModelScope.launch { progressStore.saveDepthLevel(level) }
    }

    fun setAnimationSpeed(speed: AnimationSpeed) {
        playSound(UiSoundType.TOGGLE)
        _uiState.update { it.copy(animationSpeed = speed) }
        viewModelScope.launch { progressStore.saveAnimationSpeed(speed) }
    }

    fun setSoundEffectsEnabled(enabled: Boolean) {
        _uiState.update { it.copy(soundEffectsEnabled = enabled) }
        if (enabled) soundPlayer.play(UiSoundType.TOGGLE, true)
        viewModelScope.launch { progressStore.saveSoundEnabled(enabled) }
    }

    fun setExamTimerEnabled(enabled: Boolean) {
        playSound(UiSoundType.TOGGLE)
        _uiState.update {
            it.copy(
                examTimerEnabled = enabled,
                examSecondsLeft = if (enabled && it.examTimeExpired) 180 else it.examSecondsLeft,
                examTimeExpired = if (!enabled) false else it.examTimeExpired,
            )
        }
        viewModelScope.launch { progressStore.saveExamTimerEnabled(enabled) }
        syncExamTimerIfNeeded()
    }

    fun setAutoCheckUpdates(enabled: Boolean) {
        playSound(UiSoundType.TOGGLE)
        _uiState.update { it.copy(autoCheckUpdates = enabled) }
        viewModelScope.launch { progressStore.saveAutoCheckUpdates(enabled) }
        if (enabled && _uiState.value.githubRepo.isNotBlank()) {
            checkForUpdates(silent = true)
        }
    }

    fun updateGithubRepo(repo: String) {
        val cleaned = repo.trim()
        _uiState.update { it.copy(githubRepo = cleaned, updateBannerDismissed = false) }
        viewModelScope.launch { progressStore.saveGithubRepo(cleaned) }
    }

    fun checkForUpdates(silent: Boolean = false) {
        val repo = _uiState.value.githubRepo.trim()
        if (!silent) playSound(UiSoundType.CLICK)
        _uiState.update { it.copy(updateState = UpdateCheckState.Checking, updateBannerDismissed = false) }
        viewModelScope.launch {
            val result = UpdateChecker.checkLatestRelease(repo)
            if (!silent && result is UpdateCheckState.UpdateAvailable) {
                playSound(UiSoundType.SUCCESS)
            }
            _uiState.update { it.copy(updateState = result) }
        }
    }

    fun dismissUpdateBanner() {
        _uiState.update { it.copy(updateBannerDismissed = true) }
    }

    fun resetAllProgress() {
        playSound(UiSoundType.ERROR)
        examTimerJob?.cancel()
        _uiState.update {
            it.copy(
                currentStep = 0,
                visitedSteps = setOf(0),
                xpPoints = 25,
                awardedXpEvents = setOf("visit_0"),
                bestExamScore = 0,
                examAnswers = emptyMap(),
                examSecondsLeft = 180,
                examTimerRunning = false,
                examTimeExpired = false,
                isReranked = false,
                antiLostInMiddle = false,
                rrfK = 60,
                vectorWeightPercent = 50,
                cragCutoff = 0.40f,
            )
        }
        viewModelScope.launch { progressStore.resetAllProgress() }
    }

    fun exportProgressJson(): String {
        val s = _uiState.value
        val visitedArr = s.visitedSteps.sorted().joinToString(", ")
        val answersJson = s.examAnswers.entries.sortedBy { it.key }
            .joinToString(", ") { "\"q${it.key + 1}\": ${it.value}" }
        return """
{
  "app": "Academia RAG 2.0 Pro",
  "moduloActual": ${s.currentStep + 1},
  "modulosVisitados": [$visitedArr],
  "puntosXP": ${s.xpPoints},
  "mejorPuntuacionExamen": "${s.bestExamScore}/${RagCourseRepository.examQuestions.size}",
  "respuestasExamen": {$answersJson},
  "configuracion": {
    "tema": "${s.themeMode.label}",
    "profundidad": "${s.depthLevel.label}",
    "velocidadAnimacion": "${s.animationSpeed.label}",
    "sonido": ${s.soundEffectsEnabled},
    "contrarrelojExamen": ${s.examTimerEnabled}
  }
}
        """.trimIndent()
    }

    override fun onCleared() {
        super.onCleared()
        examTimerJob?.cancel()
        soundPlayer.release()
    }

    class Factory(
        private val store: CourseProgressStore,
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return RagCourseViewModel(store, SoundEffectsPlayer()) as T
        }
    }
}
