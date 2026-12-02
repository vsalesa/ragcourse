package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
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
import androidx.compose.material.icons.rounded.AccountTree
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Compress
import androidx.compose.material.icons.rounded.FactCheck
import androidx.compose.material.icons.rounded.ImageSearch
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.SmartToy
import androidx.compose.material.icons.rounded.SwapVert
import androidx.compose.material.icons.rounded.TrackChanges
import androidx.compose.material.icons.rounded.Undo
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.RagCourseRepository
import com.example.model.BadgeTone
import com.example.model.ProductionChecklistItem
import com.example.model.QuizQuestion
import com.example.model.RerankDocument
import com.example.ui.components.AnalogyCalloutCard
import com.example.ui.components.ConceptInfoCard
import com.example.ui.components.LabQueryPill
import com.example.ui.components.ModuleBadgeChip
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.MonoCodeStyle
import com.example.ui.theme.RagAcademyTheme
import com.example.ui.theme.Slate600
import com.example.ui.theme.Slate700
import java.util.Locale

@Composable
fun Module5RerankingPanel(
    isReranked: Boolean,
    onToggleRerank: () -> Unit,
) {
    val ext = RagAcademyTheme.colors
    val sortedDocs = remember(isReranked) {
        RagCourseRepository.rerankDocuments.sortedByDescending { doc ->
            if (isReranked) doc.rerankScore else doc.vecScore
        }
    }

    Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
        ModuleBadgeChip(
            text = "Módulo 5 • Optimización Estrella",
            tone = BadgeTone.EMERALD,
        )

        Text(
            text = "Re-ranking (Cross-Encoders): El secreto de los RAG profesionales",
            style = MaterialTheme.typography.headlineMedium,
            color = ext.textPrimary,
        )

        Text(
            text = buildAnnotatedString {
                append("Si solo pudieras añadir ")
                withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.textPrimary)) {
                    append("una técnica de optimización")
                }
                append(" a tu primer RAG para mejorar drásticamente la calidad de las respuestas, sería el ")
                withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.emeraldAccent)) {
                    append("Re-ranking")
                }
                append(".")
            },
            style = MaterialTheme.typography.bodyLarge,
            color = ext.textSecondary,
        )

        AnalogyCalloutCard(
            title = "La analogía del proceso de selección de personal",
            icon = Icons.Rounded.TrackChanges,
            body = buildAnnotatedString {
                withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.textPrimary)) {
                    append("Paso 1 — Búsqueda inicial (Bi-Encoder): ")
                }
                append("Es como un filtro rápido que escanea 100.000 currículums en 20 milisegundos y selecciona los ")
                withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.textPrimary)) {
                    append("Top-50 candidatos")
                }
                append(". Es muy rápido, pero comete errores porque mira la pregunta y el documento por separado.\n\n")
                withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.textPrimary)) {
                    append("Paso 2 — Re-ranking (Cross-Encoder): ")
                }
                append("Es el entrevistador experto que lee con lupa esos 50 candidatos ")
                withStyle(SpanStyle(fontStyle = FontStyle.Italic)) {
                    append("frente a frente")
                }
                append(" con la pregunta exacta, les pone una nota real de 0 a 1, y se queda solo con el ")
                withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.textPrimary)) {
                    append("Top-3 perfecto")
                }
                append(" para enviárselo al LLM.")
            },
        )

        // Bi-Encoder vs Cross-Encoder comparison table
        EncoderComparisonTable()

        // Interactive Re-ranking Simulator
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(ext.labContainer)
                .border(1.dp, ext.labBorder, RoundedCornerShape(20.dp))
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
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
                    text = "Simulador Interactivo de Re-ranking (Top-5 ➔ Top-3)",
                    style = MaterialTheme.typography.titleSmall,
                    color = ext.labSky,
                )
            }

            Button(
                onClick = onToggleRerank,
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isReranked) Slate600 else ext.emeraldAccent,
                    contentColor = Color.White,
                ),
                contentPadding = PaddingValues(horizontal = 18.dp, vertical = 12.dp),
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
                        "Ver antes del Re-ranking (Solo Vectores)"
                    } else {
                        "Aplicar Re-ranking (Cross-Encoder)"
                    },
                    style = MaterialTheme.typography.labelLarge,
                )
            }

            LabQueryPill(
                queryText = "Pregunta: \"¿Puedo cancelar mi suscripción anual y recibir reembolso después de 20 días?\"",
            )

            Text(
                text = buildAnnotatedString {
                    append("Estado actual: ")
                    if (isReranked) {
                        withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.labEmerald)) {
                            append("Después del Re-ranking (Cross-Encoder)")
                        }
                        append(" — El ruido fue eliminado y los 3 documentos clave subieron al Top-3.")
                    } else {
                        withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.labAmber)) {
                            append("Resultados brutos de Búsqueda Vectorial")
                        }
                        append(" — Fíjate cómo un texto sobre un 20% de descuento se coló en el #1.")
                    }
                },
                style = MaterialTheme.typography.bodySmall,
                color = ext.labTextMuted,
                modifier = Modifier.testTag("rerank_status_subtitle"),
            )

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                sortedDocs.forEachIndexed { idx, doc ->
                    RerankDocumentCard(
                        rank = idx + 1,
                        doc = doc,
                        isReranked = isReranked,
                    )
                }
            }
        }
    }
}

