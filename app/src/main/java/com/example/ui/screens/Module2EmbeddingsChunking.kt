package com.example.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Radar
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.RagCourseRepository
import com.example.model.AnimationSpeed
import com.example.model.BadgeTone
import com.example.model.ChunkStrategyMode
import com.example.model.DepthLevel
import com.example.model.RadarQueryPreset
import com.example.ui.components.DarkLabSandbox
import com.example.ui.components.DepthTechnicalBlock
import com.example.ui.components.LabResultCard
import com.example.ui.components.LabTone
import com.example.ui.components.ModuleBadgeChip
import com.example.ui.theme.MonoCodeStyle
import com.example.ui.theme.RagAcademyTheme
import java.util.Locale

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun Module2EmbeddingsChunkingPanel(
    selectedQueryIndex: Int,
    chunkStrategy: ChunkStrategyMode,
    depthLevel: DepthLevel,
    animationSpeed: AnimationSpeed,
    onSelectRadarQuery: (Int) -> Unit,
    onSelectChunkStrategy: (ChunkStrategyMode) -> Unit,
) {
    val ext = RagAcademyTheme.colors
    val queries = RagCourseRepository.radarQueries
    val activeQuery = queries[selectedQueryIndex.coerceIn(0, queries.lastIndex)]
    val chunksById = remember { RagCourseRepository.radarChunks.associateBy { it.id } }

    var radarWavePhase by remember { mutableFloatStateOf(0f) }

    LaunchedEffect(selectedQueryIndex, animationSpeed) {
        radarWavePhase = 0f
        var lastNanos = withFrameNanos { it }
        while (true) {
            val now = withFrameNanos { it }
            val dt = ((now - lastNanos) / 1_000_000_000f).coerceIn(0f, 0.08f)
            lastNanos = now
            radarWavePhase = (radarWavePhase + dt * 0.55f * animationSpeed.multiplier) % 1f
        }
    }

    Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
        ModuleBadgeChip(
            text = "Módulo 2 • Embeddings 2D y Chunking",
            tone = BadgeTone.PRIMARY,
        )

        Text(
            text = "Radar Vectorial 2D y Estrategias de Chunking",
            style = MaterialTheme.typography.headlineMedium,
            color = ext.textPrimary,
        )

        Text(
            text = "Los embeddings proyectan cada fragmento en un espacio geométrico donde el significado cercano vive junto. Selecciona una consulta para lanzar la onda del radar y medir la similitud coseno con el Top-3.",
            style = MaterialTheme.typography.bodyLarge,
            color = ext.textSecondary,
        )

        // 2D Vector Radar Interactive Box
        Column(
            modifier = Modifier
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
                    imageVector = Icons.Rounded.Radar,
                    contentDescription = null,
                    tint = ext.labEmerald,
                    modifier = Modifier.size(18.dp),
                )
                Text(
                    text = "RADAR VECTORIAL 2D • SIMILITUD COSENO EN VIVO",
                    style = MaterialTheme.typography.labelSmall,
                    color = ext.labSky,
                )
            }

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                queries.forEach { preset ->
                    val selected = preset.index == selectedQueryIndex
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .background(if (selected) ext.primaryAccent else ext.labInnerSurface)
                            .border(
                                1.dp,
                                if (selected) ext.labSky else ext.labBorder,
                                RoundedCornerShape(10.dp),
                            )
                            .clickable { onSelectRadarQuery(preset.index) }
                            .minimumInteractiveComponentSize()
                            .padding(horizontal = 12.dp, vertical = 9.dp)
                            .testTag("radar_query_${preset.index}"),
                    ) {
                        Text(
                            text = preset.title,
                            style = MaterialTheme.typography.labelMedium,
                            color = if (selected) {
                                if (ext.isHighContrast) Color.Black else Color.White
                            } else {
                                ext.labTextSecondary
                            },
                        )
                    }
                }
            }

            VectorRadarCanvas(
                activeQuery = activeQuery,
                wavePhase = radarWavePhase,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(ext.labCardBg)
                    .border(1.dp, ext.labBorder, RoundedCornerShape(14.dp)),
            )

            // Top-3 Matched Chunks Readout
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "TOP-3 CHUNKS CONECTADOS (COSENO)",
                    style = MaterialTheme.typography.labelSmall,
                    color = ext.labEmeraldSoft,
                )
                activeQuery.topMatches.forEachIndexed { idx, (nodeId, cosine) ->
                    val chunk = chunksById[nodeId] ?: return@forEachIndexed
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .background(ext.labInnerSurface)
                            .border(1.dp, ext.labEmerald.copy(alpha = 0.4f), RoundedCornerShape(10.dp))
                            .padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(24.dp)
                                .clip(CircleShape)
                                .background(ext.emeraldAccent),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                text = "#${idx + 1}",
                                style = MonoCodeStyle.copy(fontSize = 10.sp, fontWeight = FontWeight.Bold),
                                color = if (ext.isHighContrast) Color.Black else Color.White,
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = chunk.label,
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = ext.labTextPrimary,
                            )
                            Text(
                                text = chunk.snippet,
                                style = MaterialTheme.typography.bodySmall,
                                color = ext.labTextMuted,
                            )
                        }
                        Text(
                            text = "cos ${String.format(Locale.US, "%.2f", cosine)}",
                            style = MonoCodeStyle.copy(fontWeight = FontWeight.Bold),
                            color = ext.labEmerald,
                        )
                    }
                }
            }
        }

        // 3-Way Chunking Strategy Comparator
        DarkLabSandbox(
            title = "Selector Comparativo de Chunking (3 Niveles)",
            options = ChunkStrategyMode.entries.map { it to it.label },
            selectedOption = chunkStrategy,
            onSelectOption = onSelectChunkStrategy,
            testTagPrefix = "chunk_strategy",
        ) { mode ->
            when (mode) {
                ChunkStrategyMode.FIXED -> {
                    LabResultCard(
                        tag = "Chunk #1 (Tamaño Fijo — 100 caracteres)",
                        tone = LabTone.BAD,
                        body = AnnotatedString("\"...El límite de reembolso para hoteles en viajes internacionales será de 180€ por noche, salvo en...\""),
                    )
                    LabResultCard(
                        tag = "Chunk #2 (Cortado y Huérfano)",
                        tone = LabTone.BAD,
                        body = AnnotatedString("\"...Londres y Nueva York donde sube a 260€. No aplica a directivos de nivel C.\""),
                        footnote = AnnotatedString("Fallo clásico: corta frases por la mitad y destruye la referencia al tema del documento."),
                    )
                }

                ChunkStrategyMode.PARENT_CHILD -> {
                    LabResultCard(
                        tag = "Child Chunk (Indexado para búsqueda precisa)",
                        tone = LabTone.INFO,
                        body = AnnotatedString("\"En Londres y Nueva York el límite de hotel sube a 260€ por noche.\""),
                    )
                    LabResultCard(
                        tag = "Parent Chunk (Entregado al LLM con contexto completo)",
                        tone = LabTone.GOOD,
                        body = AnnotatedString("\"Sección 4 — Alojamiento Internacional: El límite estándar de reembolso para hoteles es de 180€ por noche, salvo en Londres y Nueva York donde sube a 260€. Esta restricción no aplica a directivos de nivel C ni viajes con aprobación VP.\""),
                        footnote = AnnotatedString("Small-to-Big: vectores ultra afilados en la búsqueda + contexto rico y completo al generar."),
                    )
                }

                ChunkStrategyMode.CONTEXTUAL -> {
                    LabResultCard(
                        tag = "Contextual Retrieval (Anthropic Pattern)",
                        tone = LabTone.GOOD,
                        contextHeader = "[Contexto generado antes de vectorizar: Política de Viajes Corporativos 2026 • EMEA • Sección 4: Alojamiento y Hoteles]",
                        body = AnnotatedString("\"El límite de reembolso para hoteles en viajes internacionales será de 180€ por noche, salvo en Londres y Nueva York donde sube a 260€. No aplica a directivos de nivel C.\""),
                        footnote = AnnotatedString("Inyectar el contexto del documento antes de crear el embedding y BM25 reduce hasta un 49% los fallos de recuperación."),
                    )
                }
            }
        }

        DepthTechnicalBlock(
            depthLevel = depthLevel,
            intermediateNote = "Usa tamaños de 256-512 tokens con 10-15% de solapamiento como línea base, y evoluciona a Parent-Child o Contextual Retrieval cuando tus documentos tengan secciones dependientes.",
            seniorLatencyNote = "Coste de Contextual Retrieval: con Prompt Caching del documento padre, contextualizar 1.000 chunks cuesta céntimos en ingesta y 0ms extra en tiempo de consulta.",
            seniorPythonTitle = "SENIOR • SIMILITUD COSENO REAL (NUMPY / PYTHON)",
            seniorPythonCode = """
import numpy as np

def cosine_similarity(q: np.ndarray, doc: np.ndarray) -> float:
    denom = np.linalg.norm(q) * np.linalg.norm(doc)
    if denom == 0.0:
        return 0.0
    return float(np.dot(q, doc) / denom)

# Si los embeddings están normalizados L2, dot product == coseno:
scores = doc_matrix @ query_vec
top3_idx = np.argsort(scores)[::-1][:3]
            """,
        )
    }
}

