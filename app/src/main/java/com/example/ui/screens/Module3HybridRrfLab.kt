package com.example.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Balance
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.example.data.RagCourseRepository
import com.example.model.BadgeTone
import com.example.model.DepthLevel
import com.example.model.RrfCandidateDoc
import com.example.ui.components.AnalogyCalloutCard
import com.example.ui.components.DepthTechnicalBlock
import com.example.ui.components.ModuleBadgeChip
import com.example.ui.theme.MonoCodeStyle
import com.example.ui.theme.RagAcademyTheme
import java.util.Locale
import kotlin.math.roundToInt

private data class ScoredRrfDoc(
    val doc: RrfCandidateDoc,
    val score: Double,
)

@Composable
fun Module3HybridRrfLabPanel(
    rrfK: Int,
    vectorWeightPercent: Int,
    depthLevel: DepthLevel,
    onChangeRrfK: (Int) -> Unit,
    onChangeVectorWeight: (Int) -> Unit,
) {
    val ext = RagAcademyTheme.colors
    val wVec = vectorWeightPercent / 100.0
    val wBm25 = (100 - vectorWeightPercent) / 100.0

    val rankedDocs = remember(rrfK, vectorWeightPercent) {
        RagCourseRepository.rrfCandidateDocs
            .map { doc ->
                val score = (wVec / (rrfK + doc.rankVec)) + (wBm25 / (rrfK + doc.rankBm25))
                ScoredRrfDoc(doc = doc, score = score)
            }
            .sortedByDescending { it.score }
    }
    val maxScore = rankedDocs.maxOfOrNull { it.score }?.coerceAtLeast(0.0001) ?: 1.0
    val winner = rankedDocs.first()

    val dynamicInsight = when {
        vectorWeightPercent >= 80 -> "Con peso Vectorial alto (${vectorWeightPercent}%), el motor semántico domina e ignora coincidencias exactas de código."
        vectorWeightPercent <= 20 -> "Con peso BM25 alto (${100 - vectorWeightPercent}%), la coincidencia léxica literal gana aunque el documento sea solo una lista de precios."
        rrfK <= 5 -> "Con k=$rrfK (muy bajo), el outlier #1 solitario (1/(${rrfK}+1)) aplasta al documento de consenso #2/#2. ¡Peligro de sobre-ponderar un solo motor!"
        else -> "Con k=$rrfK (suavizado estándar), gana \"${winner.doc.id}\" (${winner.doc.tag}): RRF premia el consenso sólido entre Vectores y BM25."
    }

    Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
        ModuleBadgeChip(
            text = "Módulo 3 • Laboratorio Matemático RRF",
            tone = BadgeTone.AMBER,
        )

        Text(
            text = "Búsqueda Híbrida y Reciprocal Rank Fusion (RRF)",
            style = MaterialTheme.typography.headlineMedium,
            color = ext.textPrimary,
        )

        AnalogyCalloutCard(
            title = "¿Por qué NO podemos sumar scores de Vectores + BM25 directamente?",
            icon = Icons.Rounded.WarningAmber,
            body = buildAnnotatedString {
                append("La similitud coseno vive acotada entre ")
                withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.textPrimary)) {
                    append("0.0 y 1.0")
                }
                append(", mientras que BM25 no tiene techo (puede dar ")
                withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.textPrimary)) {
                    append("14.2 o 22.8")
                }
                append("). Si los sumaras directamente, BM25 aplastaría siempre a los vectores. ")
                withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.primaryAccent)) {
                    append("RRF ignora las escalas brutas y fusiona únicamente las posiciones (ranks).")
                }
            },
        )

        // Interactive RRF Math Lab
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
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Icon(
                    imageVector = Icons.Rounded.Calculate,
                    contentDescription = null,
                    tint = ext.labAmber,
                    modifier = Modifier.size(18.dp),
                )
                Text(
                    text = "FÓRMULA RRF EN VIVO",
                    style = MaterialTheme.typography.labelSmall,
                    color = ext.labAmberSoft,
                )
            }

            // Live Formula Card
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(ext.labCardBg)
                    .border(1.dp, ext.labSky.copy(alpha = 0.45f), RoundedCornerShape(12.dp))
                    .padding(12.dp),
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "RRF(d) = w_vec / (k + rank_vec) + w_bm25 / (k + rank_bm25)",
                        style = MonoCodeStyle.copy(fontWeight = FontWeight.Bold),
                        color = ext.labSkySoft,
                    )
                    Text(
                        text = String.format(
                            Locale.US,
                            "Valores activos: w_vec=%.2f  •  w_bm25=%.2f  •  k=%d",
                            wVec,
                            wBm25,
                            rrfK,
                        ),
                        style = MonoCodeStyle,
                        color = ext.labEmeraldSoft,
                    )
                }
            }

            // Slider 1: Smoothing constant k (1..100, default 60)
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "Constante de suavizado k",
                        style = MaterialTheme.typography.titleSmall,
                        color = ext.labTextPrimary,
                    )
                    Text(
                        text = "k = $rrfK",
                        style = MonoCodeStyle.copy(fontWeight = FontWeight.Bold),
                        color = ext.labAmber,
                        modifier = Modifier.testTag("rrf_k_value"),
                    )
                }
                Slider(
                    value = rrfK.toFloat(),
                    onValueChange = { onChangeRrfK(it.roundToInt()) },
                    valueRange = 1f..100f,
                    colors = SliderDefaults.colors(
                        thumbColor = ext.labAmber,
                        activeTrackColor = ext.labAmber,
                        inactiveTrackColor = ext.labInnerSurface,
                    ),
                    modifier = Modifier.testTag("rrf_k_slider"),
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text("k=1 (Outlier domina)", style = MaterialTheme.typography.bodySmall, color = ext.labTextMuted)
                    Text("k=60 (Estándar)", style = MaterialTheme.typography.bodySmall, color = ext.labEmeraldSoft)
                    Text("k=100", style = MaterialTheme.typography.bodySmall, color = ext.labTextMuted)
                }
            }

            // Slider 2: Relative Weight Vector vs BM25 (0..100%)
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "Peso Vectorial vs BM25",
                        style = MaterialTheme.typography.titleSmall,
                        color = ext.labTextPrimary,
                    )
                    Text(
                        text = "Vec $vectorWeightPercent% / BM25 ${100 - vectorWeightPercent}%",
                        style = MonoCodeStyle.copy(fontWeight = FontWeight.Bold),
                        color = ext.labSky,
                        modifier = Modifier.testTag("rrf_weight_value"),
                    )
                }
                Slider(
                    value = vectorWeightPercent.toFloat(),
                    onValueChange = { onChangeVectorWeight(it.roundToInt()) },
                    valueRange = 0f..100f,
                    colors = SliderDefaults.colors(
                        thumbColor = ext.labSky,
                        activeTrackColor = ext.labSky,
                        inactiveTrackColor = ext.labInnerSurface,
                    ),
                    modifier = Modifier.testTag("rrf_weight_slider"),
                )
            }

            // Dynamic mathematical insight banner
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(
                        if (winner.doc.id == "D1") ext.labEmerald.copy(alpha = 0.14f)
                        else ext.labAmber.copy(alpha = 0.14f)
                    )
                    .border(
                        1.dp,
                        if (winner.doc.id == "D1") ext.labEmerald.copy(alpha = 0.45f)
                        else ext.labAmber.copy(alpha = 0.45f),
                        RoundedCornerShape(10.dp),
                    )
                    .padding(10.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.Top,
            ) {
                Icon(
                    imageVector = Icons.Rounded.Balance,
                    contentDescription = null,
                    tint = if (winner.doc.id == "D1") ext.labEmerald else ext.labAmber,
                    modifier = Modifier
                        .padding(top = 2.dp)
                        .size(16.dp),
                )
                Text(
                    text = dynamicInsight,
                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                    color = ext.labTextPrimary,
                    modifier = Modifier.testTag("rrf_insight_text"),
                )
            }

            // Live Auto-Reordering 4-Document Table with Animated Score Bars
            Column(verticalArrangement = Arrangement.spacedBy(9.dp)) {
                rankedDocs.forEachIndexed { idx, entry ->
                    RrfDocRow(
                        position = idx + 1,
                        entry = entry,
                        barFraction = (entry.score / maxScore).toFloat(),
                    )
                }
            }
        }

        DepthTechnicalBlock(
            depthLevel = depthLevel,
            intermediateNote = "El valor k=60 viene del paper original de Cormack et al. (2009): suaviza el impacto de posiciones extremas y evita que un documento #1 en un solo motor eclipse a uno consistentemente alto en ambos.",
            seniorLatencyNote = "Coste computacional de RRF sobre Top-100 candidatos: O(N log N) en memoria, < 1.5 ms en Python o Rust.",
            seniorPythonTitle = "SENIOR • IMPLEMENTACIÓN REAL DE RRF EN PYTHON",
            seniorPythonCode = """
def rrf_fusion(
    vec_ids: list[str],
    bm25_ids: list[str],
    k: int = 60,
    w_vec: float = 0.5,
    w_bm25: float = 0.5,
) -> list[tuple[str, float]]:
    scores: dict[str, float] = {}
    for rank, doc_id in enumerate(vec_ids, start=1):
        scores[doc_id] = scores.get(doc_id, 0.0) + w_vec / (k + rank)
    for rank, doc_id in enumerate(bm25_ids, start=1):
        scores[doc_id] = scores.get(doc_id, 0.0) + w_bm25 / (k + rank)
    return sorted(scores.items(), key=lambda x: x[1], reverse=True)
            """,
        )
    }
}