@Composable
private fun EncoderComparisonTable() {
    val ext = RagAcademyTheme.colors
    val rows = listOf(
        Triple("Cómo analiza", "Vectores por separado", "Lee [Pregunta + Doc] juntos"),
        Triple("Velocidad", "Ultra rápido (millones)", "Más lento (Top 20-100)"),
        Triple("Precisión", "Media (falsos positivos)", "Muy alta (matices y negaciones)"),
        Triple("Modelos", "text-embedding-3, BGE-M3, Gemini", "Cohere Rerank, BGE-Reranker-v2, Jina"),
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(ext.cardSurface)
            .border(1.dp, ext.cardBorder, RoundedCornerShape(16.dp)),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(ext.cardSubtleSurface)
                .padding(horizontal = 12.dp, vertical = 11.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(
                text = "Factor",
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                color = ext.textPrimary,
                modifier = Modifier.weight(0.85f),
            )
            Text(
                text = "Bi-Encoder",
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                color = ext.primaryAccent,
                modifier = Modifier.weight(1.05f),
            )
            Text(
                text = "Cross-Encoder",
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                color = ext.emeraldAccent,
                modifier = Modifier.weight(1.1f),
            )
        }

        rows.forEachIndexed { idx, (factor, bi, cross) ->
            HorizontalDivider(color = ext.cardBorder)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text(
                    text = factor,
                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                    color = ext.textPrimary,
                    modifier = Modifier.weight(0.85f),
                )
                Text(
                    text = bi,
                    style = if (idx == 3) MonoCodeStyle else MaterialTheme.typography.bodySmall,
                    color = ext.textSecondary,
                    modifier = Modifier.weight(1.05f),
                )
                Text(
                    text = cross,
                    style = if (idx == 3) MonoCodeStyle else MaterialTheme.typography.bodySmall,
                    color = ext.textPrimary,
                    modifier = Modifier.weight(1.1f),
                )
            }
        }
    }
}

@Composable
private fun RerankDocumentCard(
    rank: Int,
    doc: RerankDocument,
    isReranked: Boolean,
) {
    val ext = RagAcademyTheme.colors
    val isTop3 = rank <= 3
    val score = if (isReranked) doc.rerankScore else doc.vecScore
    val animatedScore by animateFloatAsState(
        targetValue = score,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "rerank_score_${doc.id}",
    )
    val cardAlpha by animateFloatAsState(
        targetValue = if (isReranked && !isTop3) 0.56f else 1f,
        label = "rerank_alpha_${doc.id}",
    )
    val borderColor by animateColorAsState(
        targetValue = when {
            isReranked && isTop3 -> ext.labEmerald
            isReranked -> Slate700
            else -> ext.labBorder
        },
        label = "rerank_border_${doc.id}",
    )
    val bgColor by animateColorAsState(
        targetValue = if (isReranked && isTop3) ext.labEmerald.copy(alpha = 0.12f) else ext.labCardBg,
        label = "rerank_bg_${doc.id}",
    )
    val rankBg by animateColorAsState(
        targetValue = if (isReranked && isTop3) ext.emeraldAccent else ext.labInnerSurface,
        label = "rank_bg_${doc.id}",
    )

    val statusText = when {
        isReranked && isTop3 -> "Al LLM (Top-3)"
        isReranked -> "Descartado"
        isTop3 -> "Pasaría al LLM"
        else -> "Fuera de Top-3"
    }
    val statusColor = when {
        isReranked && isTop3 -> ext.labEmerald
        isReranked -> ext.labRose
        isTop3 -> ext.labAmber
        else -> ext.labTextMuted
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .alpha(cardAlpha)
            .clip(RoundedCornerShape(14.dp))
            .background(bgColor)
            .border(1.dp, borderColor, RoundedCornerShape(14.dp))
            .padding(13.dp)
            .testTag("rerank_doc_${doc.id}"),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(rankBg),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "#$rank",
                    style = MonoCodeStyle.copy(fontWeight = FontWeight.Bold),
                    color = Color.White,
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Doc ${doc.id}",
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
                            .background(if (isReranked && isTop3) ext.labEmerald else ext.labSky),
                    )
                }
            }

            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = String.format(Locale.US, "%.2f", animatedScore),
                    style = MonoCodeStyle.copy(fontWeight = FontWeight.Bold),
                    color = if (isReranked && isTop3) ext.labEmerald else ext.labSky,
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
            style = MaterialTheme.typography.bodyMedium,
            color = ext.labTextPrimary,
        )

        Text(
            text = if (isReranked) doc.rerankReason else doc.vecReason,
            style = MaterialTheme.typography.bodySmall,
            color = ext.labTextMuted,
        )
    }
}