@Composable
private fun VectorRadarCanvas(
    activeQuery: RadarQueryPreset,
    wavePhase: Float,
    modifier: Modifier = Modifier,
) {
    val ext = RagAcademyTheme.colors
    val textMeasurer = rememberTextMeasurer()
    val chunks = RagCourseRepository.radarChunks
    val topMap = remember(activeQuery) { activeQuery.topMatches.toMap() }
    val tagStyle = MonoCodeStyle.copy(fontSize = 9.sp, fontWeight = FontWeight.Bold)

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val queryPos = Offset(activeQuery.x * w, activeQuery.y * h)

        // Coordinate crosshair grid
        for (i in 1..4) {
            val x = w * (i / 5f)
            val y = h * (i / 5f)
            drawLine(ext.labBorder.copy(alpha = 0.28f), Offset(x, 0f), Offset(x, h), 1f)
            drawLine(ext.labBorder.copy(alpha = 0.28f), Offset(0f, y), Offset(w, y), 1f)
        }

        // Expanding Radar Wave Rings
        val maxRadius = w * 0.42f
        listOf(wavePhase, (wavePhase + 0.5f) % 1f).forEach { ringPhase ->
            val r = 14.dp.toPx() + ringPhase * maxRadius
            val alpha = (1f - ringPhase).coerceIn(0f, 1f) * 0.65f
            drawCircle(
                color = ext.labSky.copy(alpha = alpha),
                radius = r,
                center = queryPos,
                style = Stroke(width = 2.2f),
            )
        }

        // Connectors to Top-3 nearest chunks
        val dash = PathEffect.dashPathEffect(floatArrayOf(8f, 6f), -wavePhase * 32f)
        chunks.forEach { node ->
            val score = topMap[node.id]
            val pos = Offset(node.x * w, node.y * h)
            if (score != null) {
                drawLine(
                    color = ext.labEmerald.copy(alpha = 0.85f),
                    start = queryPos,
                    end = pos,
                    strokeWidth = 2.8f,
                    pathEffect = dash,
                )
                // Midpoint cosine badge
                val mid = Offset((queryPos.x + pos.x) / 2f, (queryPos.y + pos.y) / 2f)
                val badge = textMeasurer.measure(
                    String.format(Locale.US, "%.2f", score),
                    style = tagStyle.copy(color = ext.labEmeraldSoft),
                )
                drawText(
                    textLayoutResult = badge,
                    topLeft = Offset(mid.x - badge.size.width / 2f, mid.y - badge.size.height / 2f),
                )
            }
        }

        // Draw all 9 Chunk Nodes
        chunks.forEach { node ->
            val pos = Offset(node.x * w, node.y * h)
            val isTop = topMap.containsKey(node.id)
            val dotColor = when {
                isTop -> ext.labEmerald
                node.cluster == 0 -> ext.labSky.copy(alpha = 0.5f)
                node.cluster == 1 -> ext.labAmber.copy(alpha = 0.5f)
                else -> ext.labPurple.copy(alpha = 0.5f)
            }

            if (isTop) {
                drawCircle(ext.labEmerald.copy(alpha = 0.25f), radius = 14.dp.toPx(), center = pos)
            }
            drawCircle(dotColor, radius = if (isTop) 6.5.dp.toPx() else 4.5.dp.toPx(), center = pos)

            val label = textMeasurer.measure(
                node.label,
                style = tagStyle.copy(
                    fontSize = 8.5.sp,
                    color = if (isTop) Color.White else ext.labTextMuted,
                ),
            )
            val labelX = (pos.x - label.size.width / 2f).coerceIn(6f, w - label.size.width - 6f)
            val labelY = (pos.y + 9.dp.toPx()).coerceIn(6f, h - label.size.height - 6f)
            drawText(label, topLeft = Offset(labelX, labelY))
        }

        // Query Center Star Node
        drawCircle(ext.labSky.copy(alpha = 0.28f), radius = 16.dp.toPx(), center = queryPos)
        drawCircle(ext.labSky, radius = 8.dp.toPx(), center = queryPos)
        drawCircle(Color.White, radius = 3.5.dp.toPx(), center = queryPos)

        val qBadge = textMeasurer.measure("QUERY", style = tagStyle.copy(color = ext.labSkySoft))
        drawText(
            qBadge,
            topLeft = Offset(
                (queryPos.x - qBadge.size.width / 2f).coerceIn(6f, w - qBadge.size.width - 6f),
                (queryPos.y - 22.dp.toPx()).coerceAtLeast(4f),
            ),
        )
    }
}