@Composable
private fun RrfDocRow(
    position: Int,
    entry: ScoredRrfDoc,
    barFraction: Float,
) {
    val ext = RagAcademyTheme.colors
    val isFirst = position == 1
    val animBar by animateFloatAsState(
        targetValue = barFraction.coerceIn(0.08f, 1f),
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "rrf_bar_${entry.doc.id}",
    )
    val border by animateColorAsState(
        targetValue = if (isFirst) ext.labEmerald else ext.labBorder,
        label = "rrf_border_${entry.doc.id}",
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(if (isFirst) ext.labEmerald.copy(alpha = 0.1f) else ext.labCardBg)
            .border(1.dp, border, RoundedCornerShape(12.dp))
            .padding(12.dp)
            .testTag("rrf_row_${entry.doc.id}"),
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(if (isFirst) ext.emeraldAccent else ext.labInnerSurface),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "#$position",
                    style = MonoCodeStyle.copy(fontWeight = FontWeight.Bold),
                    color = if (isFirst && ext.isHighContrast) Color.Black else Color.White,
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = entry.doc.title,
                    style = MaterialTheme.typography.titleSmall,
                    color = ext.labTextPrimary,
                )
                Text(
                    text = "${entry.doc.tag} • Vec ${entry.doc.rawVecScore} / BM25 ${entry.doc.rawBm25Score}",
                    style = MonoCodeStyle,
                    color = ext.labTextMuted,
                )
            }
            Text(
                text = String.format(Locale.US, "%.4f", entry.score),
                style = MonoCodeStyle.copy(fontWeight = FontWeight.Bold),
                color = if (isFirst) ext.labEmerald else ext.labSky,
            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(CircleShape)
                .background(ext.labInnerSurface),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(animBar)
                    .height(6.dp)
                    .clip(CircleShape)
                    .background(if (isFirst) ext.labEmerald else ext.labSky),
            )
        }
    }
}
