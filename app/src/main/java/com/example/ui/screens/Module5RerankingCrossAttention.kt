package com.example.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.GppBad
import androidx.compose.material.icons.rounded.Hub
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.Undo
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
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
import androidx.compose.ui.draw.alpha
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.RagCourseRepository
import com.example.model.AnimationSpeed
import com.example.model.BadgeTone
import com.example.model.DepthLevel
import com.example.model.EncoderVisualMode
import com.example.model.RerankDocument
import com.example.ui.components.DepthTechnicalBlock
import com.example.ui.components.LabQueryPill
import com.example.ui.components.ModuleBadgeChip
import com.example.ui.theme.MonoCodeStyle
import com.example.ui.theme.RagAcademyTheme
import com.example.ui.theme.Slate600
import com.example.ui.theme.Slate700
import java.util.Locale
import kotlin.math.PI
import kotlin.math.sin

@Composable
fun Module5RerankingCrossAttentionPanel(
    encoderMode: EncoderVisualMode,
    isReranked: Boolean,
    cragCutoff: Float,
    depthLevel: DepthLevel,
    animationSpeed: AnimationSpeed,
    onSelectEncoderMode: (EncoderVisualMode) -> Unit,
    onToggleRerank: () -> Unit,
    onUpdateCragCutoff: (Float) -> Unit,
) {
    val ext = RagAcademyTheme.colors
    var animPhase by remember { mutableFloatStateOf(0f) }

    LaunchedEffect(encoderMode, animationSpeed) {
        var lastNanos = withFrameNanos { it }
        while (true) {
            val now = withFrameNanos { it }
            val dt = ((now - lastNanos) / 1_000_000_000f).coerceIn(0f, 0.08f)
            lastNanos = now
            animPhase = (animPhase + dt * 1.15f * animationSpeed.multiplier) % 100f
        }
    }

    val sortedDocs = remember(isReranked) {
        RagCourseRepository.rerankDocuments.sortedByDescending { doc ->
            if (isReranked) doc.rerankScore else doc.vecScore
        }
    }

    val passingDocs = remember(sortedDocs, isReranked, cragCutoff) {
        sortedDocs.filter { doc ->
            val score = if (isReranked) doc.rerankScore else doc.vecScore
            score >= cragCutoff
        }
    }
    val top3PassingIds = remember(passingDocs) {
        passingDocs.take(3).map { it.id }.toSet()
    }

    Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
        ModuleBadgeChip(
            text = "Módulo 5 • Re-ranking y Atención Cruzada",
            tone = BadgeTone.EMERALD,
        )

        Text(
            text = "Cross-Encoders, Atención Cruzada y Umbral CRAG",
            style = MaterialTheme.typography.headlineMedium,
            color = ext.textPrimary,
        )

        Text(
            text = "Compara cómo procesan el texto un Bi-Encoder y un Cross-Encoder, y luego ejecuta el reordenamiento en vivo sobre 6 candidatos con control de umbral de seguridad.",
            style = MaterialTheme.typography.bodyLarge,
            color = ext.textSecondary,
        )

        // Interactive Bi-Encoder vs Cross-Encoder Cross-Attention Animation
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
                    imageVector = Icons.Rounded.Hub,
                    contentDescription = null,
                    tint = ext.labSky,
                    modifier = Modifier.size(18.dp),
                )
                Text(
                    text = "VISUALIZADOR DE ATENCIÓN: BI-ENCODER VS CROSS-ENCODER",
                    style = MaterialTheme.typography.labelSmall,
                    color = ext.labSky,
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                EncoderVisualMode.entries.forEach { mode ->
                    val active = encoderMode == mode
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(10.dp))
                            .background(if (active) ext.primaryAccent else ext.labInnerSurface)
                            .border(
                                1.dp,
                                if (active) ext.labSky else ext.labBorder,
                                RoundedCornerShape(10.dp),
                            )
                            .clickable { onSelectEncoderMode(mode) }
                            .minimumInteractiveComponentSize()
                            .padding(horizontal = 10.dp, vertical = 10.dp)
                            .testTag("encoder_mode_${mode.name}"),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = mode.label,
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = if (active) {
                                if (ext.isHighContrast) Color.Black else Color.White
                            } else {
                                ext.labTextSecondary
                            },
                        )
                    }
                }
            }

            EncoderAttentionCanvas(
                mode = encoderMode,
                phase = animPhase,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(215.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(ext.labCardBg)
                    .border(1.dp, ext.labBorder, RoundedCornerShape(14.dp)),
            )

            Text(
                text = if (encoderMode == EncoderVisualMode.BI_ENCODER) {
                    "Bi-Encoder: la Pregunta y el Documento se comprimen en dos cajas aisladas sin interactuar palabra a palabra. Ultra rápido, pero sufre falsos positivos léxicos."
                } else {
                    "Cross-Encoder: concatena [Pregunta + Documento] en un solo Transformer con líneas brillantes de atención cruzada token a token. Detecta contradicciones como \"20 días\" frente a \"límite 14 días\"."
                },
                style = MaterialTheme.typography.bodySmall,
                color = if (encoderMode == EncoderVisualMode.CROSS_ENCODER) ext.labEmeraldSoft else ext.labTextMuted,
            )
        }

        // 6-Document Candidate Rerank Simulator + CRAG Cutoff Slider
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
                    imageVector = Icons.Rounded.Bolt,
                    contentDescription = null,
                    tint = ext.labEmerald,
                    modifier = Modifier.size(20.dp),
                )
                Text(
                    text = "SIMULADOR EN VIVO: 6 CANDIDATOS + CUTOFF CRAG",
                    style = MaterialTheme.typography.labelSmall,
                    color = ext.labSky,
                )
            }

            LabQueryPill(
                queryText = "Consulta: \"¿Puedo pedir reembolso de mi suscripción anual tras 20 días?\"",
            )

            Button(
                onClick = onToggleRerank,
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isReranked) Slate600 else ext.emeraldAccent,
                    contentColor = if (ext.isHighContrast) Color.Black else Color.White,
                ),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .minimumInteractiveComponentSize()
                    .testTag("toggle_rerank_button"),
            ) {
                Icon(
                    imageVector = if (isReranked) Icons.Rounded.Undo else Icons.Rounded.Bolt,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (isReranked) {
                        "Volver a Resultados Brutos (Solo Vectores)"
                    } else {
                        "Ejecutar Cross-Encoder Rerank"
                    },
                    style = MaterialTheme.typography.labelLarge,
                )
            }

            // CRAG Cutoff Slider (0.00 to 0.95)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(ext.labInnerSurface)
                    .border(1.dp, ext.labBorder, RoundedCornerShape(12.dp))
                    .padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Security,
                            contentDescription = null,
                            tint = ext.labAmber,
                            modifier = Modifier.size(16.dp),
                        )
                        Text(
                            text = "Umbral mínimo / Cutoff CRAG",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = ext.labTextPrimary,
                        )
                    }
                    Text(
                        text = String.format(Locale.US, "≥ %.2f", cragCutoff),
                        style = MonoCodeStyle.copy(fontWeight = FontWeight.Bold),
                        color = ext.labAmber,
                        modifier = Modifier.testTag("crag_cutoff_value"),
                    )
                }
                Slider(
                    value = cragCutoff,
                    onValueChange = onUpdateCragCutoff,
                    valueRange = 0.00f..0.95f,
                    colors = SliderDefaults.colors(
                        thumbColor = ext.labAmber,
                        activeTrackColor = ext.labAmber,
                        inactiveTrackColor = ext.labCardBg,
                    ),
                    modifier = Modifier.testTag("crag_cutoff_slider"),
                )
                Text(
                    text = "Documentos que superan el umbral: ${passingDocs.size} de ${sortedDocs.size} (pasan al LLM máx. Top-3).",
                    style = MaterialTheme.typography.bodySmall,
                    color = ext.labTextMuted,
                )
            }

            // CRAG Anti-Hallucination Safety Alert if 0 docs pass threshold!
            if (passingDocs.isEmpty()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(ext.labRose.copy(alpha = 0.18f))
                        .border(1.5.dp, ext.labRose, RoundedCornerShape(14.dp))
                        .padding(14.dp)
                        .testTag("crag_safety_alert"),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.Top,
                ) {
                    Icon(
                        imageVector = Icons.Rounded.GppBad,
                        contentDescription = null,
                        tint = ext.labRose,
                        modifier = Modifier.size(22.dp),
                    )
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = "ALERTA DE SEGURIDAD CRAG — GENERACIÓN BLOQUEADA",
                            style = MaterialTheme.typography.labelSmall,
                            color = ext.labRoseSoft,
                        )
                        Text(
                            text = "Ningún documento supera el umbral de confianza (${String.format(Locale.US, "%.2f", cragCutoff)}). El sistema aborta la llamada al LLM y responde con fallback seguro para evitar alucinaciones.",
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                            color = ext.labTextPrimary,
                        )
                    }
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(9.dp)) {
                sortedDocs.forEachIndexed { idx, doc ->
                    val activeScore = if (isReranked) doc.rerankScore else doc.vecScore
                    val passesCutoff = activeScore >= cragCutoff
                    val selectedForLlm = doc.id in top3PassingIds
                    RerankCandidateCard(
                        rank = idx + 1,
                        doc = doc,
                        isReranked = isReranked,
                        passesCutoff = passesCutoff,
                        selectedForLlm = selectedForLlm,
                    )
                }
            }
        }

        DepthTechnicalBlock(
            depthLevel = depthLevel,
            intermediateNote = "Modelos líderes en producción: BGE-Reranker-v2-M3 (open-source multilingüe), Cohere Rerank v3.5 y Jina Reranker v2. Aplica siempre un umbral de confianza (0.35 - 0.55) calibrado con tu set de evaluación.",
            seniorLatencyNote = "Latencia Cross-Encoder en GPU (FP16) para 50 pares de 300 tokens: ~45-90 ms. En CPU cuantizado (ONNX INT8): ~180-260 ms.",
            seniorPythonTitle = "SENIOR • CROSS-ENCODER RERANKING + CRAG CUTOFF (PYTHON)",
            seniorPythonCode = """
from sentence_transformers import CrossEncoder

reranker = CrossEncoder("BAAI/bge-reranker-v2-m3", max_length=512)

def rerank_with_crag(query: str, docs: list[str], cutoff: float = 0.45, top_k: int = 3):
    pairs = [(query, d) for d in docs]
    scores = reranker.predict(pairs, apply_softmax=False)
    ranked = sorted(zip(docs, scores), key=lambda x: x[1], reverse=True)
    verified = [(d, float(s)) for d, s in ranked if s >= cutoff][:top_k]
    if not verified:
        return None  # Activa fallback seguro CRAG (evita alucinación)
    return verified
            """,
        )
    }
}

