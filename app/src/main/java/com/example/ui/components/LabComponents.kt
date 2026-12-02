package com.example.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Architecture
import androidx.compose.material.icons.rounded.ChatBubbleOutline
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.Terminal
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.BadgeTone
import com.example.model.DepthLevel
import com.example.ui.theme.MonoCodeStyle
import com.example.ui.theme.RagAcademyTheme

enum class LabTone {
    GOOD,
    BAD,
    WARN,
    INFO,
    PURPLE,
}

@Composable
fun ModuleBadgeChip(
    text: String,
    tone: BadgeTone = BadgeTone.PRIMARY,
    modifier: Modifier = Modifier,
) {
    val ext = RagAcademyTheme.colors
    val (bg, fg) = when (tone) {
        BadgeTone.PRIMARY -> ext.primarySoftBg to ext.primaryAccent
        BadgeTone.EMERALD -> ext.emeraldSoftBg to ext.emeraldAccent
        BadgeTone.AMBER -> ext.amberSoftBg to ext.amberText
        BadgeTone.CYAN -> ext.labSky.copy(alpha = 0.16f) to ext.cyanAccent
        BadgeTone.VIOLET -> ext.violetAccent.copy(alpha = 0.16f) to ext.violetAccent
    }

    Box(
        modifier = modifier
            .clip(CircleShape)
            .background(bg)
            .padding(horizontal = 12.dp, vertical = 6.dp),
    ) {
        Text(
            text = text.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = fg,
        )
    }
}

@Composable
fun AnalogyCalloutCard(
    title: String,
    icon: ImageVector,
    body: AnnotatedString,
    modifier: Modifier = Modifier,
) {
    val ext = RagAcademyTheme.colors

    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
            .clip(RoundedCornerShape(16.dp))
            .background(Brush.linearGradient(listOf(ext.analogyStart, ext.analogyEnd)))
            .border(1.dp, ext.primarySoftBorder, RoundedCornerShape(16.dp)),
    ) {
        Box(
            modifier = Modifier
                .width(5.dp)
                .fillMaxHeight()
                .background(ext.primaryAccent),
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = ext.primaryAccent,
                    modifier = Modifier.size(18.dp),
                )
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = ext.primaryAccent,
                )
            }
            Text(
                text = body,
                style = MaterialTheme.typography.bodyMedium,
                color = ext.textSecondary,
            )
        }
    }
}

@Composable
fun ConceptInfoCard(
    title: String,
    description: AnnotatedString,
    icon: ImageVector,
    accentColor: Color? = null,
    modifier: Modifier = Modifier,
) {
    val ext = RagAcademyTheme.colors
    val effectiveAccent = accentColor ?: ext.primaryAccent

    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
            .clip(RoundedCornerShape(16.dp))
            .background(ext.cardSubtleSurface)
            .border(1.dp, ext.cardBorder, RoundedCornerShape(16.dp)),
    ) {
        if (accentColor != null) {
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .fillMaxHeight()
                    .background(accentColor),
            )
        }
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(15.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(RoundedCornerShape(9.dp))
                        .background(effectiveAccent.copy(alpha = 0.16f)),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = effectiveAccent,
                        modifier = Modifier.size(18.dp),
                    )
                }
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = ext.textPrimary,
                    modifier = Modifier.weight(1f),
                )
            }
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = ext.textSecondary,
            )
        }
    }
}

@Composable
fun ConceptInfoCard(
    title: String,
    description: String,
    icon: ImageVector,
    accentColor: Color? = null,
    modifier: Modifier = Modifier,
) {
    ConceptInfoCard(
        title = title,
        description = AnnotatedString(description),
        icon = icon,
        accentColor = accentColor,
        modifier = modifier,
    )
}