@Composable
fun Module6AdvancedRagPanel(
    isWide: Boolean,
) {
    val ext = RagAcademyTheme.colors

    Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
        ModuleBadgeChip(text = "Módulo 6 • Más Allá de lo Básico")

        Text(
            text = "Post-Retrieval y Arquitecturas Avanzadas",
            style = MaterialTheme.typography.headlineMedium,
            color = ext.textPrimary,
        )

        Text(
            text = buildAnnotatedString {
                append("Una vez dominas ")
                withStyle(SpanStyle(fontStyle = FontStyle.Italic, fontWeight = FontWeight.SemiBold, color = ext.textPrimary)) {
                    append("Chunking + Búsqueda Híbrida + Re-ranking")
                }
                append(", ya superas al 80% de los sistemas RAG actuales. Aquí tienes el último empujón y los tipos de RAG avanzados para casos complejos.")
            },
            style = MaterialTheme.typography.bodyLarge,
            color = ext.textSecondary,
        )

        AdaptiveCardGroup(isWide = isWide, columns = 2) { mod ->
            ConceptInfoCard(
                title = "Compresión Contextual",
                description = "Elimina las frases de relleno dentro de los chunks ganadores antes de enviarlos al LLM. Ahorras dinero en tokens y reduces distracciones.",
                icon = Icons.Rounded.Compress,
                accentColor = ext.primaryAccent,
                modifier = mod,
            )
            ConceptInfoCard(
                title = "Anti \"Lost in the Middle\"",
                description = buildAnnotatedString {
                    append("Los LLMs prestan menos atención a los documentos situados en medio de un prompt largo. Truco: pon los mejores documentos al ")
                    withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.textPrimary)) {
                        append("principio y al final")
                    }
                    append(".")
                },
                icon = Icons.Rounded.SwapVert,
                accentColor = ext.cyanAccent,
                modifier = mod,
            )
        }

        Text(
            text = "¿Cuándo evolucionar a otra arquitectura RAG?",
            style = MaterialTheme.typography.titleLarge,
            color = ext.textPrimary,
        )

        AdaptiveCardGroup(isWide = isWide, columns = 2) { mod ->
            ConceptInfoCard(
                title = "GraphRAG",
                description = buildAnnotatedString {
                    append("Añade un ")
                    withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.textPrimary)) {
                        append("Grafo de Conocimiento")
                    }
                    append(" para conectar entidades entre cientos de documentos. Ideal para preguntas globales tipo ")
                    withStyle(SpanStyle(fontStyle = FontStyle.Italic)) {
                        append("\"¿Qué proveedores dependen del mismo fabricante?\"")
                    }
                    append(".")
                },
                icon = Icons.Rounded.AccountTree,
                accentColor = ext.violetAccent,
                modifier = mod,
            )
            ConceptInfoCard(
                title = "Corrective RAG (CRAG)",
                description = buildAnnotatedString {
                    append("Si tras el Re-ranking ningún documento supera un umbral mínimo de calidad (ej. 0.5), el sistema ")
                    withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.textPrimary)) {
                        append("descarta el ruido")
                    }
                    append(" y busca en la web o responde \"No tengo esa información\".")
                },
                icon = Icons.Rounded.FactCheck,
                accentColor = ext.amberAccent,
                modifier = mod,
            )
        }

        AdaptiveCardGroup(isWide = isWide, columns = 2) { mod ->
            ConceptInfoCard(
                title = "Agentic RAG",
                description = "Un agente autónomo decide si consultar tu base vectorial, lanzar una consulta SQL, llamar a una API o hacer varias búsquedas seguidas hasta resolver el problema.",
                icon = Icons.Rounded.SmartToy,
                accentColor = ext.emeraldAccent,
                modifier = mod,
            )
            ConceptInfoCard(
                title = "Multimodal RAG",
                description = buildAnnotatedString {
                    append("Usa modelos visión-lenguaje (como ")
                    withStyle(SpanStyle(fontStyle = FontStyle.Italic, fontFamily = JetBrainsMonoFontFamily)) {
                        append("ColPali")
                    }
                    append(") para indexar directamente páginas de PDF con tablas complejas, planos y gráficos sin romper su formato al extraer texto.")
                },
                icon = Icons.Rounded.ImageSearch,
                accentColor = ext.roseAccent,
                modifier = mod,
            )
        }
    }
}