@Composable
private fun EncoderAttentionCanvas(
    mode: EncoderVisualMode,
    phase: Float,
    modifier: Modifier = Modifier,
) {
    val ext = RagAcademyTheme.colors
    val textMeasurer = rememberTextMeasurer()
    val tokenStyle = MonoCodeStyle.copy(fontSize = 9.5.sp, fontWeight = FontWeight.Bold)
    val qTokens = listOf("reembolso", "anual", "20 días", "cancelar")
    val dTokens = listOf("devolución", "límite", "14 días", "plan")

    // Strong semantic attention couplings (qIdx, dIdx, weight)
    val strongPairs = remember {
        mapOf(
            (0 to 0) to 1.0f,
            (2 to 2) to 1.0f,
            (2 to 1) to 0.85f,
            (1 to 3) to 0.78f,
            (3 to 1) to 0.72f,
        )
    }

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        if (mode == EncoderVisualMode.BI_ENCODER) {
            val boxW = w * 0.40f
            val boxH = h * 0.62f
            val leftBox = Offset(w * 0.05f, h * 0.14f)
            val rightBox = Offset(w * 0.55f, h * 0.14f)

            // Two isolated encoder boxes
            drawRoundRect(ext.labInnerSurface, leftBox, Size(boxW, boxH), CornerRadius(12.dp.toPx()))
            drawRoundRect(ext.labSky, leftBox, Size(boxW, boxH), CornerRadius(12.dp.toPx()), style = Stroke(2f))
            drawRoundRect(ext.labInnerSurface, rightBox, Size(boxW, boxH), CornerRadius(12.dp.toPx()))
            drawRoundRect(ext.labAmber, rightBox, Size(boxW, boxH), CornerRadius(12.dp.toPx()), style = Stroke(2f))

            // Vertical isolation barrier
            drawLine(
                color = ext.labRose.copy(alpha = 0.75f),
                start = Offset(w * 0.50f, h * 0.10f),
                end = Offset(w * 0.50f, h * 0.78f),
                strokeWidth = 2.5f,
            )

            val qHdr = textMeasurer.measure("ENCODER A (QUERY)", style = tokenStyle.copy(fontSize = 8.5.sp, color = ext.labSkySoft))
            val dHdr = textMeasurer.measure("ENCODER B (DOC)", style = tokenStyle.copy(fontSize = 8.5.sp, color = ext.labAmberSoft))
            drawText(qHdr, topLeft = Offset(leftBox.x + (boxW - qHdr.size.width) / 2f, leftBox.y + 8.dp.toPx()))
            drawText(dHdr, topLeft = Offset(rightBox.x + (boxW - dHdr.size.width) / 2f, rightBox.y + 8.dp.toPx()))

            qTokens.forEachIndexed { idx, tok ->
                val y = leftBox.y + 30.dp.toPx() + idx * 23.dp.toPx()
                val m = textMeasurer.measure(tok, style = tokenStyle.copy(color = Color.White))
                drawText(m, topLeft = Offset(leftBox.x + (boxW - m.size.width) / 2f, y))
            }
            dTokens.forEachIndexed { idx, tok ->
                val y = rightBox.y + 30.dp.toPx() + idx * 23.dp.toPx()
                val m = textMeasurer.measure(tok, style = tokenStyle.copy(color = Color.White))
                drawText(m, topLeft = Offset(rightBox.x + (boxW - m.size.width) / 2f, y))
            }

            // Bottom cosine comparison of compressed vectors
            val botY = h * 0.88f
            drawLine(ext.labSky, Offset(leftBox.x + boxW / 2f, leftBox.y + boxH), Offset(w * 0.36f, botY), 2f)
            drawLine(ext.labAmber, Offset(rightBox.x + boxW / 2f, rightBox.y + boxH), Offset(w * 0.64f, botY), 2f)
            val cosLbl = textMeasurer.measure("cos(v_q, v_d) • Sin cruce léxico", style = tokenStyle.copy(fontSize = 9.sp, color = ext.labRoseSoft))
            drawText(cosLbl, topLeft = Offset((w - cosLbl.size.width) / 2f, botY - cosLbl.size.height / 2f))
        } else {
            // Cross-Encoder: Glowing full cross-attention matrix between Query tokens and Doc tokens
            val leftX = w * 0.16f
            val rightX = w * 0.84f
            val qCenters = qTokens.indices.map { i -> Offset(leftX, h * (0.20f + i * 0.20f)) }
            val dCenters = dTokens.indices.map { i -> Offset(rightX, h * (0.20f + i * 0.20f)) }

            val hdr = textMeasurer.measure("[CLS] PREGUNTA [SEP] DOCUMENTO — ATENCIÓN CRUZADA", style = tokenStyle.copy(fontSize = 8.5.sp, color = ext.labEmeraldSoft))
            drawText(hdr, topLeft = Offset((w - hdr.size.width) / 2f, 8.dp.toPx()))

            // Draw all-to-all cross attention lines
            for (qi in qCenters.indices) {
                for (di in dCenters.indices) {
                    val weight = strongPairs[qi to di] ?: 0.18f
                    val pulse = 0.65f + 0.35f * sin((phase * 2.5f + qi * 0.9f + di * 0.6f) * PI / 2.0).toFloat()
                    val isStrong = weight > 0.5f
                    val lineColor = if (isStrong) {
                        ext.labEmerald.copy(alpha = (weight * pulse).coerceIn(0.35f, 1f))
                    } else {
                        ext.labSky.copy(alpha = 0.18f)
                    }
                    drawLine(
                        color = lineColor,
                        start = qCenters[qi] + Offset(36.dp.toPx(), 0f),
                        end = dCenters[di] - Offset(36.dp.toPx(), 0f),
                        strokeWidth = if (isStrong) 3.4f * pulse else 1.1f,
                    )
                    // Travelling attention spark on strong connections
                    if (isStrong) {
                        val sparkT = ((phase * 0.45f + qi * 0.27f + di * 0.19f) % 1f)
                        val startP = qCenters[qi] + Offset(36.dp.toPx(), 0f)
                        val endP = dCenters[di] - Offset(36.dp.toPx(), 0f)
                        val sp = Offset(startP.x + (endP.x - startP.x) * sparkT, startP.y + (endP.y - startP.y) * sparkT)
                        drawCircle(ext.labEmeraldSoft, radius = 3.2.dp.toPx(), center = sp)
                    }
                }
            }

            // Draw Token Chips
            val chipW = 72.dp.toPx()
            val chipH = 26.dp.toPx()
            qTokens.forEachIndexed { i, tok ->
                val c = qCenters[i]
                drawRoundRect(ext.labInnerSurface, Offset(c.x - chipW / 2f, c.y - chipH / 2f), Size(chipW, chipH), CornerRadius(8.dp.toPx()))
                drawRoundRect(ext.labSky, Offset(c.x - chipW / 2f, c.y - chipH / 2f), Size(chipW, chipH), CornerRadius(8.dp.toPx()), style = Stroke(1.6f))
                val m = textMeasurer.measure(tok, style = tokenStyle.copy(color = Color.White))
                drawText(m, topLeft = Offset(c.x - m.size.width / 2f, c.y - m.size.height / 2f))
            }
            dTokens.forEachIndexed { i, tok ->
                val c = dCenters[i]
                drawRoundRect(ext.labInnerSurface, Offset(c.x - chipW / 2f, c.y - chipH / 2f), Size(chipW, chipH), CornerRadius(8.dp.toPx()))
                drawRoundRect(ext.labEmerald, Offset(c.x - chipW / 2f, c.y - chipH / 2f), Size(chipW, chipH), CornerRadius(8.dp.toPx()), style = Stroke(1.6f))
                val m = textMeasurer.measure(tok, style = tokenStyle.copy(color = Color.White))
                drawText(m, topLeft = Offset(c.x - m.size.width / 2f, c.y - m.size.height / 2f))
            }
        }
    }
}

