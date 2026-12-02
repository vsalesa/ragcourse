package com.example.ui.components

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.DeleteForever
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.SystemUpdate
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.BuildConfig
import com.example.R
import com.example.data.UpdateCheckState
import com.example.model.AnimationSpeed
import com.example.model.AppThemeMode
import com.example.model.DepthLevel
import com.example.model.RagCourseUiState
import com.example.ui.theme.MonoCodeStyle
import com.example.ui.theme.RagAcademyTheme

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun AdvancedSettingsSheet(
    uiState: RagCourseUiState,
    onDismiss: () -> Unit,
    onSelectTheme: (AppThemeMode) -> Unit,
    onSelectDepth: (DepthLevel) -> Unit,
    onSelectSpeed: (AnimationSpeed) -> Unit,
    onToggleSound: (Boolean) -> Unit,
    onToggleExamTimer: (Boolean) -> Unit,
    onToggleAutoCheckUpdates: (Boolean) -> Unit,
    onUpdateGithubRepo: (String) -> Unit,
    onCheckUpdatesNow: () -> Unit,
    onExportJson: () -> String,
    onResetAllProgress: () -> Unit,
) {
    val ext = RagAcademyTheme.colors
    val context = LocalContext.current
    var exportedJson by remember { mutableStateOf<String?>(null) }
    var copiedFeedback by remember { mutableStateOf(false) }
    var showResetConfirm by remember { mutableStateOf(false) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        containerColor = ext.cardSurface,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Icon(
                    imageVector = Icons.Rounded.Tune,
                    contentDescription = null,
                    tint = ext.primaryAccent,
                    modifier = Modifier.size(24.dp),
                )
                Column {
                    Text(
                        text = stringResource(R.string.settings_title),
                        style = MaterialTheme.typography.titleLarge,
                        color = ext.textPrimary,
                    )
                    Text(
                        text = "Personaliza el laboratorio, tema y profundidad técnica",
                        style = MaterialTheme.typography.bodySmall,
                        color = ext.textMuted,
                    )
                }
            }

            HorizontalDivider(color = ext.cardBorder)

            // 1. Theme selector
            SettingsSectionHeader(icon = Icons.Rounded.Palette, title = "Tema visual")
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                AppThemeMode.entries.forEach { mode ->
                    SelectableSettingChip(
                        label = mode.label,
                        selected = uiState.themeMode == mode,
                        onClick = { onSelectTheme(mode) },
                        testTag = "setting_theme_${mode.name}",
                    )
                }
            }

            // 2. Pedagogical Depth Level
            SettingsSectionHeader(
                icon = Icons.Rounded.Psychology,
                title = "Nivel de profundidad pedagógica",
            )
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                DepthLevel.entries.forEach { level ->
                    val selected = uiState.depthLevel == level
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(if (selected) ext.primarySoftBg else ext.cardSubtleSurface)
                            .border(
                                1.2.dp,
                                if (selected) ext.primaryAccent else ext.cardBorder,
                                RoundedCornerShape(14.dp),
                            )
                            .clickable { onSelectDepth(level) }
                            .minimumInteractiveComponentSize()
                            .padding(horizontal = 14.dp, vertical = 11.dp)
                            .testTag("setting_depth_${level.name}"),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = level.label,
                                style = MaterialTheme.typography.titleSmall,
                                color = if (selected) ext.primaryAccent else ext.textPrimary,
                            )
                            Text(
                                text = level.subtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = ext.textMuted,
                            )
                        }
                        if (level == DepthLevel.SENIOR) {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(ext.emeraldSoftBg)
                                    .padding(horizontal = 8.dp, vertical = 3.dp),
                            ) {
                                Text(
                                    text = "PYTHON",
                                    style = MonoCodeStyle.copy(fontWeight = FontWeight.Bold),
                                    color = ext.emeraldText,
                                )
                            }
                        }
                    }
                }
            }

            // 3. Animation Speed
            SettingsSectionHeader(
                icon = Icons.Rounded.Speed,
                title = "Velocidad de animaciones y cuasi-videos",
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                AnimationSpeed.entries.forEach { speed ->
                    SelectableSettingChip(
                        label = speed.label,
                        selected = uiState.animationSpeed == speed,
                        onClick = { onSelectSpeed(speed) },
                        testTag = "setting_speed_${speed.name}",
                        modifier = Modifier.weight(1f),
                    )
                }
            }

            HorizontalDivider(color = ext.cardBorder)

            // 4. Sound & Timer switches
            SettingsToggleRow(
                icon = Icons.Rounded.VolumeUp,
                title = "Efectos de sonido de interfaz",
                subtitle = "Tonos sutiles al interactuar con laboratorios y examen",
                checked = uiState.soundEffectsEnabled,
                onCheckedChange = onToggleSound,
                testTag = "setting_sound_switch",
            )

            SettingsToggleRow(
                icon = Icons.Rounded.Timer,
                title = "Modo contrarreloj en examen (3 min)",
                subtitle = "Activa temporizador regresivo en el Módulo 8",
                checked = uiState.examTimerEnabled,
                onCheckedChange = onToggleExamTimer,
                testTag = "setting_timer_switch",
            )

            HorizontalDivider(color = ext.cardBorder)

            // 4b. Automatic Updates via GitHub Releases
            SettingsSectionHeader(
                icon = Icons.Rounded.SystemUpdate,
                title = "Actualizaciones automáticas (v${BuildConfig.VERSION_NAME})",
            )

            SettingsToggleRow(
                icon = Icons.Rounded.SystemUpdate,
                title = "Comprobar al abrir la app",
                subtitle = "Avisa automáticamente cuando haya un nuevo APK en GitHub Releases",
                checked = uiState.autoCheckUpdates,
                onCheckedChange = onToggleAutoCheckUpdates,
                testTag = "setting_auto_update_switch",
            )

            OutlinedTextField(
                value = uiState.githubRepo,
                onValueChange = onUpdateGithubRepo,
                singleLine = true,
                label = { Text("Repositorio GitHub (usuario/repo)") },
                placeholder = { Text("ej. tuusuario/academia-rag") },
                supportingText = {
                    Text(
                        text = if (BuildConfig.GITHUB_REPO.isNotBlank()) {
                            "Detectado automáticamente al compilar en GitHub Actions."
                        } else {
                            "Al compilar desde GitHub Actions se rellena automáticamente."
                        },
                        style = MaterialTheme.typography.bodySmall,
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("github_repo_input"),
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                OutlinedButton(
                    onClick = onCheckUpdatesNow,
                    enabled = uiState.updateState !is UpdateCheckState.Checking,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, ext.cyanAccent),
                    modifier = Modifier
                        .weight(1f)
                        .minimumInteractiveComponentSize()
                        .testTag("check_updates_now_button"),
                ) {
                    if (uiState.updateState is UpdateCheckState.Checking) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(16.dp),
                            strokeWidth = 2.dp,
                            color = ext.cyanAccent,
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Comprobando...")
                    } else {
                        Icon(Icons.Rounded.SystemUpdate, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Buscar actualización", style = MaterialTheme.typography.labelLarge)
                    }
                }
            }

            when (val uState = uiState.updateState) {
                is UpdateCheckState.UpToDate -> {
                    Text(
                        text = "Estás al día (v${uState.currentVersion} • build ${BuildConfig.VERSION_CODE}).",
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                        color = ext.emeraldAccent,
                    )
                }
                is UpdateCheckState.NoRepoConfigured -> {
                    Text(
                        text = "Introduce tu usuario/repositorio arriba (o compila en GitHub Actions para detectarlo automáticamente).",
                        style = MaterialTheme.typography.bodySmall,
                        color = ext.amberText,
                    )
                }
                is UpdateCheckState.Error -> {
                    Text(
                        text = uState.message,
                        style = MaterialTheme.typography.bodySmall,
                        color = ext.roseText,
                    )
                }
                is UpdateCheckState.UpdateAvailable -> {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(ext.emeraldSoftBg)
                            .border(1.dp, ext.emeraldAccent, RoundedCornerShape(12.dp))
                            .padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text(
                            text = "Nueva versión v${uState.info.versionName} disponible",
                            style = MaterialTheme.typography.titleSmall,
                            color = ext.emeraldText,
                        )
                        Text(
                            text = uState.info.notes,
                            style = MaterialTheme.typography.bodySmall,
                            color = ext.emeraldText,
                        )
                        Button(
                            onClick = {
                                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(uState.info.releaseUrl))
                                context.startActivity(intent)
                            },
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = ext.emeraldAccent),
                            modifier = Modifier
                                .fillMaxWidth()
                                .minimumInteractiveComponentSize()
                                .testTag("open_release_update_button"),
                        ) {
                            Text("Abrir Release y descargar APK")
                        }
                    }
                }
                else -> Unit
            }

            HorizontalDivider(color = ext.cardBorder)

            // 5. Export JSON & Reset Progress
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                OutlinedButton(
                    onClick = {
                        copiedFeedback = false
                        exportedJson = onExportJson()
                    },
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, ext.primaryAccent),
                    modifier = Modifier
                        .weight(1f)
                        .minimumInteractiveComponentSize()
                        .testTag("export_progress_button"),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Code,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Exportar JSON",
                        style = MaterialTheme.typography.labelLarge,
                    )
                }

                Button(
                    onClick = { showResetConfirm = true },
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ext.roseAccent,
                        contentColor = if (ext.isHighContrast) Color.Black else Color.White,
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .minimumInteractiveComponentSize()
                        .testTag("reset_all_progress_button"),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.DeleteForever,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Reiniciar todo",
                        style = MaterialTheme.typography.labelLarge,
                    )
                }
            }
        }
    }

    if (exportedJson != null) {
        val jsonPayload = exportedJson!!
        AlertDialog(
            onDismissRequest = { exportedJson = null },
            containerColor = ext.cardSurface,
            title = {
                Text(
                    text = stringResource(R.string.export_json_title),
                    style = MaterialTheme.typography.titleLarge,
                    color = ext.textPrimary,
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(ext.codeBg)
                            .border(1.dp, ext.cardBorder, RoundedCornerShape(12.dp))
                            .horizontalScroll(rememberScrollState())
                            .padding(12.dp),
                    ) {
                        Text(
                            text = jsonPayload,
                            style = MonoCodeStyle,
                            color = ext.codeText,
                        )
                    }
                    if (copiedFeedback) {
                        Text(
                            text = "JSON copiado al portapapeles.",
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                            color = ext.emeraldAccent,
                        )
                    }
                }
            },
            confirmButton = {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    TextButton(
                        onClick = {
                            val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                            clipboard.setPrimaryClip(ClipData.newPlainText("AcademiaRAG_Progreso", jsonPayload))
                            copiedFeedback = true
                        },
                        modifier = Modifier.testTag("copy_json_button"),
                    ) {
                        Icon(Icons.Rounded.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Copiar")
                    }
                    Button(
                        onClick = {
                            val sendIntent = Intent(Intent.ACTION_SEND).apply {
                                type = "application/json"
                                putExtra(Intent.EXTRA_SUBJECT, "Progreso Academia RAG 2.0 Pro")
                                putExtra(Intent.EXTRA_TEXT, jsonPayload)
                            }
                            context.startActivity(Intent.createChooser(sendIntent, "Compartir progreso JSON"))
                        },
                        modifier = Modifier.testTag("share_json_button"),
                    ) {
                        Icon(Icons.Rounded.Share, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Compartir")
                    }
                }
            },
            dismissButton = {
                TextButton(onClick = { exportedJson = null }) {
                    Text("Cerrar")
                }
            },
        )
    }

    if (showResetConfirm) {
        AlertDialog(
            onDismissRequest = { showResetConfirm = false },
            containerColor = ext.cardSurface,
            title = {
                Text(
                    text = stringResource(R.string.reset_confirm_title),
                    style = MaterialTheme.typography.titleLarge,
                    color = ext.textPrimary,
                )
            },
            text = {
                Text(
                    text = stringResource(R.string.reset_confirm_body),
                    style = MaterialTheme.typography.bodyMedium,
                    color = ext.textSecondary,
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showResetConfirm = false
                        onResetAllProgress()
                        onDismiss()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = ext.roseAccent),
                    modifier = Modifier.testTag("confirm_reset_all_button"),
                ) {
                    Text("Sí, reiniciar")
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetConfirm = false }) {
                    Text("Cancelar")
                }
            },
        )
    }
}

