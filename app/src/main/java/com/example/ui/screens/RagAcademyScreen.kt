package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.data.RagCourseRepository
import com.example.model.RagCourseUiState
import com.example.ui.components.CompactStepStrip
import com.example.ui.components.CourseTopHeader
import com.example.ui.components.LearningRouteList
import com.example.ui.components.WizardBottomBar
import com.example.ui.theme.RagAcademyTheme
import com.example.viewmodel.RagCourseViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RagAcademyScreen(
    uiState: RagCourseUiState,
    isDarkTheme: Boolean,
    viewModel: RagCourseViewModel,
    modifier: Modifier = Modifier,
) {
    val ext = RagAcademyTheme.colors
    val modules = RagCourseRepository.modules
    var showRouteSheet by rememberSaveable { mutableStateOf(false) }
    val scrollState = rememberScrollState()

    // Scroll to top smoothly whenever the user changes step
    LaunchedEffect(uiState.currentStep) {
        scrollState.animateScrollTo(0)
    }

    // Handle system back cleanly: close sheet first, or step back through wizard
    BackHandler(enabled = showRouteSheet || uiState.currentStep > 0) {
        when {
            showRouteSheet -> showRouteSheet = false
            uiState.currentStep > 0 -> viewModel.prevStep()
        }
    }

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        val isExpanded = maxWidth >= 840.dp
        val isMediumOrWider = maxWidth >= 600.dp

        Column(modifier = Modifier.fillMaxSize()) {
            CourseTopHeader(
                currentStep = uiState.currentStep,
                totalSteps = modules.size,
                isDarkTheme = isDarkTheme,
                showRouteButton = !isExpanded,
                onOpenRoute = { showRouteSheet = true },
                onToggleTheme = { viewModel.toggleDarkTheme(isDarkTheme) },
            )

            if (!isExpanded) {
                CompactStepStrip(
                    modules = modules,
                    currentStep = uiState.currentStep,
                    visitedSteps = uiState.visitedSteps,
                    onSelectStep = viewModel::goToStep,
                )
            }

            Row(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = if (isExpanded) 24.dp else 0.dp),
                horizontalArrangement = Arrangement.spacedBy(20.dp),
            ) {
                if (isExpanded) {
                    Column(
                        modifier = Modifier
                            .width(290.dp)
                            .fillMaxHeight()
                            .padding(vertical = 20.dp)
                            .clip(RoundedCornerShape(20.dp))
                            .background(ext.cardSurface)
                            .border(1.dp, ext.cardBorder, RoundedCornerShape(20.dp))
                            .verticalScroll(rememberScrollState())
                            .padding(14.dp),
                    ) {
                        LearningRouteList(
                            modules = modules,
                            currentStep = uiState.currentStep,
                            visitedSteps = uiState.visitedSteps,
                            onSelectStep = viewModel::goToStep,
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    contentAlignment = Alignment.TopCenter,
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 820.dp)
                            .verticalScroll(scrollState)
                            .padding(
                                horizontal = if (isExpanded) 0.dp else 16.dp,
                                vertical = 18.dp,
                            ),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(22.dp))
                                .background(ext.cardSurface)
                                .border(1.dp, ext.cardBorder, RoundedCornerShape(22.dp))
                                .padding(
                                    horizontal = if (isMediumOrWider) 26.dp else 18.dp,
                                    vertical = 22.dp,
                                ),
                        ) {
                            AnimatedContent(
                                targetState = uiState.currentStep,
                                transitionSpec = {
                                    val direction = if (targetState >= initialState) 1 else -1
                                    (slideInHorizontally(tween(260)) { it / 8 * direction } + fadeIn(tween(240))) togetherWith
                                        (slideOutHorizontally(tween(200)) { -it / 8 * direction } + fadeOut(tween(160)))
                                },
                                label = "wizard_step_transition",
                            ) { step ->
                                when (step) {
                                    0 -> Module1IntroPanel(
                                        demoMode = uiState.ragDemoMode,
                                        onSelectDemoMode = viewModel::setRagDemoMode,
                                        isWide = isMediumOrWider,
                                    )

                                    1 -> Module2ChunkingPanel(
                                        chunkMode = uiState.chunkDemoMode,
                                        onSelectChunkMode = viewModel::setChunkDemoMode,
                                        isWide = isMediumOrWider,
                                    )

                                    2 -> Module3HybridSearchPanel(
                                        searchMode = uiState.searchDemoMode,
                                        onSelectSearchMode = viewModel::setSearchDemoMode,
                                        isWide = isMediumOrWider,
                                    )

                                    3 -> Module4PreRetrievalPanel(
                                        queryMode = uiState.queryDemoMode,
                                        onSelectQueryMode = viewModel::setQueryDemoMode,
                                        isWide = isMediumOrWider,
                                    )

                                    4 -> Module5RerankingPanel(
                                        isReranked = uiState.isReranked,
                                        onToggleRerank = viewModel::toggleRerank,
                                    )

                                    5 -> Module6AdvancedRagPanel(
                                        isWide = isMediumOrWider,
                                    )

                                    else -> Module7QuizPanel(
                                        quizAnswers = uiState.quizAnswers,
                                        checkedChecklistIds = uiState.checkedChecklistIds,
                                        onAnswerQuiz = viewModel::answerQuiz,
                                        onResetQuiz = viewModel::resetQuiz,
                                        onToggleChecklist = viewModel::toggleChecklistItem,
                                    )
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                    }
                }
            }

            WizardBottomBar(
                currentStep = uiState.currentStep,
                totalSteps = modules.size,
                onPrev = viewModel::prevStep,
                onNext = viewModel::nextStep,
            )
        }

        if (showRouteSheet && !isExpanded) {
            ModalBottomSheet(
                onDismissRequest = { showRouteSheet = false },
                sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
                containerColor = ext.cardSurface,
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 18.dp)
                        .padding(bottom = 24.dp),
                ) {
                    LearningRouteList(
                        modules = modules,
                        currentStep = uiState.currentStep,
                        visitedSteps = uiState.visitedSteps,
                        onSelectStep = { idx ->
                            viewModel.goToStep(idx)
                            showRouteSheet = false
                        },
                    )
                }
            }
        }
    }
}
