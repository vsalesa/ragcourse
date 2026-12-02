package com.example.ui.screens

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.BusinessCenter
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.example.data.RagCourseRepository
import com.example.model.BadgeTone
import com.example.model.DepthLevel
import com.example.model.PreRetrievalTechnique
import com.example.ui.components.DarkLabSandbox
import com.example.ui.components.DepthTechnicalBlock
import com.example.ui.components.LabResultCard
import com.example.ui.components.LabTone
import com.example.ui.components.ModuleBadgeChip
import com.example.ui.theme.RagAcademyTheme

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun Module4PreRetrievalPanel(
    selectedCaseIndex: Int,
    selectedTab: PreRetrievalTechnique,
    depthLevel: DepthLevel,
    onSelectCase: (Int) -> Unit,
    onSelectTab: (PreRetrievalTechnique) -> Unit,
) {
    val ext = RagAcademyTheme.colors
    val cases = RagCourseRepository.businessCases
    val activeCase = cases[selectedCaseIndex.coerceIn(0, cases.lastIndex)]

    Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
        ModuleBadgeChip(
            text = "Módulo 4 • Pre-Retrieval (3 Casos Reales)",
            tone = BadgeTone.PRIMARY,
        )

        Text(
            text = "Transformando la Pregunta ANTES de Buscar",
            style = MaterialTheme.typography.headlineMedium,
            color = ext.textPrimary,
        )

        Text(
            text = "Combina 3 escenarios reales de empresa con 4 técnicas de ingeniería de consultas para ver cómo cambia lo que llega a tu buscador.",
            style = MaterialTheme.typography.bodyLarge,
            color = ext.textSecondary,
        )

        // Business Case Selector Card
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(ext.cardSubtleSurface)
                .border(1.dp, ext.cardBorder, RoundedCornerShape(16.dp))
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Icon(
                    imageVector = Icons.Rounded.BusinessCenter,
                    contentDescription = null,
                    tint = ext.primaryAccent,
                    modifier = Modifier.size(18.dp),
                )
                Text(
                    text = "1. ELIGE UN CASO DE NEGOCIO REAL",
                    style = MaterialTheme.typography.labelSmall,
                    color = ext.primaryAccent,
                )
            }

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                cases.forEach { scenario ->
                    val selected = scenario.id == activeCase.id
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .background(if (selected) ext.primaryAccent else ext.cardSurface)
                            .border(
                                1.dp,
                                if (selected) ext.primaryAccent else ext.cardBorder,
                                RoundedCornerShape(10.dp),
                            )
                            .clickable { onSelectCase(scenario.id) }
                            .minimumInteractiveComponentSize()
                            .padding(horizontal = 12.dp, vertical = 9.dp)
                            .testTag("business_case_${scenario.id}"),
                    ) {
                        Text(
                            text = scenario.shortTitle,
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = if (selected) {
                                if (ext.isHighContrast) Color.Black else Color.White
                            } else {
                                ext.textPrimary
                            },
                        )
                    }
                }
            }
        }

        // 4 Technique Tabs in Dark Lab
        DarkLabSandbox(
            title = "2. Aplica una Técnica de Pre-Retrieval",
            options = PreRetrievalTechnique.entries.map { it to it.label },
            selectedOption = selectedTab,
            onSelectOption = onSelectTab,
            queryText = "Consulta original (${activeCase.shortTitle}): ${activeCase.userQuery}",
            testTagPrefix = "preret_tab",
        ) { tab ->
            when (tab) {
                PreRetrievalTechnique.REWRITE -> {
                    LabResultCard(
                        tag = "Query Rewriting (Autocontenida)",
                        tone = LabTone.GOOD,
                        body = buildAnnotatedString {
                            withStyle(SpanStyle(fontWeight = FontWeight.Bold)) {
                                append(activeCase.rewriteOutput)
                            }
                        },
                        footnote = AnnotatedString(activeCase.rewriteNote),
                    )
                }

                PreRetrievalTechnique.MULTI_QUERY -> {
                    activeCase.multiQueries.forEachIndexed { idx, variant ->
                        LabResultCard(
                            tag = "Variación paralela #${idx + 1}",
                            tone = LabTone.INFO,
                            body = AnnotatedString("\"$variant\""),
                        )
                    }
                    Text(
                        text = "Las 3 búsquedas se ejecutan en paralelo y se fusionan sus resultados eliminando duplicados (RRF).",
                        style = MaterialTheme.typography.bodySmall,
                        color = ext.labTextMuted,
                    )
                }

                PreRetrievalTechnique.SUB_QUESTIONS -> {
                    activeCase.subQuestions.forEachIndexed { idx, subQ ->
                        LabResultCard(
                            tag = "Sub-Pregunta #${idx + 1}",
                            tone = LabTone.GOOD,
                            body = AnnotatedString(subQ),
                        )
                    }
                    Text(
                        text = "Clave para consultas multi-parte o comparativas: garantiza evidencia dedicada para cada entidad antes de sintetizar.",
                        style = MaterialTheme.typography.bodySmall,
                        color = ext.labEmeraldSoft,
                    )
                }

                PreRetrievalTechnique.HYDE -> {
                    LabResultCard(
                        tag = "Documento Hipotético (HyDE) — Se vectoriza este borrador",
                        tone = LabTone.PURPLE,
                        body = buildAnnotatedString {
                            withStyle(SpanStyle(fontStyle = FontStyle.Italic)) {
                                append(activeCase.hydeDraft)
                            }
                        },
                    )
                    // Explicit "When NOT to use HyDE" Warning Card
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(ext.labRose.copy(alpha = 0.14f))
                            .border(1.dp, ext.labRose.copy(alpha = 0.55f), RoundedCornerShape(12.dp))
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.Top,
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.WarningAmber,
                            contentDescription = null,
                            tint = ext.labRose,
                            modifier = Modifier
                                .padding(top = 2.dp)
                                .size(18.dp),
                        )
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = "CUÁNDO NO USAR HyDE",
                                style = MaterialTheme.typography.labelSmall,
                                color = ext.labRoseSoft,
                            )
                            Text(
                                text = activeCase.hydeWarning,
                                style = MaterialTheme.typography.bodySmall,
                                color = ext.labTextPrimary,
                            )
                        }
                    }
                }
            }
        }

        DepthTechnicalBlock(
            depthLevel = depthLevel,
            intermediateNote = "Usa un clasificador ligero (Query Router) para aplicar Sub-Question Decomposition solo en preguntas comparativas o compuestas, ahorrando latencia en consultas simples.",
            seniorLatencyNote = "Latencia típica con modelo flash/mini para Pre-Retrieval: 35-80 ms. Evita encadenar HyDE + Multi-Query a la vez salvo en investigación offline.",
            seniorPythonTitle = "SENIOR • ROUTER DE PRE-RETRIEVAL (PYTHON)",
            seniorPythonCode = """
def choose_pre_retrieval(query: str) -> str:
    if any(k in query.lower() for k in ("compar", "frente a", "vs", "y qué pasa")):
        return "sub_question_decomposition"
    if re.search(r"[A-Z]{2,}-\d+", query):  # Códigos exactos: nunca HyDE
        return "query_rewrite_only"
    return "multi_query_expansion"
            """,
        )
    }
}
