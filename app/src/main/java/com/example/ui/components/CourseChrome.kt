package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.DepthLevel
import com.example.model.RagModuleMeta
import com.example.ui.theme.Cyan500
import com.example.ui.theme.Indigo500
import com.example.ui.theme.MonoCodeStyle
import com.example.ui.theme.RagAcademyTheme
import com.example.ui.theme.Slate700

@Composable
fun CourseTopHeader(
    currentStep: Int,
    totalSteps: Int,
    xpPoints: Int,
    depthLevel: DepthLevel,
    showRouteButton: Boolean,
    onOpenRoute: () -> Unit,
    onOpenSettings: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val ext = RagAcademyTheme.colors
    val targetProgress = (currentStep + 1).toFloat() / totalSteps.toFloat()
    val animatedProgress by animateFloatAsState(
        targetValue = targetProgress,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "course_progress",
    )
    val animatedXp by animateIntAsState(
        targetValue = xpPoints,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "xp_counter",
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(ext.headerBg)
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 12.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(RoundedCornerShape(11.dp))
                    .background(Brush.linearGradient(listOf(Indigo500, Cyan500))),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = Icons.Rounded.School,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(21.dp),
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Text(
                        text = stringResource(R.string.header_title),
                        style = MaterialTheme.typography.titleMedium,
                        color = ext.headerContent,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(ext.labSky.copy(alpha = 0.2f))
                            .border(1.dp, ext.labSky.copy(alpha = 0.5f), RoundedCornerShape(6.dp))
                            .padding(horizontal = 6.dp, vertical = 1.dp),
                    ) {
                        Text(
                            text = "PRO",
                            style = MonoCodeStyle.copy(fontWeight = FontWeight.Bold),
                            color = ext.labSky,
                        )
                    }
                }
                Text(
                    text = "Nivel: ${depthLevel.label}",
                    style = MaterialTheme.typography.bodySmall,
                    color = ext.headerMuted,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }

            // Live XP pill
            Row(
                modifier = Modifier
                    .clip(CircleShape)
                    .background(ext.labAmber.copy(alpha = 0.16f))
                    .border(1.dp, ext.labAmber.copy(alpha = 0.55f), CircleShape)
                    .padding(horizontal = 10.dp, vertical = 5.dp)
                    .testTag("xp_badge"),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Icon(
                    imageVector = Icons.Rounded.Bolt,
                    contentDescription = null,
                    tint = ext.labAmber,
                    modifier = Modifier.size(14.dp),
                )
                Text(
                    text = "$animatedXp XP",
                    style = MonoCodeStyle.copy(fontWeight = FontWeight.Bold),
                    color = ext.labAmberSoft,
                )
            }

            if (showRouteButton) {
                IconButton(
                    onClick = onOpenRoute,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("open_curriculum_button"),
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.MenuBook,
                        contentDescription = stringResource(R.string.cd_open_curriculum),
                        tint = ext.labSky,
                    )
                }
            }

            IconButton(
                onClick = onOpenSettings,
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("open_settings_button"),
            ) {
                Icon(
                    imageVector = Icons.Rounded.Tune,
                    contentDescription = stringResource(R.string.cd_open_settings),
                    tint = ext.headerContent,
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(8.dp)
                    .clip(CircleShape)
                    .background(Slate700),
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(animatedProgress.coerceIn(0.05f, 1f))
                        .height(8.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.horizontalGradient(
                                listOf(ext.progressStart, ext.progressEnd)
                            )
                        ),
                )
            }

            Text(
                text = stringResource(R.string.step_progress_format, currentStep + 1, totalSteps),
                style = MonoCodeStyle.copy(fontWeight = FontWeight.Bold),
                color = ext.headerContent,
                modifier = Modifier.testTag("progress_label"),
            )
        }
    }
}

@Composable
fun CompactStepStrip(
    modules: List<RagModuleMeta>,
    currentStep: Int,
    visitedSteps: Set<Int>,
    onSelectStep: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val ext = RagAcademyTheme.colors
    val listState = rememberLazyListState()

    LaunchedEffect(currentStep) {
        listState.animateScrollToItem(index = currentStep.coerceAtLeast(0))
    }

    LazyRow(
        state = listState,
        modifier = modifier
            .fillMaxWidth()
            .background(ext.cardSurface)
            .padding(vertical = 8.dp),
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        items(modules, key = { it.index }) { module ->
            val isActive = module.index == currentStep
            val isCompleted = module.index in visitedSteps && !isActive

            val bg by animateColorAsState(
                targetValue = if (isActive) ext.primarySoftBg else ext.cardSubtleSurface,
                label = "pill_bg",
            )
            val borderColor by animateColorAsState(
                targetValue = when {
                    isActive -> ext.primaryAccent
                    isCompleted -> ext.emeraldAccent.copy(alpha = 0.55f)
                    else -> ext.cardBorder
                },
                label = "pill_border",
            )

            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(bg)
                    .border(1.dp, borderColor, RoundedCornerShape(12.dp))
                    .clickable { onSelectStep(module.index) }
                    .minimumInteractiveComponentSize()
                    .padding(horizontal = 12.dp, vertical = 8.dp)
                    .testTag("step_chip_${module.index}"),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                StepCircleIndicator(
                    stepNumber = module.index + 1,
                    isActive = isActive,
                    isCompleted = isCompleted,
                )
                Text(
                    text = module.shortTitle,
                    style = MaterialTheme.typography.labelMedium,
                    color = if (isActive) ext.primaryAccent else ext.textPrimary,
                    maxLines = 1,
                )
            }
        }
    }
    HorizontalDivider(color = ext.cardBorder, thickness = 1.dp)
}

