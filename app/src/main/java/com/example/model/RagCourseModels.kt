package com.example.model

import androidx.compose.runtime.Immutable

enum class BadgeTone {
    PRIMARY,
    EMERALD,
    AMBER,
}

enum class RagDemoMode {
    NO_RAG,
    WITH_RAG,
}

enum class ChunkDemoMode {
    NAIVE,
    SMART,
}

enum class SearchDemoMode {
    VECTOR,
    BM25,
    HYBRID,
}

enum class QueryDemoMode {
    REWRITE,
    MULTI,
    HYDE,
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
data class RerankDocument(
    val id: String,
    val text: String,
    val vecScore: Float,
    val rerankScore: Float,
    val vecReason: String,
    val rerankReason: String,
)

@Immutable
data class QuizQuestion(
    val id: Int,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
)

@Immutable
data class ProductionChecklistItem(
    val id: Int,
    val title: String,
    val detail: String,
)

@Immutable
data class RagCourseUiState(
    val currentStep: Int = 0,
    val visitedSteps: Set<Int> = setOf(0),
    val ragDemoMode: RagDemoMode = RagDemoMode.NO_RAG,
    val chunkDemoMode: ChunkDemoMode = ChunkDemoMode.NAIVE,
    val searchDemoMode: SearchDemoMode = SearchDemoMode.VECTOR,
    val queryDemoMode: QueryDemoMode = QueryDemoMode.REWRITE,
    val isReranked: Boolean = false,
    val quizAnswers: Map<Int, Int> = emptyMap(),
    val checkedChecklistIds: Set<Int> = emptySet(),
    val darkThemeOverride: Boolean? = null,
)