@Composable
fun DepthTechnicalBlock(
    depthLevel: DepthLevel,
    intermediateNote: String,
    seniorLatencyNote: String? = null,
    seniorPythonTitle: String? = null,
    seniorPythonCode: String? = null,
) {
    val ext = RagAcademyTheme.colors

    AnimatedVisibility(
        visible = depthLevel == DepthLevel.INTERMEDIATE || depthLevel == DepthLevel.SENIOR,
        enter = fadeIn() + expandVertically(),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(ext.cardSubtleSurface)
                    .border(1.dp, ext.cyanAccent.copy(alpha = 0.45f), RoundedCornerShape(14.dp))
                    .padding(14.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.Top,
            ) {
                Icon(
                    imageVector = Icons.Rounded.Architecture,
                    contentDescription = null,
                    tint = ext.cyanAccent,
                    modifier = Modifier
                        .padding(top = 2.dp)
                        .size(18.dp),
                )
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "NOTA DE ARQUITECTURA (NIVEL INTERMEDIO+)",
                        style = MaterialTheme.typography.labelSmall,
                        color = ext.cyanAccent,
                    )
                    Text(
                        text = intermediateNote,
                        style = MaterialTheme.typography.bodySmall,
                        color = ext.textSecondary,
                    )
                }
            }

            if (depthLevel == DepthLevel.SENIOR) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(ext.codeBg)
                        .border(1.dp, ext.emeraldAccent.copy(alpha = 0.6f), RoundedCornerShape(16.dp))
                        .padding(14.dp)
                        .testTag("senior_deep_dive_card"),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Terminal,
                            contentDescription = null,
                            tint = ext.labEmerald,
                            modifier = Modifier.size(18.dp),
                        )
                        Text(
                            text = seniorPythonTitle ?: "INGENIERO SENIOR • PRODUCCIÓN Y LATENCIA",
                            style = MaterialTheme.typography.labelSmall,
                            color = ext.labEmerald,
                        )
                    }

                    if (seniorLatencyNote != null) {
                        Text(
                            text = seniorLatencyNote,
                            style = MaterialTheme.typography.bodySmall,
                            color = ext.labAmberSoft,
                        )
                    }

                    if (seniorPythonCode != null) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(10.dp))
                                .background(ext.labInnerSurface)
                                .horizontalScroll(rememberScrollState())
                                .padding(12.dp),
                        ) {
                            Text(
                                text = seniorPythonCode.trimIndent(),
                                style = MonoCodeStyle,
                                color = ext.codeText,
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun <T> DarkLabSandbox(
    title: String,
    options: List<Pair<T, String>>,
    selectedOption: T,
    onSelectOption: (T) -> Unit,
    queryText: String? = null,
    testTagPrefix: String = "lab_toggle",
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.(T) -> Unit,
) {
    val ext = RagAcademyTheme.colors

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(ext.labContainer)
            .border(1.dp, ext.labBorder, RoundedCornerShape(20.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Icon(
                imageVector = Icons.Rounded.Science,
                contentDescription = null,
                tint = ext.labSky,
                modifier = Modifier.size(18.dp),
            )
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = ext.labSky,
            )
        }

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            options.forEachIndexed { idx, (optionValue, label) ->
                val active = optionValue == selectedOption
                val bg by animateColorAsState(
                    targetValue = if (active) ext.primaryAccent else ext.labInnerSurface,
                    label = "lab_btn_bg",
                )
                val border by animateColorAsState(
                    targetValue = if (active) ext.progressStart else ext.labBorder,
                    label = "lab_btn_border",
                )

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(bg)
                        .border(1.dp, border, RoundedCornerShape(10.dp))
                        .clickable { onSelectOption(optionValue) }
                        .minimumInteractiveComponentSize()
                        .padding(horizontal = 12.dp, vertical = 9.dp)
                        .testTag("${testTagPrefix}_$idx"),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelMedium,
                        color = if (active) {
                            if (ext.isHighContrast) Color.Black else Color.White
                        } else {
                            ext.labTextSecondary
                        },
                    )
                }
            }
        }

        HorizontalDivider(color = ext.labInnerSurface, thickness = 1.dp)

        if (queryText != null) {
            LabQueryPill(queryText = queryText)
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .background(ext.labInnerSurface)
                .padding(14.dp),
        ) {
            AnimatedContent(
                targetState = selectedOption,
                transitionSpec = {
                    fadeIn(tween(180)) togetherWith fadeOut(tween(120))
                },
                label = "lab_content_transition",
            ) { state ->
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    content(state)
                }
            }
        }
    }
}

@Composable
fun LabQueryPill(
    queryText: String,
    modifier: Modifier = Modifier,
) {
    val ext = RagAcademyTheme.colors
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(ext.labSky.copy(alpha = 0.14f))
            .border(1.dp, ext.labSky.copy(alpha = 0.35f), RoundedCornerShape(10.dp))
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Icon(
            imageVector = Icons.Rounded.ChatBubbleOutline,
            contentDescription = null,
            tint = ext.labSkySoft,
            modifier = Modifier
                .padding(top = 2.dp)
                .size(16.dp),
        )
        Text(
            text = queryText,
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
            color = ext.labSkySoft,
        )
    }
}

@Composable
fun LabResultCard(
    tag: String,
    tone: LabTone,
    body: AnnotatedString,
    contextHeader: String? = null,
    footnote: AnnotatedString? = null,
    modifier: Modifier = Modifier,
) {
    val ext = RagAcademyTheme.colors
    val (accent, tagText) = when (tone) {
        LabTone.GOOD -> ext.labEmerald to ext.labEmeraldSoft
        LabTone.BAD -> ext.labRose to ext.labRoseSoft
        LabTone.WARN -> ext.labAmber to ext.labAmberSoft
        LabTone.INFO -> ext.labSky to ext.labSkySoft
        LabTone.PURPLE -> ext.labPurple to ext.labPurpleSoft
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
            .clip(RoundedCornerShape(12.dp))
            .background(ext.labCardBg)
            .border(1.dp, ext.labBorder, RoundedCornerShape(12.dp)),
    ) {
        Box(
            modifier = Modifier
                .width(4.dp)
                .fillMaxHeight()
                .background(accent),
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(6.dp))
                    .background(accent.copy(alpha = 0.2f))
                    .padding(horizontal = 8.dp, vertical = 3.dp),
            ) {
                Text(
                    text = tag.uppercase(),
                    style = MonoCodeStyle.copy(fontWeight = FontWeight.Bold),
                    color = tagText,
                )
            }

            if (contextHeader != null) {
                Text(
                    text = contextHeader,
                    style = MonoCodeStyle,
                    color = ext.labSkySoft,
                )
            }

            Text(
                text = body,
                style = MaterialTheme.typography.bodyMedium,
                color = ext.labTextPrimary,
            )

            if (footnote != null) {
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = footnote,
                    style = MaterialTheme.typography.bodySmall,
                    color = ext.labTextMuted,
                )
            }
        }
    }
}

@Composable
fun AdaptiveCardGroup(
    isWide: Boolean,
    columns: Int,
    content: @Composable (Modifier) -> Unit,
) {
    if (isWide && columns > 1) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            content(Modifier.weight(1f))
        }
    } else {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            content(Modifier.fillMaxWidth())
        }
    }
}