@Composable
fun LearningRouteList(
    modules: List<RagModuleMeta>,
    currentStep: Int,
    visitedSteps: Set<Int>,
    xpPoints: Int,
    onSelectStep: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val ext = RagAcademyTheme.colors

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(
                text = stringResource(R.string.route_title).uppercase(),
                style = MaterialTheme.typography.labelSmall,
                color = ext.textMuted,
            )
            Text(
                text = "${visitedSteps.size}/${modules.size} • $xpPoints XP",
                style = MonoCodeStyle.copy(fontWeight = FontWeight.Bold),
                color = ext.emeraldAccent,
            )
        }
        HorizontalDivider(color = ext.cardBorder, modifier = Modifier.padding(bottom = 6.dp))

        modules.forEach { module ->
            val isActive = module.index == currentStep
            val isCompleted = module.index in visitedSteps && !isActive

            val bg by animateColorAsState(
                targetValue = if (isActive) ext.primarySoftBg else Color.Transparent,
                label = "route_item_bg",
            )
            val borderColor = if (isActive) ext.primarySoftBorder else Color.Transparent

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(bg)
                    .border(1.dp, borderColor, RoundedCornerShape(14.dp))
                    .clickable { onSelectStep(module.index) }
                    .minimumInteractiveComponentSize()
                    .padding(horizontal = 12.dp, vertical = 10.dp)
                    .testTag("route_step_${module.index}"),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                StepCircleIndicator(
                    stepNumber = module.index + 1,
                    isActive = isActive,
                    isCompleted = isCompleted,
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = module.shortTitle,
                        style = MaterialTheme.typography.titleSmall,
                        color = if (isActive) ext.primaryAccent else ext.textPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = module.subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = ext.textMuted,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
    }
}

@Composable
private fun StepCircleIndicator(
    stepNumber: Int,
    isActive: Boolean,
    isCompleted: Boolean,
) {
    val ext = RagAcademyTheme.colors
    val circleBg = when {
        isActive -> ext.primaryAccent
        isCompleted -> ext.emeraldAccent
        else -> ext.cardBorder
    }
    val contentColor = if (isActive || isCompleted) {
        if (ext.isHighContrast) Color.Black else Color.White
    } else {
        ext.textSecondary
    }

    Box(
        modifier = Modifier
            .size(28.dp)
            .clip(CircleShape)
            .background(circleBg),
        contentAlignment = Alignment.Center,
    ) {
        if (isCompleted) {
            Icon(
                imageVector = Icons.Rounded.Check,
                contentDescription = stringResource(R.string.cd_module_completed),
                tint = contentColor,
                modifier = Modifier.size(16.dp),
            )
        } else {
            Text(
                text = stepNumber.toString(),
                style = MonoCodeStyle.copy(fontWeight = FontWeight.Bold),
                color = contentColor,
            )
        }
    }
}

@Composable
fun WizardBottomBar(
    currentStep: Int,
    totalSteps: Int,
    onPrev: () -> Unit,
    onNext: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val ext = RagAcademyTheme.colors
    val isFirst = currentStep == 0
    val isLast = currentStep == totalSteps - 1
    val primaryTextColor = if (ext.isHighContrast) Color.Black else Color.White

    Surface(
        modifier = modifier.fillMaxWidth(),
        color = ext.cardSurface,
        shadowElevation = 6.dp,
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            HorizontalDivider(color = ext.cardBorder)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                OutlinedButton(
                    onClick = onPrev,
                    enabled = !isFirst,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(
                        1.dp,
                        if (isFirst) ext.cardBorder.copy(alpha = 0.4f) else ext.cardBorder,
                    ),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 11.dp),
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("prev_step_button"),
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = stringResource(R.string.btn_prev_step),
                        style = MaterialTheme.typography.labelLarge,
                    )
                }

                Text(
                    text = "${currentStep + 1} / $totalSteps",
                    style = MonoCodeStyle.copy(fontWeight = FontWeight.Bold),
                    color = ext.textMuted,
                )

                Button(
                    onClick = onNext,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isLast) ext.emeraldAccent else ext.primaryAccent,
                        contentColor = primaryTextColor,
                    ),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 11.dp),
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("next_step_button"),
                ) {
                    Text(
                        text = if (isLast) {
                            stringResource(R.string.btn_restart_course)
                        } else {
                            stringResource(R.string.btn_next_step)
                        },
                        style = MaterialTheme.typography.labelLarge,
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(
                        imageVector = if (isLast) {
                            Icons.Rounded.Replay
                        } else {
                            Icons.AutoMirrored.Rounded.ArrowForward
                        },
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                }
            }
        }
    }
}
