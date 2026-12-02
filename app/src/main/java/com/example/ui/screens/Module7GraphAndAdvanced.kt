package com.example.ui.screens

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
import androidx.compose.material.icons.rounded.AccountTree
import androidx.compose.material.icons.rounded.FactCheck
import androidx.compose.material.icons.rounded.ImageSearch
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.SmartToy
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.RagCourseRepository
import com.example.model.AnimationSpeed
import com.example.model.BadgeTone
import com.example.model.DepthLevel
import com.example.ui.components.AdaptiveCardGroup
import com.example.ui.components.ConceptInfoCard
import com.example.ui.components.DepthTechnicalBlock
import com.example.ui.components.LabQueryPill
import com.example.ui.components.ModuleBadgeChip
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.MonoCodeStyle
import com.example.ui.theme.RagAcademyTheme

@Composable
fun Module7GraphAndAdvancedPanel(
    graphReplayToken: Int,
    depthLevel: DepthLevel,
    animationSpeed: AnimationSpeed,
    isWide: Boolean,
    onReplayGraph: () -> Unit,
) {
    val ext = RagAcademyTheme.colors
    val hops = RagCourseRepository.graphHops

    // Progress from 0.0 to 4.0 across the 4 multi-hop stages
    var hopProgress by remember { mutableFloatStateOf(0f) }

    LaunchedEffect(graphReplayToken, animationSpeed) {
        hopProgress = 0.15f
        var lastNanos = withFrameNanos { it }
        while (hopProgress < 4.0f) {
            val now = withFrameNanos { it }
            val dt = ((now - lastNanos) / 1_000_000_000f).coerceIn(0f, 0.08f)
            lastNanos = now
            hopProgress = (hopProgress + dt * 0.65f * animationSpeed.multiplier).coerceAtMost(4.0f)
        }
    }

    val activeHopIdx = (hopProgress.toInt()).coerceIn(0, hops.lastIndex)

    Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
        ModuleBadgeChip(
            text = "Módulo 7 • GraphRAG, CRAG, Agentic y ColPali",
            tone = BadgeTone.VIOLET,
        )

        Text(
            text = "Arquitecturas Avanzadas: Multi-Hop y Multimodalidad",
            style = MaterialTheme.typography.headlineMedium,
            color = ext.textPrimary,
        )

        Text(
            text = "Cuando la respuesta no vive en un solo párrafo sino repartida en relaciones entre documentos o dentro de planos PDF, evolucionamos hacia GraphRAG, Agentes y RAG Multimodal.",
            style = MaterialTheme.typography.bodyLarge,
            color = ext.textSecondary,
        )

        // GraphRAG 4-Hop Interactive Animation Lab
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
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AccountTree,
                        contentDescription = null,
                        tint = ext.labPurple,
                        modifier = Modifier.size(18.dp),
                    )
                    Text(
                        text = "GRAPHRAG • ANIMACIÓN MULTI-HOP (4 SALTOS)",
                        style = MaterialTheme.typography.labelSmall,
                        color = ext.labPurpleSoft,
                    )
                }
                Text(
                    text = "Salto ${activeHopIdx + 1}/4",
                    style = MonoCodeStyle.copy(fontWeight = FontWeight.Bold),
                    color = ext.labEmerald,
                )
            }

            LabQueryPill(
                queryText = "Consulta global: \"¿Qué producto final sufre retrasos si se bloquea el Puerto de Busan?\"",
            )

            GraphMultiHopCanvas(
                hopProgress = hopProgress,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(225.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(ext.labCardBg)
                    .border(1.dp, ext.labBorder, RoundedCornerShape(14.dp)),
            )

            // Current hop explanation caption
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(ext.labInnerSurface)
                    .border(1.dp, ext.labPurple.copy(alpha = 0.45f), RoundedCornerShape(10.dp))
                    .padding(11.dp),
            ) {
                Text(
                    text = hops[activeHopIdx].detail,
                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                    color = ext.labTextPrimary,
                    modifier = Modifier.testTag("graph_hop_caption"),
                )
            }

            Button(
                onClick = onReplayGraph,
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = ext.violetAccent,
                    contentColor = if (ext.isHighContrast) Color.Black else Color.White,
                ),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 11.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .minimumInteractiveComponentSize()
                    .testTag("replay_graph_button"),
            ) {
                Icon(
                    imageVector = Icons.Rounded.Replay,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Relanzar Animación Multi-Hop",
                    style = MaterialTheme.typography.labelLarge,
                )
            }
        }

        // Comparative Cards: CRAG, Agentic RAG, Multimodal RAG (ColPali)
        AdaptiveCardGroup(isWide = isWide, columns = 3) { mod ->
            ConceptInfoCard(
                title = "Corrective RAG (CRAG)",
                description = buildAnnotatedString {
                    append("Evalúa la calidad de lo recuperado antes de generar. Si el score cae bajo el umbral, ")
                    withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.textPrimary)) {
                        append("descarta el ruido")
                    }
                    append(" y dispara búsqueda web o respuesta segura.")
                },
                icon = Icons.Rounded.FactCheck,
                accentColor = ext.amberAccent,
                modifier = mod,
            )
            ConceptInfoCard(
                title = "Agentic RAG",
                description = buildAnnotatedString {
                    append("Un agente autónomo decide en cada turno qué herramienta invocar: ")
                    withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.textPrimary)) {
                        append("Vector DB, SQL, API REST o GraphRAG")
                    }
                    append(", iterando hasta verificar la respuesta.")
                },
                icon = Icons.Rounded.SmartToy,
                accentColor = ext.emeraldAccent,
                modifier = mod,
            )
            ConceptInfoCard(
                title = "Multimodal RAG (ColPali)",
                description = buildAnnotatedString {
                    append("Usa modelos Visión-Lenguaje (")
                    withStyle(SpanStyle(fontFamily = JetBrainsMonoFontFamily, fontStyle = FontStyle.Italic)) {
                        append("ColPali")
                    }
                    append(") que indexan páginas PDF completas como embeddings visuales multi-vector, sin romper tablas complejas ni planos.")
                },
                icon = Icons.Rounded.ImageSearch,
                accentColor = ext.roseAccent,
                modifier = mod,
            )
        }

        DepthTechnicalBlock(
            depthLevel = depthLevel,
            intermediateNote = "No uses GraphRAG para preguntas simples de FAQ (añade coste de extracción de entidades). Resérvalo para análisis de impacto en cadena, compliance corporativo e inteligencia financiera.",
            seniorLatencyNote = "ColPali elimina el frágil pipeline OCR + parser de tablas: indexa ~0.4s/página en GPU y usa MaxSim Late Interaction para recuperar páginas exactas.",
            seniorPythonTitle = "SENIOR • CONSULTA CYPHER MULTI-HOP (GRAPHRAG)",
            seniorPythonCode = """
MATCH path = (hub:Puerto {nombre: "Puerto Busan"})
  -[:BLOQUEA_RUTA]->(nav:Naviera)
  -[:TRANSPORTA_LOTE]->(comp:Componente)
  -[:COMPONENTE_DE]->(prod:Producto)
RETURN hub.nombre, nav.nombre, comp.nombre, prod.nombre AS producto_afectado
            """,
        )
    }
}

