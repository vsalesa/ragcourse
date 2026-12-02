package com.example.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Compress
import androidx.compose.material.icons.rounded.ShowChart
import androidx.compose.material.icons.rounded.SwapVert
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.RagCourseRepository
import com.example.model.BadgeTone
import com.example.model.DepthLevel
import com.example.ui.components.ConceptInfoCard
import com.example.ui.components.DepthTechnicalBlock
import com.example.ui.components.ModuleBadgeChip
import com.example.ui.theme.MonoCodeStyle
import com.example.ui.theme.RagAcademyTheme

@Composable
fun Module6PostRetrievalPanel(
    antiLostInMiddle: Boolean,
    depthLevel: DepthLevel,
    onToggleReorder: () -> Unit,
) {
    val ext = RagAcademyTheme.colors
    val attentionCurve = RagCourseRepository.attentionCurvePercents // [96, 62, 41, 58, 91]
    val orderIndices = if (antiLostInMiddle) listOf(1, 3, 5, 4, 2) else listOf(1, 2, 3, 4, 5)
    val docsByRank = RagCourseRepository.lostInMiddleDocs.toMap()

    // Calculate average attention received by the Top-2 most important documents (#1 and #2)
    val posOfDoc1 = orderIndices.indexOf(1)
    val posOfDoc2 = orderIndices.indexOf(2)
    val top2AvgAttention = (attentionCurve[posOfDoc1] + attentionCurve[posOfDoc2]) / 2

    Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
        ModuleBadgeChip(
            text = "Módulo 6 • Post-Retrieval y Curva en U",
            tone = BadgeTone.CYAN,
        )

        Text(
            text = "Compresión Contextual y \"Lost in the Middle\"",
            style = MaterialTheme.typography.headlineMedium,
            color = ext.textPrimary,
        )

        Text(
            text = "Estudios sobre ventanas de contexto demuestran que los LLMs atienden mucho mejor el inicio y el final del prompt, mientras pierden precisión en los documentos situados en el centro.",
            style = MaterialTheme.typography.bodyLarge,
            color = ext.textSecondary,
        )

        // Interactive U-Curve Visualizer
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(ext.labContainer)
                .border(1.dp, ext.labBorder, RoundedCornerShape(20.dp))
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.ShowChart,
                        contentDescription = null,
                        tint = ext.labSky,
                        modifier = Modifier.size(18.dp),
                    )
                    Text(
                        text = "CURVA EN U DE ATENCIÓN DEL LLM",
                        style = MaterialTheme.typography.labelSmall,
                        color = ext.labSky,
                    )
                }
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(if (antiLostInMiddle) ext.labEmerald.copy(alpha = 0.2f) else ext.labAmber.copy(alpha = 0.2f))
                        .padding(horizontal = 8.dp, vertical = 3.dp),
                ) {
                    Text(
                        text = "Atención Top-2: $top2AvgAttention%",
                        style = MonoCodeStyle.copy(fontWeight = FontWeight.Bold),
                        color = if (antiLostInMiddle) ext.labEmerald else ext.labAmber,
                        modifier = Modifier.testTag("top2_attention_metric"),
                    )
                }
            }

            AttentionUCurveCanvas(
                attentionPercents = attentionCurve,
                docOrder = orderIndices,
                antiLostEnabled = antiLostInMiddle,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(215.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(ext.labCardBg)
                    .border(1.dp, ext.labBorder, RoundedCornerShape(14.dp)),
            )

            Button(
                onClick = onToggleReorder,
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (antiLostInMiddle) ext.emeraldAccent else ext.primaryAccent,
                    contentColor = if (ext.isHighContrast) Color.Black else Color.White,
                ),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .minimumInteractiveComponentSize()
                    .testTag("toggle_lost_middle_button"),
            ) {
                Icon(
                    imageVector = Icons.Rounded.SwapVert,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (antiLostInMiddle) {
                        "Activo: Anti-Lost-in-the-Middle (#1, #3, #5, #4, #2)"
                    } else {
                        "Aplicar Reordenado Anti-Lost-in-the-Middle"
                    },
                    style = MaterialTheme.typography.labelLarge,
                )
            }

            // Slot-by-slot prompt placement readout
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                orderIndices.forEachIndexed { slotIdx, docRank ->
                    val attn = attentionCurve[slotIdx]
                    val isTop2 = docRank <= 2
                    val slotColor by animateColorAsState(
                        targetValue = when {
                            isTop2 && attn >= 85 -> ext.labEmerald
                            isTop2 -> ext.labAmber
                            attn <= 45 -> ext.labRose
                            else -> ext.labSky
                        },
                        label = "slot_color_$slotIdx",
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .background(ext.labInnerSurface)
                            .border(1.dp, slotColor.copy(alpha = 0.5f), RoundedCornerShape(10.dp))
                            .padding(horizontal = 12.dp, vertical = 9.dp)
                            .testTag("prompt_slot_$slotIdx"),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Text(
                            text = "Pos ${slotIdx + 1}",
                            style = MonoCodeStyle.copy(fontWeight = FontWeight.Bold),
                            color = ext.labTextMuted,
                        )
                        Text(
                            text = docsByRank[docRank] ?: "Doc #$docRank",
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontWeight = if (isTop2) FontWeight.Bold else FontWeight.Normal,
                            ),
                            color = ext.labTextPrimary,
                            modifier = Modifier.weight(1f),
                        )
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(slotColor.copy(alpha = 0.18f))
                                .padding(horizontal = 7.dp, vertical = 3.dp),
                        ) {
                            Text(
                                text = "$attn%",
                                style = MonoCodeStyle.copy(fontWeight = FontWeight.Bold),
                                color = slotColor,
                            )
                        }
                    }
                }
            }
        }

        // Contextual Compression Comparison Card
        ConceptInfoCard(
            title = "Compresión Contextual (Menos Ruido, Menos Tokens)",
            description = buildAnnotatedString {
                append("Antes de inyectar los chunks ganadores en el prompt, un compresor ligero (ej. ")
                withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.textPrimary)) {
                    append("LLMLingua-2")
                }
                append(" o extractor de frases relevantes) elimina encabezados repetidos y texto de relleno. Resultado típico: ")
                withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.emeraldAccent)) {
                    append("-45% de tokens de entrada")
                }
                append(" y respuestas más enfocadas.")
            },
            icon = Icons.Rounded.Compress,
            accentColor = ext.emeraldAccent,
        )

        DepthTechnicalBlock(
            depthLevel = depthLevel,
            intermediateNote = "El reordenamiento LongContextReorder (LangChain / LlamaIndex) cuesta 0 ms de latencia y mejora la precisión factual cuando inyectas 5 o más documentos.",
            seniorLatencyNote = "Patrón óptimo: coloca #1 al principio (Pos 1: 96%), #2 al final (Pos 5: 91%), #3 y #4 en posiciones intermedias-altas, y el de menor relevancia (#5) justo en el valle central (Pos 3: 41%).",
            seniorPythonTitle = "SENIOR • REORDENAMIENTO ANTI-LOST-IN-THE-MIDDLE (PYTHON)",
            seniorPythonCode = """
def reorder_anti_lost_in_middle(ranked_docs: list[str]) -> list[str]:
    # Coloca impares al inicio y pares en orden inverso al final
    # Ejemplo [1, 2, 3, 4, 5] -> [1, 3, 5, 4, 2]
    left = ranked_docs[0::2]
    right = ranked_docs[1::2][::-1]
    return left + right
            """,
        )
    }
}