@Composable
fun Module7QuizPanel(
    quizAnswers: Map<Int, Int>,
    checkedChecklistIds: Set<Int>,
    onAnswerQuiz: (Int, Int) -> Unit,
    onResetQuiz: () -> Unit,
    onToggleChecklist: (Int) -> Unit,
) {
    val ext = RagAcademyTheme.colors
    val questions = RagCourseRepository.quizQuestions
    val answeredCount = quizAnswers.size
    val correctCount = questions.count { q -> quizAnswers[q.id] == q.correctIndex }

    val scoreHeadline = if (answeredCount == questions.size) {
        val rankMsg = when {
            correctCount == questions.size -> "¡Nivel Experto!"
            correctCount >= 3 -> "¡Muy buen trabajo!"
            else -> "Repasa los simuladores e inténtalo de nuevo"
        }
        "$correctCount / ${questions.size} aciertos — $rankMsg"
    } else {
        "$correctCount aciertos ($answeredCount de ${questions.size} respondidas)"
    }

    Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
        ModuleBadgeChip(
            text = "Módulo 7 • Evaluación Final",
            tone = BadgeTone.AMBER,
        )

        Text(
            text = "Reto Práctico: Diagnostica como un Ingeniero de RAG",
            style = MaterialTheme.typography.headlineMedium,
            color = ext.textPrimary,
        )

        Text(
            text = "Responde a estos 4 casos reales para comprobar que dominas las técnicas aprendidas. Recibirás explicación inmediata en cada pregunta.",
            style = MaterialTheme.typography.bodyLarge,
            color = ext.textSecondary,
        )

        questions.forEach { q ->
            QuizQuestionCard(
                question = q,
                selectedOption = quizAnswers[q.id],
                onSelectOption = { optIdx -> onAnswerQuiz(q.id, optIdx) },
            )
        }

        // Score banner
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(18.dp))
                .background(Brush.linearGradient(listOf(ext.bannerStart, ext.bannerEnd)))
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(
                text = "TU PUNTUACIÓN FINAL",
                style = MaterialTheme.typography.labelSmall,
                color = ext.headerMuted,
            )
            Text(
                text = scoreHeadline,
                style = MaterialTheme.typography.titleLarge,
                color = Color.White,
                modifier = Modifier.testTag("quiz_score_text"),
            )
            Button(
                onClick = onResetQuiz,
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = ext.primaryAccent,
                    contentColor = Color.White,
                ),
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("reset_quiz_button"),
            ) {
                Icon(
                    imageVector = Icons.Rounded.Refresh,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = stringResource(R.string.btn_reset_quiz),
                    style = MaterialTheme.typography.labelLarge,
                )
            }
        }

        // Interactive Production Gold Checklist
        ProductionGoldChecklistCard(
            items = RagCourseRepository.productionChecklist,
            checkedIds = checkedChecklistIds,
            onToggleItem = onToggleChecklist,
        )
    }
}

