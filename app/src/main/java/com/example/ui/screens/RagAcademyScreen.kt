package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.SystemUpdate
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.RagCourseRepository
import com.example.data.UpdateCheckState
import com.example.model.RagCourseUiState
import com.example.ui.components.AdvancedSettingsSheet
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
    viewModel: RagCourseViewModel,
    modifier: Modifier = Modifier,
) {
    val ext = RagAcademyTheme.colors
    val context = LocalContext.current
    val modules = RagCourseRepository.modules
    var showRouteSheet by rememberSaveable { mutableStateOf(false) }
    var showSettingsSheet by rememberSaveable { mutableStateOf(false) }
    val scrollState = rememberScrollState()

    LaunchedEffect(uiState.currentStep) {
        scrollState.animateScrollTo(0)
    }

    BackHandler(enabled = showSettingsSheet || showRouteSheet || uiState.currentStep > 0) {
        when {
            showSettingsSheet -> showSettingsSheet = false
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
                xpPoints = uiState.xpPoints,
                depthLevel = uiState.depthLevel,
                showRouteButton = !isExpanded,
                onOpenRoute = { showRouteSheet = true },
                onOpenSettings = { showSettingsSheet = true },
            )

            // Non-intrusive automatic update banner (opens verified GitHub Release via ACTION_VIEW)
            val availableUpdate = (uiState.updateState as? UpdateCheckState.UpdateAvailable)?.info
            AnimatedVisibility(
                visible = availableUpdate != null && !uiState.updateBannerDismissed,
                enter = fadeIn() + expandVertically(),
            ) {
                if (availableUpdate != null) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(ext.emeraldSoftBg)
                            .border(1.dp, ext.emeraldAccent.copy(alpha = 0.5f))
                            .padding(horizontal = 14.dp, vertical = 8.dp)
                            .testTag("update_available_banner"),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.SystemUpdate,
                            contentDescription = null,
                            tint = ext.emeraldAccent,
                            modifier = Modifier.size(20.dp),
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Nueva versión v${availableUpdate.versionName} disponible",
                                style = MaterialTheme.typography.titleSmall,
                                color = ext.emeraldText,
                            )
                            Text(
                                text = "Toca Actualizar para abrir el último APK en GitHub Releases.",
                                style = MaterialTheme.typography.bodySmall,
                                color = ext.emeraldText,
                            )
                        }
                        Button(
                            onClick = {
                                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(availableUpdate.releaseUrl))
                                context.startActivity(intent)
                            },
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = ext.emeraldAccent,
                                contentColor = if (ext.isHighContrast) Color.Black else Color.White,
                            ),
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("banner_update_button"),
                        ) {
                            Text("Actualizar", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold))
                        }
                        IconButton(
                            onClick = viewModel::dismissUpdateBanner,
                            modifier = Modifier.minimumInteractiveComponentSize(),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Close,
                                contentDescription = "Cerrar aviso",
                                tint = ext.emeraldText,
                            )
                        }
                    }
                }
            }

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
                            .width(296.dp)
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
                            xpPoints = uiState.xpPoints,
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
                            .widthIn(max = 840.dp)
                            .verticalScroll(scrollState)
                            .padding(
                                horizontal = if (isExpanded) 0.dp else 14.dp,
                                vertical = 16.dp,
                            ),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(22.dp))
                                .background(ext.cardSurface)
                                .border(1.dp, ext.cardBorder, RoundedCornerShape(22.dp))
                                .padding(
                                    horizontal = if (isMediumOrWider) 24.dp else 16.dp,
                                    vertical = 20.dp,
                                ),
                        ) {
                            AnimatedContent(
                                targetState = uiState.currentStep,
                                transitionSpec = {
                                    val direction = if (targetState >= initialState) 1 else -1
                                    (slideInHorizontally(tween(240)) { it / 8 * direction } + fadeIn(tween(220))) togetherWith
                                        (slideOutHorizontally(tween(180)) { -it / 8 * direction } + fadeOut(tween(150)))
                                },
                                label = "wizard_step_transition",
                            ) { step ->
                                when (step) {
                                    0 -> Module1PipelineVideoPanel(
                                        depthLevel = uiState.depthLevel,
                                        animationSpeed = uiState.animationSpeed,
                                        isWide = isMediumOrWider,
                                        onMilestoneCompleted = { viewModel.awardLabXp("lab_video_cycle", 20) },
                                    )

                                    1 -> Module2EmbeddingsChunkingPanel(
                                        selectedQueryIndex = uiState.selectedRadarQueryIndex,
                                        chunkStrategy = uiState.chunkStrategy,
                                        depthLevel = uiState.depthLevel,
                                        animationSpeed = uiState.animationSpeed,
                                        onSelectRadarQuery = viewModel::selectRadarQuery,
                                        onSelectChunkStrategy = viewModel::selectChunkStrategy,
                                    )

                                    2 -> Module3HybridRrfLabPanel(
                                        rrfK = uiState.rrfK,
                                        vectorWeightPercent = uiState.vectorWeightPercent,
                                        depthLevel = uiState.depthLevel,
                                        onChangeRrfK = viewModel::updateRrfK,
                                        onChangeVectorWeight = viewModel::updateVectorWeight,
                                    )

                                    3 -> Module4PreRetrievalPanel(
                                        selectedCaseIndex = uiState.selectedBusinessCaseIndex,
                                        selectedTab = uiState.selectedPreRetrievalTab,
                                        depthLevel = uiState.depthLevel,
                                        onSelectCase = viewModel::selectBusinessCase,
                                        onSelectTab = viewModel::selectPreRetrievalTab,
                                    )

                                    4 -> Module5RerankingCrossAttentionPanel(
                                        encoderMode = uiState.encoderVisualMode,
                                        isReranked = uiState.isReranked,
                                        cragCutoff = uiState.cragCutoff,
                                        depthLevel = uiState.depthLevel,
                                        animationSpeed = uiState.animationSpeed,
                                        onSelectEncoderMode = viewModel::selectEncoderVisualMode,
                                        onToggleRerank = viewModel::toggleRerank,
                                        onUpdateCragCutoff = viewModel::updateCragCutoff,
                                    )

                                    5 -> Module6PostRetrievalPanel(
                                        antiLostInMiddle = uiState.antiLostInMiddle,
                                        depthLevel = uiState.depthLevel,
                                        onToggleReorder = viewModel::toggleAntiLostInMiddle,
                                    )

                                    6 -> Module7GraphAndAdvancedPanel(
                                        graphReplayToken = uiState.graphReplayToken,
                                        depthLevel = uiState.depthLevel,
                                        animationSpeed = uiState.animationSpeed,
                                        isWide = isMediumOrWider,
                                        onReplayGraph = viewModel::replayGraphAnimation,
                                    )

                                    else -> Module8OfficialExamPanel(
                                        examAnswers = uiState.examAnswers,
                                        bestExamScore = uiState.bestExamScore,
                                        xpPoints = uiState.xpPoints,
                                        timerEnabled = uiState.examTimerEnabled,
                                        secondsLeft = uiState.examSecondsLeft,
                                        timeExpired = uiState.examTimeExpired,
                                        onToggleTimer = viewModel::setExamTimerEnabled,
                                        onAnswerQuestion = viewModel::answerExamQuestion,
                                        onResetExam = viewModel::resetExam,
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
                        xpPoints = uiState.xpPoints,
                        onSelectStep = { idx ->
                            viewModel.goToStep(idx)
                            showRouteSheet = false
                        },
                    )
                }
            }
        }

        if (showSettingsSheet) {
            AdvancedSettingsSheet(
                uiState = uiState,
                onDismiss = { showSettingsSheet = false },
                onSelectTheme = viewModel::setThemeMode,
                onSelectDepth = viewModel::setDepthLevel,
                onSelectSpeed = viewModel::setAnimationSpeed,
                onToggleSound = viewModel::setSoundEffectsEnabled,
                onToggleExamTimer = viewModel::setExamTimerEnabled,
                onToggleAutoCheckUpdates = viewModel::setAutoCheckUpdates,
                onUpdateGithubRepo = viewModel::updateGithubRepo,
                onCheckUpdatesNow = { viewModel.checkForUpdates(silent = false) },
                onExportJson = viewModel::exportProgressJson,
                onResetAllProgress = viewModel::resetAllProgress,
            )
        }
    }
}