@Composable
private fun AttentionUCurveCanvas(
    attentionPercents: List<Int>,
    docOrder: List<Int>,
    antiLostEnabled: Boolean,
    modifier: Modifier = Modifier,
) {
    val ext = RagAcademyTheme.colors
    val textMeasurer = rememberTextMeasurer()
    val mono = MonoCodeStyle.copy(fontSize = 9.5.sp, fontWeight = FontWeight.Bold)

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val padX = 34.dp.toPx()
        val topY = 34.dp.toPx()
        val bottomY = h - 42.dp.toPx()
        val plotH = bottomY - topY

        // Horizontal reference lines (100%, 50%)
        drawLine(ext.labBorder.copy(alpha = 0.35f), Offset(padX, topY), Offset(w - padX, topY), 1f)
        drawLine(ext.labBorder.copy(alpha = 0.35f), Offset(padX, topY + plotH * 0.5f), Offset(w - padX, topY + plotH * 0.5f), 1f)
        drawLine(ext.labBorder.copy(alpha = 0.5f), Offset(padX, bottomY), Offset(w - padX, bottomY), 1.5f)

        val stepX = (w - 2 * padX) / (attentionPercents.size - 1).coerceAtLeast(1)
        val points = attentionPercents.mapIndexed { i, pct ->
            val x = padX + i * stepX
            val normalized = (pct / 100f).coerceIn(0f, 1f)
            val y = bottomY - normalized * plotH
            Offset(x, y)
        }

        // Danger trough highlight in the center (Pos 3)
        val centerX = points[2].x
        drawRect(
            color = ext.labRose.copy(alpha = 0.12f),
            topLeft = Offset(centerX - stepX * 0.45f, topY),
            size = androidx.compose.ui.geometry.Size(stepX * 0.9f, plotH),
        )

        // Smooth U-Curve Path
        val curvePath = Path().apply {
            moveTo(points.first().x, points.first().y)
            for (i in 0 until points.lastIndex) {
                val p0 = points[i]
                val p1 = points[i + 1]
                val midX = (p0.x + p1.x) / 2f
                cubicTo(midX, p0.y, midX, p1.y, p1.x, p1.y)
            }
        }

        val fillPath = Path().apply {
            addPath(curvePath)
            lineTo(points.last().x, bottomY)
            lineTo(points.first().x, bottomY)
            close()
        }

        drawPath(
            path = fillPath,
            brush = Brush.verticalGradient(
                colors = listOf(ext.labSky.copy(alpha = 0.32f), Color.Transparent),
                startY = topY,
                endY = bottomY,
            ),
        )

        drawPath(
            path = curvePath,
            color = if (antiLostEnabled) ext.labEmerald else ext.labSky,
            style = Stroke(width = 3.5.dp.toPx(), cap = StrokeCap.Round),
        )

        // Points + Percentage Labels + Assigned Doc Rank Tags
        points.forEachIndexed { idx, pt ->
            val docRank = docOrder[idx]
            val isTop2 = docRank <= 2
            val dotColor = when {
                isTop2 && attentionPercents[idx] >= 85 -> ext.labEmerald
                isTop2 -> ext.labAmber
                idx == 2 -> ext.labRose
                else -> ext.labSky
            }

            drawCircle(dotColor.copy(alpha = 0.25f), radius = 12.dp.toPx(), center = pt)
            drawCircle(dotColor, radius = 6.dp.toPx(), center = pt)
            drawCircle(Color.White, radius = 2.5.dp.toPx(), center = pt)

            val pctLabel = textMeasurer.measure("${attentionPercents[idx]}%", style = mono.copy(color = Color.White))
            drawText(
                pctLabel,
                topLeft = Offset(pt.x - pctLabel.size.width / 2f, (pt.y - 22.dp.toPx()).coerceAtLeast(4f)),
            )

            val docLabel = textMeasurer.measure("Doc #$docRank", style = mono.copy(fontSize = 9.sp, color = dotColor))
            drawText(
                docLabel,
                topLeft = Offset(pt.x - docLabel.size.width / 2f, bottomY + 8.dp.toPx()),
            )
            val posLabel = textMeasurer.measure("P${idx + 1}", style = mono.copy(fontSize = 8.sp, color = ext.labTextMuted))
            drawText(
                posLabel,
                topLeft = Offset(pt.x - posLabel.size.width / 2f, bottomY + 23.dp.toPx()),
            )
        }
    }
}