@Composable
private fun GraphMultiHopCanvas(
    hopProgress: Float,
    modifier: Modifier = Modifier,
) {
    val ext = RagAcademyTheme.colors
    val hops = RagCourseRepository.graphHops
    val textMeasurer = rememberTextMeasurer()
    val mono = MonoCodeStyle.copy(fontSize = 9.sp, fontWeight = FontWeight.Bold)

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        // Zig-zag clean layout so all 4 hops + edge labels fit clearly on portrait phones
        val nodeCenters = listOf(
            Offset(w * 0.22f, h * 0.24f), // 0: Puerto Busan
            Offset(w * 0.76f, h * 0.24f), // 1: Naviera K-Line
            Offset(w * 0.24f, h * 0.76f), // 2: Chip Sensor-X
            Offset(w * 0.78f, h * 0.76f), // 3: Producto Z-Pro
        )

        // Draw connecting edges with travelling signal pulses
        for (i in 0 until 3) {
            val a = nodeCenters[i]
            val b = nodeCenters[i + 1]
            val edgeProgress = (hopProgress - i).coerceIn(0f, 1f)
            val isLit = edgeProgress > 0.05f

            drawLine(
                color = if (isLit) ext.labPurple.copy(alpha = 0.85f) else ext.labBorder.copy(alpha = 0.45f),
                start = a,
                end = b,
                strokeWidth = if (isLit) 3.5f else 2f,
            )

            if (edgeProgress in 0.05f..0.98f) {
                val p = Offset(a.x + (b.x - a.x) * edgeProgress, a.y + (b.y - a.y) * edgeProgress)
                drawCircle(ext.labSky.copy(alpha = 0.3f), radius = 11.dp.toPx(), center = p)
                drawCircle(ext.labSky, radius = 5.5.dp.toPx(), center = p)
            }

            // Edge relation badge at midpoint
            val edgeText = hops[i + 1].edgeLabel
            if (edgeText != null) {
                val mid = Offset((a.x + b.x) / 2f, (a.y + b.y) / 2f)
                val measured = textMeasurer.measure(
                    edgeText,
                    style = mono.copy(
                        fontSize = 8.5.sp,
                        color = if (isLit) ext.labSkySoft else ext.labTextMuted,
                    ),
                )
                drawRoundRect(
                    color = ext.labCardBg,
                    topLeft = Offset(mid.x - measured.size.width / 2f - 5.dp.toPx(), mid.y - measured.size.height / 2f - 2.dp.toPx()),
                    size = Size(measured.size.width + 10.dp.toPx(), measured.size.height + 4.dp.toPx()),
                    cornerRadius = CornerRadius(6.dp.toPx()),
                )
                drawText(
                    measured,
                    topLeft = Offset(mid.x - measured.size.width / 2f, mid.y - measured.size.height / 2f),
                )
            }
        }

        // Draw 4 Knowledge Graph Nodes
        val boxW = 112.dp.toPx()
        val boxH = 48.dp.toPx()
        hops.forEachIndexed { idx, hop ->
            val center = nodeCenters[idx]
            val unlocked = hopProgress >= idx + 0.1f
            val isFinalReached = idx == 3 && hopProgress >= 3.2f
            val accent = when {
                isFinalReached -> ext.labEmerald
                unlocked && idx == 0 -> ext.labRose
                unlocked -> ext.labPurple
                else -> ext.labBorder
            }

            val topLeft = Offset(center.x - boxW / 2f, center.y - boxH / 2f)
            if (unlocked) {
                drawRoundRect(
                    color = accent.copy(alpha = 0.22f),
                    topLeft = Offset(topLeft.x - 4.dp.toPx(), topLeft.y - 4.dp.toPx()),
                    size = Size(boxW + 8.dp.toPx(), boxH + 8.dp.toPx()),
                    cornerRadius = CornerRadius(14.dp.toPx()),
                )
            }
            drawRoundRect(
                color = ext.labInnerSurface,
                topLeft = topLeft,
                size = Size(boxW, boxH),
                cornerRadius = CornerRadius(11.dp.toPx()),
            )
            drawRoundRect(
                color = accent,
                topLeft = topLeft,
                size = Size(boxW, boxH),
                cornerRadius = CornerRadius(11.dp.toPx()),
                style = Stroke(width = if (unlocked) 2.5f else 1.2f),
            )

            val titleM = textMeasurer.measure(
                hop.nodeTitle,
                style = mono.copy(color = if (unlocked) Color.White else ext.labTextMuted),
            )
            val typeM = textMeasurer.measure(
                hop.nodeType,
                style = mono.copy(fontSize = 8.sp, fontWeight = FontWeight.Normal, color = accent),
            )
            drawText(titleM, topLeft = Offset(center.x - titleM.size.width / 2f, center.y - titleM.size.height + 1.dp.toPx()))
            drawText(typeM, topLeft = Offset(center.x - typeM.size.width / 2f, center.y + 3.dp.toPx()))
        }
    }
}
