package com.example.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Subtitles
import androidx.compose.material.icons.rounded.Videocam
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.AnimationSpeed
import com.example.model.BadgeTone
import com.example.model.DepthLevel
import com.example.ui.components.AdaptiveCardGroup
import com.example.ui.components.AnalogyCalloutCard
import com.example.ui.components.ConceptInfoCard
import com.example.ui.components.DepthTechnicalBlock
import com.example.ui.components.ModuleBadgeChip
import com.example.ui.theme.MonoCodeStyle
import com.example.ui.theme.RagAcademyTheme
import java.util.Locale
import kotlin.math.PI
import kotlin.math.sin

private const val PIPELINE_DURATION_SEC = 15f

@Composable
fun Module1PipelineVideoPanel(
    depthLevel: DepthLevel,
    animationSpeed: AnimationSpeed,
    isWide: Boolean,
    onMilestoneCompleted: () -> Unit,
) {
    val ext = RagAcademyTheme.colors
    var isPlaying by remember { mutableStateOf(true) }
    var currentTimeSec by remember { mutableFloatStateOf(0f) }

    // True 60 FPS frame-driven animation loop respecting user animation speed
    LaunchedEffect(isPlaying, animationSpeed) {
        if (!isPlaying) return@LaunchedEffect
        var lastFrameNanos = withFrameNanos { it }
        while (isPlaying) {
            val now = withFrameNanos { it }
            val dtSec = ((now - lastFrameNanos) / 1_000_000_000f).coerceIn(0f, 0.08f)
            lastFrameNanos = now
            val next = currentTimeSec + dtSec * animationSpeed.multiplier
            if (next >= PIPELINE_DURATION_SEC) {
                currentTimeSec = 0f
                onMilestoneCompleted()
            } else {
                currentTimeSec = next
            }
        }
    }

    val phaseIndex = when {
        currentTimeSec < 2.5f -> 0
        currentTimeSec < 5.5f -> 1
        currentTimeSec < 8.5f -> 2
        currentTimeSec < 12.0f -> 3
        else -> 4
    }

    val subtitle = when (phaseIndex) {
        0 -> "Fase 1/5 (00:00-00:02) • Consulta + Pre-Retrieval: se limpia y reescribe la pregunta del usuario antes de buscar."
        1 -> "Fase 2/5 (00:02-00:05) • División paralela: la consulta viaja a Búsqueda Vectorial (semántica) y BM25 (exacta) a la vez."
        2 -> "Fase 3/5 (00:05-00:08) • Fusión RRF: ambos rankings se combinan sin sesgos de escala para obtener el Top-50 candidato."
        3 -> "Fase 4/5 (00:08-00:12) • Re-ranker Cross-Encoder: expulsa las partículas rojas de ruido y deja pasar solo los 3 chunks verdes."
        else -> "Fase 5/5 (00:12-00:15) • Generación LLM: sintetiza una respuesta verificada con citas exactas sin alucinaciones."
    }

    Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
        ModuleBadgeChip(
            text = "Módulo 1 • Cuasi-Video Interactivo 60 FPS",
            tone = BadgeTone.CYAN,
        )

        Text(
            text = "Pipeline RAG End-to-End en Tiempo Real",
            style = MaterialTheme.typography.headlineMedium,
            color = ext.textPrimary,
        )

        Text(
            text = buildAnnotatedString {
                append("Observa cómo viaja una consulta real a través de un sistema ")
                withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.textPrimary)) {
                    append("RAG de Producción")
                }
                append(": usa el reproductor para pausar, arrastrar la línea de tiempo y analizar cada etapa del flujo.")
            },
            style = MaterialTheme.typography.bodyLarge,
            color = ext.textSecondary,
        )

        // Interactive Video-Style Canvas Player
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(ext.labContainer)
                .border(1.dp, ext.labBorder, RoundedCornerShape(20.dp))
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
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
                        imageVector = Icons.Rounded.Videocam,
                        contentDescription = null,
                        tint = ext.labSky,
                        modifier = Modifier.size(18.dp),
                    )
                    Text(
                        text = "SIMULADOR PIPELINE • 60 FPS",
                        style = MaterialTheme.typography.labelSmall,
                        color = ext.labSky,
                    )
                }
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(ext.labInnerSurface)
                        .border(1.dp, ext.labBorder, CircleShape)
                        .padding(horizontal = 8.dp, vertical = 3.dp),
                ) {
                    Text(
                        text = "${animationSpeed.label} • ${formatClock(currentTimeSec)} / 00:15",
                        style = MonoCodeStyle.copy(fontWeight = FontWeight.Bold),
                        color = ext.labEmeraldSoft,
                        modifier = Modifier.testTag("pipeline_clock_text"),
                    )
                }
            }

            PipelineCanvasViewport(
                timeSec = currentTimeSec,
                phaseIndex = phaseIndex,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(276.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(ext.labCardBg)
                    .border(1.dp, ext.labBorder, RoundedCornerShape(14.dp)),
            )

            // Synchronized Subtitle Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(ext.labInnerSurface)
                    .border(1.dp, ext.labSky.copy(alpha = 0.35f), RoundedCornerShape(12.dp))
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Icon(
                    imageVector = Icons.Rounded.Subtitles,
                    contentDescription = null,
                    tint = ext.labSky,
                    modifier = Modifier
                        .padding(top = 2.dp)
                        .size(16.dp),
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                    color = ext.labTextPrimary,
                    modifier = Modifier.testTag("pipeline_subtitle"),
                )
            }

            // Video Player Scrubber + Controls
            Slider(
                value = currentTimeSec,
                onValueChange = { newSec ->
                    currentTimeSec = newSec.coerceIn(0f, PIPELINE_DURATION_SEC)
                },
                valueRange = 0f..PIPELINE_DURATION_SEC,
                colors = SliderDefaults.colors(
                    thumbColor = ext.labSky,
                    activeTrackColor = ext.labSky,
                    inactiveTrackColor = ext.labInnerSurface,
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("pipeline_scrubber"),
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Button(
                        onClick = { isPlaying = !isPlaying },
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ext.primaryAccent,
                            contentColor = if (ext.isHighContrast) Color.Black else Color.White,
                        ),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("pipeline_play_pause_button"),
                    ) {
                        Icon(
                            imageVector = if (isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (isPlaying) "Pausar" else "Reproducir",
                            style = MaterialTheme.typography.labelLarge,
                        )
                    }

                    IconButton(
                        onClick = {
                            currentTimeSec = 0f
                            isPlaying = true
                        },
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .background(ext.labInnerSurface)
                            .border(1.dp, ext.labBorder, RoundedCornerShape(10.dp))
                            .minimumInteractiveComponentSize()
                            .testTag("pipeline_reset_button"),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Replay,
                            contentDescription = "Reiniciar animación",
                            tint = ext.labTextPrimary,
                        )
                    }
                }

                // Phase legend dots
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf(
                        ext.labSky to "Query",
                        ext.labRose to "Ruido",
                        ext.labEmerald to "Top-3",
                    ).forEach { (dotColor, label) ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .clip(CircleShape)
                                    .background(dotColor),
                            )
                            Text(
                                text = label,
                                style = MaterialTheme.typography.bodySmall,
                                color = ext.labTextMuted,
                            )
                        }
                    }
                }
            }
        }

        AnalogyCalloutCard(
            title = "La analogía del examen a libro abierto",
            icon = Icons.Rounded.Lightbulb,
            body = buildAnnotatedString {
                append("Un LLM sin RAG responde ")
                withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.textPrimary)) {
                    append("de memoria")
                }
                append(" y puede alucinar sobre tus datos privados. Con un pipeline RAG moderno, primero buscamos en paralelo (")
                withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.textPrimary)) {
                    append("Vectores + BM25")
                }
                append("), fusionamos con ")
                withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.textPrimary)) {
                    append("RRF")
                }
                append(" y filtramos con ")
                withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.textPrimary)) {
                    append("Re-ranking")
                }
                append(" para entregar al modelo solo las 3 páginas ganadoras.")
            },
        )

        AdaptiveCardGroup(isWide = isWide, columns = 3) { mod ->
            ConceptInfoCard(
                title = "1. Retrieval Híbrido",
                description = "Combina búsqueda densa (vectores) y léxica (BM25) para capturar tanto sinónimos como códigos exactos.",
                icon = Icons.Rounded.Search,
                accentColor = ext.cyanAccent,
                modifier = mod,
            )
            ConceptInfoCard(
                title = "2. Filtrado Cross-Encoder",
                description = "Descarta el ruido del Top-50 y conserva solo los 3 fragmentos con verdadera relevancia semántica.",
                icon = Icons.Rounded.Subtitles,
                accentColor = ext.emeraldAccent,
                modifier = mod,
            )
            ConceptInfoCard(
                title = "3. Generación Verificada",
                description = "El LLM redacta la respuesta estrictamente fundamentada en las evidencias recuperadas con citas.",
                icon = Icons.Rounded.AutoStories,
                accentColor = ext.primaryAccent,
                modifier = mod,
            )
        }

        DepthTechnicalBlock(
            depthLevel = depthLevel,
            intermediateNote = "En producción se separa la recuperación rápida (Recall alto en Top-50 con Bi-Encoder + BM25) del reordenamiento preciso (Precision@3 con Cross-Encoder) para maximizar calidad sin disparar costes de tokens.",
            seniorLatencyNote = "Presupuesto P95 objetivo: Pre-Retrieval ~45ms • Vector+BM25 paralelo ~35ms • RRF ~2ms • Cross-Encoder (Top-50) ~140ms • TTFT LLM ~220ms => Total ~442ms.",
            seniorPythonTitle = "SENIOR • ORQUESTACIÓN ASÍNCRONA DEL PIPELINE (PYTHON)",
            seniorPythonCode = """
async def rag_pipeline(query: str) -> str:
    clean_q = await rewrite_query(query)
    # 1. Recuperación paralela (Vectorial + BM25)
    vec_hits, bm25_hits = await asyncio.gather(
        vector_search(clean_q, top_k=50),
        bm25_search(clean_q, top_k=50),
    )
    # 2. Fusión RRF (k=60) -> Top-50
    candidates = rrf_fusion(vec_hits, bm25_hits, k=60)[:50]
    # 3. Cross-Encoder Rerank -> Top-3 verificados
    top3 = rerank_cross_encoder(clean_q, candidates, cutoff=0.45)[:3]
    if not top3:
        return "No hay evidencia suficiente en las fuentes."
    return await generate_with_citations(clean_q, top3)
            """,
        )
    }
}