@Composable
private fun RerankCandidateCard(
    rank: Int,
    doc: RerankDocument,
    isReranked: Boolean,
    passesCutoff: Boolean,
    selectedForLlm: Boolean,
) {
    val ext = RagAcademyTheme.colors
    val score = if (isReranked) doc.rerankScore else doc.vecScore
    val animatedScore by animateFloatAsState(
        targetValue = score,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "rerank_score_${doc.id}",
    )
    val cardAlpha by animateFloatAsState(
        targetValue = if (!passesCutoff || (isReranked && !selectedForLlm)) 0.48f else 1f,
        label = "rerank_alpha_${doc.id}",
    )
    val borderColor by animateColorAsState(
        targetValue = when {
            !passesCutoff -> ext.labRose.copy(alpha = 0.55f)
            isReranked && selectedForLlm -> ext.labEmerald
            selectedForLlm -> ext.labAmber.copy(alpha = 0.7f)
            else -> Slate700
        },
        label = "rerank_border_${doc.id}",
    )

    val statusText = when {
        !passesCutoff -> "Filtrado (< cutoff)"
        isReranked && selectedForLlm -> "Al LLM (Top-3)"
        isReranked -> "Descartado"
        selectedForLlm -> "Pasaría al LLM"
        else -> "Fuera de Top-3"
    }
    val statusColor = when {
        !passesCutoff -> ext.labRose
        isReranked && selectedForLlm -> ext.labEmerald
        isReranked -> ext.labRose
        selectedForLlm -> ext.labAmber
        else -> ext.labTextMuted
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .alpha(cardAlpha)
            .clip(RoundedCornerShape(14.dp))
            .background(if (isReranked && selectedForLlm && passesCutoff) ext.labEmerald.copy(alpha = 0.11f) else ext.labCardBg)
            .border(1.dp, borderColor, RoundedCornerShape(14.dp))
            .padding(12.dp)
            .testTag("rerank_doc_${doc.id}"),
        verticalArrangement = Arrangement.spacedBy(7.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(RoundedCornerShape(9.dp))
                    .background(if (isReranked && selectedForLlm && passesCutoff) ext.emeraldAccent else ext.labInnerSurface),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "#$rank",
                    style = MonoCodeStyle.copy(fontWeight = FontWeight.Bold),
                    color = if (isReranked && selectedForLlm && passesCutoff && ext.isHighContrast) Color.Black else Color.White,
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${doc.id} • ${doc.source}",
                    style = MonoCodeStyle,
                    color = ext.labTextMuted,
                )
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(5.dp)
                        .clip(CircleShape)
                        .background(ext.labInnerSurface),
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(animatedScore.coerceIn(0.03f, 1f))
                            .height(5.dp)
                            .clip(CircleShape)
                            .background(if (isReranked && selectedForLlm && passesCutoff) ext.labEmerald else ext.labSky),
                    )
                }
            }

            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = String.format(Locale.US, "%.2f", animatedScore),
                    style = MonoCodeStyle.copy(fontWeight = FontWeight.Bold),
                    color = if (passesCutoff && isReranked && selectedForLlm) ext.labEmerald else ext.labSky,
                )
                Text(
                    text = statusText.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = statusColor,
                )
            }
        }

        Text(
            text = doc.text,
            style = MaterialTheme.typography.bodySmall,
            color = ext.labTextPrimary,
        )

        Text(
            text = if (isReranked) doc.rerankReason else doc.vecReason,
            style = MaterialTheme.typography.bodySmall,
            color = ext.labTextMuted,
        )
    }
}
