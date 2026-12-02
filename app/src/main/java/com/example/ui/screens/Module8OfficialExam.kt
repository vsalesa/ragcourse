package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.TimerOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.RagCourseRepository
import com.example.model.BadgeTone
import com.example.model.ExamDifficulty
import com.example.model.ExamQuestion
import com.example.ui.components.ModuleBadgeChip
import com.example.ui.theme.MonoCodeStyle
import com.example.ui.theme.RagAcademyTheme
import java.util.Locale

@Composable
fun Module8OfficialExamPanel(
    examAnswers: Map<Int, Int>,
    bestExamScore: Int,
    xpPoints: Int,
    timerEnabled: Boolean,
    secondsLeft: Int,
    timeExpired: Boolean,
    onToggleTimer: (Boolean) -> Unit,
    onAnswerQuestion: (Int, Int) -> Unit,
    onResetExam: () -> Unit,
) {
    val ext = RagAcademyTheme.colors
    val questions = RagCourseRepository.examQuestions
    val total = questions.size
    val answeredCount = examAnswers.size
    val correctCount = questions.count { q -> examAnswers[q.id] == q.correctIndex }

    val mins = secondsLeft / 60
    val secs = secondsLeft % 60
    val clockText = String.format(Locale.US, "%02d:%02d", mins, secs)

    val scoreHeadline = when {
        timeExpired -> "Tiempo agotado — $correctCount / $total aciertos"
        answeredCount == total -> {
            val rank = when {
                correctCount == total -> "¡Arquitecto RAG Certificado!"
                correctCount >= 6 -> "¡Nivel Senior Sobresaliente!"
                correctCount >= 4 -> "¡Buen avance! Repasa los módulos fallados"
                else -> "Repasa los laboratorios e inténtalo de nuevo"
            }
            "$correctCount / $total aciertos — $rank"
        }
        else -> "$correctCount aciertos ($answeredCount de $total respondidas)"
    }

    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        ModuleBadgeChip(
            text = "Módulo 8 • Simulador de Examen Oficial",
            tone = BadgeTone.AMBER,
        )

        Text(
            text = "Examen Oficial Pro: 8 Escenarios de Producción",
            style = MaterialTheme.typography.headlineMedium,
            color = ext.textPrimary,
        )

        Text(
            text = "Cada respuesta correcta suma +40 XP y guarda tu mejor puntuación histórica en el dispositivo.",
            style = MaterialTheme.typography.bodyLarge,
            color = ext.textSecondary,
        )

        // Exam Control Header (Best Score + Optional 3-min Countdown Switch)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(ext.cardSubtleSurface)
                .border(1.dp, ext.cardBorder, RoundedCornerShape(16.dp))
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Icon(
                    imageVector = Icons.Rounded.EmojiEvents,
                    contentDescription = null,
                    tint = ext.amberAccent,
                    modifier = Modifier.size(20.dp),
                )
                Column {
                    Text(
                        text = "MEJOR PUNTUACIÓN",
                        style = MaterialTheme.typography.labelSmall,
                        color = ext.textMuted,
                    )
                    Text(
                        text = "$bestExamScore / $total • $xpPoints XP",
                        style = MonoCodeStyle.copy(fontWeight = FontWeight.Bold),
                        color = ext.textPrimary,
                        modifier = Modifier.testTag("exam_best_score"),
                    )
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                if (timerEnabled) {
                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(
                                if (secondsLeft <= 30 || timeExpired) ext.roseSoftBg else ext.primarySoftBg
                            )
                            .padding(horizontal = 10.dp, vertical = 5.dp),
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Timer,
                                contentDescription = null,
                                tint = if (secondsLeft <= 30 || timeExpired) ext.roseAccent else ext.primaryAccent,
                                modifier = Modifier.size(14.dp),
                            )
                            Text(
                                text = clockText,
                                style = MonoCodeStyle.copy(fontWeight = FontWeight.Bold),
                                color = if (secondsLeft <= 30 || timeExpired) ext.roseText else ext.primaryAccent,
                                modifier = Modifier.testTag("exam_timer_clock"),
                            )
                        }
                    }
                } else {
                    Icon(
                        imageVector = Icons.Rounded.TimerOff,
                        contentDescription = null,
                        tint = ext.textMuted,
                        modifier = Modifier.size(18.dp),
                    )
                }

                Switch(
                    checked = timerEnabled,
                    onCheckedChange = onToggleTimer,
                    modifier = Modifier.testTag("exam_timer_quick_switch"),
                )
            }
        }

        if (timeExpired) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(ext.roseSoftBg)
                    .border(1.dp, ext.roseAccent, RoundedCornerShape(12.dp))
                    .padding(12.dp),
            ) {
                Text(
                    text = "Se acabó el tiempo de 3 minutos. Revisa tus respuestas o pulsa \"Reiniciar Examen\" para intentarlo de nuevo.",
                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                    color = ext.roseText,
                )
            }
        }

        // 8 Exam Question Cards
        questions.forEach { q ->
            OfficialExamQuestionCard(
                question = q,
                selectedOption = examAnswers[q.id],
                lockedByTimer = timeExpired,
                onSelectOption = { optIdx -> onAnswerQuestion(q.id, optIdx) },
            )
        }

        // Final Score & Reset Banner
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(18.dp))
                .background(Brush.linearGradient(listOf(ext.bannerStart, ext.bannerEnd)))
                .border(1.dp, ext.cardBorder, RoundedCornerShape(18.dp))
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(
                text = "RESULTADO DEL EXAMEN OFICIAL",
                style = MaterialTheme.typography.labelSmall,
                color = ext.headerMuted,
            )
            Text(
                text = scoreHeadline,
                style = MaterialTheme.typography.titleLarge,
                color = Color.White,
                modifier = Modifier.testTag("exam_score_text"),
            )
            Button(
                onClick = onResetExam,
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = ext.primaryAccent,
                    contentColor = if (ext.isHighContrast) Color.Black else Color.White,
                ),
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("reset_exam_button"),
            ) {
                Icon(
                    imageVector = Icons.Rounded.Refresh,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = stringResource(R.string.btn_reset_exam),
                    style = MaterialTheme.typography.labelLarge,
                )
            }
        }
    }
}