@Composable
private fun PipelineCanvasViewport(
    timeSec: Float,
    phaseIndex: Int,
    modifier: Modifier = Modifier,
) {
    val ext = RagAcademyTheme.colors
    val textMeasurer = rememberTextMeasurer()
    val labelStyle = MonoCodeStyle.copy(fontSize = 10.sp, fontWeight = FontWeight.Bold)

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        // Subtle engineering grid background
        val gridStep = 28.dp.toPx()
        var gx = 0f
        while (gx < w) {
            drawLine(ext.labBorder.copy(alpha = 0.2f), Offset(gx, 0f), Offset(gx, h), strokeWidth = 1f)
            gx += gridStep
        }
        var gy = 0f
        while (gy < h) {
            drawLine(ext.labBorder.copy(alpha = 0.2f), Offset(0f, gy), Offset(w, gy), strokeWidth = 1f)
            gy += gridStep
        }

        // Node centers (6 nodes across 2 clean rows for mobile legibility)
        val nQuery = Offset(w * 0.14f, h * 0.28f)
        val nVec = Offset(w * 0.44f, h * 0.16f)
        val nBm25 = Offset(w * 0.44f, h * 0.42f)
        val nRrf = Offset(w * 0.78f, h * 0.29f)
        val nRerank = Offset(w * 0.32f, h * 0.74f)
        val nLlm = Offset(w * 0.80f, h * 0.74f)

        val dash = PathEffect.dashPathEffect(floatArrayOf(10f, 8f), phase = -timeSec * 40f)

        // Draw pipes
        fun pipe(a: Offset, b: Offset, active: Boolean, color: Color) {
            drawLine(
                color = if (active) color.copy(alpha = 0.85f) else ext.labBorder.copy(alpha = 0.55f),
                start = a,
                end = b,
                strokeWidth = if (active) 3.5f else 2f,
                pathEffect = if (active) dash else null,
            )
        }

        pipe(nQuery, nVec, phaseIndex >= 1, ext.labSky)
        pipe(nQuery, nBm25, phaseIndex >= 1, ext.labAmber)
        pipe(nVec, nRrf, phaseIndex >= 2, ext.labSky)
        pipe(nBm25, nRrf, phaseIndex >= 2, ext.labAmber)
        pipe(nRrf, nRerank, phaseIndex >= 3, ext.labPurple)
        pipe(nRerank, nLlm, phaseIndex >= 4, ext.labEmerald)

        // Animated Particles per Phase
        // Phase 0..1: Query pulse + parallel split particles to Vec & BM25
        if (timeSec in 1.2f..6.2f) {
            val t = ((timeSec - 1.2f) / 3.8f).coerceIn(0f, 1f)
            drawGlowDot(lerpOffset(nQuery, nVec, t), ext.labSky, 7.dp.toPx())
            drawGlowDot(lerpOffset(nQuery, nBm25, t), ext.labAmber, 7.dp.toPx())
        }

        // Phase 2: Vector & BM25 candidates merging into RRF
        if (timeSec in 4.6f..9.2f) {
            for (i in 0 until 3) {
                val t = (((timeSec - 4.6f) - i * 0.45f) / 3.0f).coerceIn(0f, 1f)
                if (t > 0f && t < 1f) {
                    drawGlowDot(lerpOffset(nVec, nRrf, t), ext.labSky, 5.5.dp.toPx())
                    drawGlowDot(lerpOffset(nBm25, nRrf, t), ext.labAmber, 5.5.dp.toPx())
                }
            }
        }

        // Phase 3: Top-50 stream RRF -> Reranker, then RED noise particles ejected outward!
        if (timeSec in 7.2f..11.2f) {
            for (i in 0 until 5) {
                val t = (((timeSec - 7.2f) - i * 0.35f) / 2.6f).coerceIn(0f, 1f)
                if (t > 0f && t < 1f) {
                    val color = if (i % 2 == 0) ext.labEmerald else ext.labRose
                    drawGlowDot(lerpOffset(nRrf, nRerank, t), color, 5.5.dp.toPx())
                }
            }
        }

        // Ejecting red noise particles outward from Cross-Encoder Reranker
        if (timeSec in 8.8f..13.2f) {
            val ejectProgress = ((timeSec - 8.8f) / 3.4f).coerceIn(0f, 1f)
            val noiseTargets = listOf(
                Offset(nRerank.x - w * 0.22f, nRerank.y - h * 0.16f),
                Offset(nRerank.x - w * 0.24f, nRerank.y + h * 0.15f),
                Offset(nRerank.x - w * 0.06f, h * 0.95f),
                Offset(nRerank.x + w * 0.12f, h * 0.96f),
            )
            noiseTargets.forEachIndexed { idx, target ->
                val localT = (ejectProgress - idx * 0.08f).coerceIn(0f, 1f)
                if (localT > 0f) {
                    val p = lerpOffset(nRerank, target, localT)
                    val alpha = (1f - localT * 0.85f).coerceIn(0.15f, 1f)
                    drawCircle(ext.labRose.copy(alpha = alpha), radius = 5.dp.toPx(), center = p)
                }
            }
        }

        // Phase 4: Only 3 verified GREEN particles flow from Reranker -> LLM
        if (timeSec >= 10.2f) {
            for (i in 0 until 3) {
                val t = (((timeSec - 10.2f) - i * 0.48f) / 2.6f).coerceIn(0f, 1f)
                if (t > 0f) {
                    val yOffset = (i - 1) * 9.dp.toPx() * sin(t * PI).toFloat()
                    val pos = lerpOffset(nRerank, nLlm, t) + Offset(0f, yOffset)
                    drawGlowDot(pos, ext.labEmerald, 6.dp.toPx())
                }
            }
        }

        // Draw Nodes
        drawPipelineNode(nQuery, "CONSULTA", "Pre-Retrieval", phaseIndex == 0, ext.labSky, ext.labInnerSurface, ext.labBorder, textMeasurer, labelStyle)
        drawPipelineNode(nVec, "VECTORIAL", "Bi-Encoder", phaseIndex == 1, ext.labSky, ext.labInnerSurface, ext.labBorder, textMeasurer, labelStyle)
        drawPipelineNode(nBm25, "BM25", "Léxico exacto", phaseIndex == 1, ext.labAmber, ext.labInnerSurface, ext.labBorder, textMeasurer, labelStyle)
        drawPipelineNode(nRrf, "FUSIÓN RRF", "Top-50", phaseIndex == 2, ext.labPurple, ext.labInnerSurface, ext.labBorder, textMeasurer, labelStyle)
        drawPipelineNode(nRerank, "RE-RANKER", "Cross-Encoder", phaseIndex == 3, ext.labRose, ext.labInnerSurface, ext.labBorder, textMeasurer, labelStyle)
        drawPipelineNode(nLlm, "LLM", "Respuesta OK", phaseIndex == 4, ext.labEmerald, ext.labInnerSurface, ext.labBorder, textMeasurer, labelStyle)

        // Verified halo pulse on LLM at end
        if (phaseIndex == 4) {
            val pulse = 0.5f + 0.5f * sin(timeSec * 8f)
            drawCircle(
                color = ext.labEmerald.copy(alpha = 0.25f * pulse),
                radius = 44.dp.toPx() + pulse * 10.dp.toPx(),
                center = nLlm,
                style = Stroke(width = 2.5f),
            )
        }
    }
}

