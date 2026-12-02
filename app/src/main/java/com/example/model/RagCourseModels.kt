package com.example.model

import androidx.compose.runtime.Immutable

enum class AppThemeMode(val label: String) {
    CYBER_DARK("Oscuro Cyber"),
    LIGHT_EDITORIAL("Claro Editorial"),
    HIGH_CONTRAST("Alto Contraste"),
}

enum class DepthLevel(val label: String, val subtitle: String) {
    NOVICE("Novato", "Conceptos clave y analogías limpias"),
    INTERMEDIATE("Intermedio", "Arquitectura + notas técnicas prácticas"),
    SENIOR("Ingeniero Senior", "Latencias, fórmulas exactas y código Python"),
}

enum class AnimationSpeed(val label: String, val multiplier: Float) {
    X0_5("0.5x", 0.5f),
    X1_0("1.0x", 1.0f),
    X1_5("1.5x", 1.5f),
    X2_0("2.0x", 2.0f),
}

enum class BadgeTone {
    PRIMARY,
    EMERALD,
    AMBER,
    CYAN,
    VIOLET,
}

enum class ChunkStrategyMode(val label: String) {
    FIXED("1. Tamaño Fijo"),
    PARENT_CHILD("2. Parent-Child"),
    CONTEXTUAL("3. Contextual"),
}

enum class PreRetrievalTechnique(val label: String) {
    REWRITE("Query Rewriting"),
    MULTI_QUERY("Multi-Query"),
    SUB_QUESTIONS("Sub-Questions"),
    HYDE("HyDE"),
}

enum class EncoderVisualMode(val label: String) {
    BI_ENCODER("Bi-Encoder"),
    CROSS_ENCODER("Cross-Encoder"),
}

enum class ExamDifficulty(val label: String) {
    BASIC("Básico"),
    INTERMEDIATE("Intermedio"),
    ADVANCED("Avanzado"),
}

@Immutable
data class RagModuleMeta(
    val index: Int,
    val shortTitle: String,
    val subtitle: String,
    val badgeText: String,
    val badgeTone: BadgeTone = BadgeTone.PRIMARY,
)

@Immutable
data class RadarChunkNode(
    val id: String,
    val label: String,
    val cluster: Int,
    val x: Float, // normalized 0.1..0.9
    val y: Float, // normalized 0.1..0.9
    val snippet: String,
)

@Immutable
data class RadarQueryPreset(
    val index: Int,
    val title: String,
    val x: Float,
    val y: Float,
    val topMatches: List<Pair<String, Float>>, // nodeId -> cosine similarity
)

@Immutable
data class RrfCandidateDoc(
    val id: String,
    val title: String,
    val tag: String,
    val rankVec: Int,
    val rankBm25: Int,
    val rawVecScore: Float,
    val rawBm25Score: Float,
)

@Immutable
data class BusinessCaseScenario(
    val id: Int,
    val shortTitle: String,
    val userQuery: String,
    val rewriteOutput: String,
    val rewriteNote: String,
    val multiQueries: List<String>,
    val subQuestions: List<String>,
    val hydeDraft: String,
    val hydeWarning: String,
)

@Immutable
data class RerankDocument(
    val id: String,
    val source: String,
    val text: String,
    val vecScore: Float,
    val rerankScore: Float,
    val vecReason: String,
    val rerankReason: String,
    val isRelevant: Boolean,
)

@Immutable
data class ExamQuestion(
    val id: Int,
    val topic: String,
    val difficulty: ExamDifficulty,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
)

@Immutable
data class GraphHopStep(
    val hopIndex: Int,
    val nodeId: String,
    val nodeTitle: String,
    val nodeType: String,
    val edgeLabel: String?,
    val detail: String,
)

@Immutable
data class RagCourseUiState(
    val currentStep: Int = 0,
    val visitedSteps: Set<Int> = setOf(0),
    val xpPoints: Int = 25,
    val awardedXpEvents: Set<String> = setOf("visit_0"),
    val bestExamScore: Int = 0,
    // Settings
    val themeMode: AppThemeMode = AppThemeMode.CYBER_DARK,
    val depthLevel: DepthLevel = DepthLevel.INTERMEDIATE,
    val animationSpeed: AnimationSpeed = AnimationSpeed.X1_0,
    val soundEffectsEnabled: Boolean = true,
    val examTimerEnabled: Boolean = false,
    // Module 2
    val selectedRadarQueryIndex: Int = 0,
    val chunkStrategy: ChunkStrategyMode = ChunkStrategyMode.FIXED,
    // Module 3
    val rrfK: Int = 60,
    val vectorWeightPercent: Int = 50,
    // Module 4
    val selectedBusinessCaseIndex: Int = 0,
    val selectedPreRetrievalTab: PreRetrievalTechnique = PreRetrievalTechnique.REWRITE,
    // Module 5
    val encoderVisualMode: EncoderVisualMode = EncoderVisualMode.BI_ENCODER,
    val isReranked: Boolean = false,
    val cragCutoff: Float = 0.40f,
    // Module 6
    val antiLostInMiddle: Boolean = false,
    // Module 7
    val graphReplayToken: Int = 0,
    // Module 8
    val examAnswers: Map<Int, Int> = emptyMap(),
    val examSecondsLeft: Int = 180,
    val examTimerRunning: Boolean = false,
    val examTimeExpired: Boolean = false,
    // Auto-updates via GitHub Releases
    val githubRepo: String = "",
    val autoCheckUpdates: Boolean = true,
    val updateState: com.example.data.UpdateCheckState = com.example.data.UpdateCheckState.Idle,
    val updateBannerDismissed: Boolean = false,
)