@Composable
private fun OfficialExamQuestionCard(
    question: ExamQuestion,
    selectedOption: Int?,
    lockedByTimer: Boolean,
    onSelectOption: (Int) -> Unit,
) {
    val ext = RagAcademyTheme.colors
    val isAnswered = selectedOption != null
    val isCorrect = selectedOption == question.correctIndex

    val (diffBg, diffFg) = when (question.difficulty) {
        ExamDifficulty.BASIC -> ext.emeraldSoftBg to ext.emeraldText
        ExamDifficulty.INTERMEDIATE -> ext.amberSoftBg to ext.amberText
        ExamDifficulty.ADVANCED -> ext.roseSoftBg to ext.roseText
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(ext.cardSubtleSurface)
            .border(1.dp, ext.cardBorder, RoundedCornerShape(16.dp))
            .padding(15.dp)
            .testTag("exam_question_${question.id}"),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        // Topic & Difficulty Badges
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(6.dp))
                    .background(ext.primarySoftBg)
                    .padding(horizontal = 8.dp, vertical = 3.dp),
            ) {
                Text(
                    text = question.topic.uppercase(),
                    style = MonoCodeStyle.copy(fontWeight = FontWeight.Bold),
                    color = ext.primaryAccent,
                )
            }
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(6.dp))
                    .background(diffBg)
                    .padding(horizontal = 8.dp, vertical = 3.dp),
            ) {
                Text(
                    text = question.difficulty.label.uppercase(),
                    style = MonoCodeStyle.copy(fontWeight = FontWeight.Bold),
                    color = diffFg,
                )
            }
        }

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
                    .clickable(enabled = !isAnswered && !lockedByTimer) { onSelectOption(oIdx) }
                    .minimumInteractiveComponentSize()
                    .padding(horizontal = 13.dp, vertical = 11.dp)
                    .testTag("exam_q${question.id}_opt$oIdx"),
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
                    text = (if (isCorrect) "+40 XP • Correcto: " else "Revisar: ") + question.explanation,
                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                    color = if (isCorrect) ext.emeraldText else ext.roseText,
                )
            }
        }
    }
}