private fun DrawScope.drawGlowDot(center: Offset, color: Color, radius: Float) {
    drawCircle(color.copy(alpha = 0.28f), radius = radius * 1.9f, center = center)
    drawCircle(color, radius = radius, center = center)
    drawCircle(Color.White.copy(alpha = 0.85f), radius = radius * 0.4f, center = center)
}

private fun DrawScope.drawPipelineNode(
    center: Offset,
    title: String,
    subtitle: String,
    active: Boolean,
    accent: Color,
    fillColor: Color,
    borderColor: Color,
    textMeasurer: androidx.compose.ui.text.TextMeasurer,
    style: androidx.compose.ui.text.TextStyle,
) {
    val boxW = 92.dp.toPx()
    val boxH = 44.dp.toPx()
    val topLeft = Offset(center.x - boxW / 2f, center.y - boxH / 2f)

    if (active) {
        drawRoundRect(
            color = accent.copy(alpha = 0.22f),
            topLeft = Offset(topLeft.x - 4.dp.toPx(), topLeft.y - 4.dp.toPx()),
            size = Size(boxW + 8.dp.toPx(), boxH + 8.dp.toPx()),
            cornerRadius = CornerRadius(14.dp.toPx()),
        )
    }

    drawRoundRect(
        color = fillColor,
        topLeft = topLeft,
        size = Size(boxW, boxH),
        cornerRadius = CornerRadius(11.dp.toPx()),
    )
    drawRoundRect(
        color = if (active) accent else borderColor,
        topLeft = topLeft,
        size = Size(boxW, boxH),
        cornerRadius = CornerRadius(11.dp.toPx()),
        style = Stroke(width = if (active) 2.5f else 1.2f),
    )

    val titleLayout = textMeasurer.measure(title, style = style.copy(color = if (active) accent else Color.White))
    val subLayout = textMeasurer.measure(subtitle, style = style.copy(fontSize = 8.5.sp, fontWeight = FontWeight.Normal, color = Color(0xFF94A3B8)))

    drawText(
        textLayoutResult = titleLayout,
        topLeft = Offset(center.x - titleLayout.size.width / 2f, center.y - titleLayout.size.height + 1.dp.toPx()),
    )
    drawText(
        textLayoutResult = subLayout,
        topLeft = Offset(center.x - subLayout.size.width / 2f, center.y + 3.dp.toPx()),
    )
}

private fun lerpOffset(a: Offset, b: Offset, t: Float): Offset {
    return Offset(a.x + (b.x - a.x) * t, a.y + (b.y - a.y) * t)
}

private fun formatClock(seconds: Float): String {
    val s = seconds.toInt().coerceIn(0, 15)
    return String.format(Locale.US, "00:%02d", s)
}