@Composable
private fun SettingsSectionHeader(
    icon: ImageVector,
    title: String,
) {
    val ext = RagAcademyTheme.colors
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = ext.cyanAccent,
            modifier = Modifier.size(18.dp),
        )
        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall,
            color = ext.textPrimary,
        )
    }
}

@Composable
private fun SelectableSettingChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    testTag: String,
    modifier: Modifier = Modifier,
) {
    val ext = RagAcademyTheme.colors
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(if (selected) ext.primaryAccent else ext.cardSubtleSurface)
            .border(
                1.dp,
                if (selected) ext.primaryAccent else ext.cardBorder,
                RoundedCornerShape(10.dp),
            )
            .clickable(onClick = onClick)
            .minimumInteractiveComponentSize()
            .padding(horizontal = 12.dp, vertical = 10.dp)
            .testTag(testTag),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
            color = if (selected) {
                if (ext.isHighContrast) Color.Black else Color.White
            } else {
                ext.textPrimary
            },
        )
    }
}

@Composable
private fun SettingsToggleRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    testTag: String,
) {
    val ext = RagAcademyTheme.colors
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(ext.cardSubtleSurface)
            .border(1.dp, ext.cardBorder, RoundedCornerShape(14.dp))
            .clickable { onCheckedChange(!checked) }
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = ext.primaryAccent,
            modifier = Modifier.size(20.dp),
        )
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = ext.textPrimary,
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = ext.textMuted,
            )
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            modifier = Modifier.testTag(testTag),
        )
    }
}