@Composable
private fun QuizQuestionCard(
    question: QuizQuestion,
    selectedOption: Int?,
    onSelectOption: (Int) -> Unit,
) {
    val ext = RagAcademyTheme.colors
    val isAnswered = selectedOption != null
    val isCorrect = selectedOption == question.correctIndex

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(ext.cardSubtleSurface)
            .border(1.dp, ext.cardBorder, RoundedCornerShape(16.dp))
            .padding(16.dp)
            .testTag("quiz_question_${question.id}"),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Text(
            text = question.question,
            style = MaterialTheme.typography.titleSmall,
            color = ext.textPrimary,
        )

        question.options.forEachIndexed { oIdx, optionText ->
            val bg = when {
                !isAnswered -> ext.cardSurface
                oIdx == question.correctIndex -> ext.emeraldSoftBg
                oIdx == selectedOption -> ext.roseSoftBg
                else -> ext.cardSurface
            }
            val border = when {
                !isAnswered -> ext.cardBorder
                oIdx == question.correctIndex -> ext.emeraldAccent
                oIdx == selectedOption -> ext.roseAccent
                else -> ext.cardBorder
            }
            val textColor = when {
                !isAnswered -> ext.textPrimary
                oIdx == question.correctIndex -> ext.emeraldText
                oIdx == selectedOption -> ext.roseText
                else -> ext.textMuted
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(bg)
                    .border(1.2.dp, border, RoundedCornerShape(12.dp))
                    .clickable(enabled = !isAnswered) { onSelectOption(oIdx) }
                    .minimumInteractiveComponentSize()
                    .padding(horizontal = 14.dp, vertical = 12.dp)
                    .testTag("quiz_q${question.id}_opt$oIdx"),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = optionText,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = if (isAnswered && oIdx == question.correctIndex) FontWeight.Bold else FontWeight.Medium,
                    ),
                    color = textColor,
                )
            }
        }

        AnimatedVisibility(
            visible = isAnswered,
            enter = fadeIn() + expandVertically(),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(if (isCorrect) ext.emeraldSoftBg else ext.roseSoftBg)
                    .padding(12.dp),
            ) {
                Text(
                    text = (if (isCorrect) "Correcto: " else "Revisar: ") + question.explanation,
                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                    color = if (isCorrect) ext.emeraldText else ext.roseText,
                )
            }
        }
    }
}

@Composable
private fun ProductionGoldChecklistCard(
    items: List<ProductionChecklistItem>,
    checkedIds: Set<Int>,
    onToggleItem: (Int) -> Unit,
) {
    val ext = RagAcademyTheme.colors

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(Brush.linearGradient(listOf(ext.analogyStart, ext.analogyEnd)))
            .border(1.dp, ext.primarySoftBorder, RoundedCornerShape(18.dp))
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Icon(
                imageVector = Icons.Rounded.Verified,
                contentDescription = null,
                tint = ext.emeraldAccent,
                modifier = Modifier.size(20.dp),
            )
            Text(
                text = "Tu Checklist de Oro para Producción",
                style = MaterialTheme.typography.titleMedium,
                color = ext.primaryAccent,
                modifier = Modifier.weight(1f),
            )
            Text(
                text = "${checkedIds.size}/${items.size}",
                style = MonoCodeStyle.copy(fontWeight = FontWeight.Bold),
                color = ext.emeraldAccent,
            )
        }

        items.forEach { item ->
            val checked = item.id in checkedIds
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(ext.cardSurface.copy(alpha = 0.85f))
                    .border(
                        1.dp,
                        if (checked) ext.emeraldAccent else ext.cardBorder,
                        RoundedCornerShape(12.dp),
                    )
                    .clickable { onToggleItem(item.id) }
                    .minimumInteractiveComponentSize()
                    .padding(12.dp)
                    .testTag("checklist_item_${item.id}"),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Icon(
                    imageVector = if (checked) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                    contentDescription = null,
                    tint = if (checked) ext.emeraldAccent else ext.textMuted,
                    modifier = Modifier
                        .padding(top = 2.dp)
                        .size(20.dp),
                )
                Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    Text(
                        text = "${item.id}. ${item.title}",
                        style = MaterialTheme.typography.titleSmall,
                        color = ext.textPrimary,
                    )
                    Text(
                        text = item.detail,
                        style = MaterialTheme.typography.bodySmall,
                        color = ext.textSecondary,
                    )
                }
            }
        }
    }
}
