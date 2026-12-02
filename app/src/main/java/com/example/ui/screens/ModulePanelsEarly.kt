package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoFixHigh
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Balance
import androidx.compose.material.icons.rounded.ContentCut
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.ForkRight
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.RocketLaunch
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Subtitles
import androidx.compose.material.icons.rounded.TravelExplore
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.BadgeTone
import com.example.model.ChunkDemoMode
import com.example.model.QueryDemoMode
import com.example.model.RagDemoMode
import com.example.model.SearchDemoMode
import com.example.ui.components.AnalogyCalloutCard
import com.example.ui.components.ConceptInfoCard
import com.example.ui.components.DarkLabSandbox
import com.example.ui.components.LabResultCard
import com.example.ui.components.LabTone
import com.example.ui.components.ModuleBadgeChip
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.RagAcademyTheme

@Composable
fun Module1IntroPanel(
    demoMode: RagDemoMode,
    onSelectDemoMode: (RagDemoMode) -> Unit,
    isWide: Boolean,
) {
    val ext = RagAcademyTheme.colors

    Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
        // Editorial hero artwork banner
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(18.dp))
                .border(1.dp, ext.cardBorder, RoundedCornerShape(18.dp)),
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_rag_hero_1796190027543),
                contentDescription = stringResource(R.string.cd_hero_banner),
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 7.5f),
            )
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                ext.headerBg.copy(alpha = 0.78f),
                            )
                        )
                    ),
            )
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                ModuleBadgeChip(
                    text = "Módulo 1 • Fundamentos",
                    tone = BadgeTone.PRIMARY,
                )
                Text(
                    text = "¿Qué es RAG y por qué lo necesitas?",
                    style = MaterialTheme.typography.headlineSmall,
                    color = Color.White,
                )
            }
        }

        Text(
            text = buildAnnotatedString {
                withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.textPrimary)) {
                    append("RAG")
                }
                append(" significa ")
                withStyle(SpanStyle(fontStyle = FontStyle.Italic)) {
                    append("Retrieval-Augmented Generation")
                }
                append(" (Generación Aumentada por Recuperación). Es la técnica estándar para conectar un modelo de IA (como Gemini, GPT o Claude) con ")
                withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.textPrimary)) {
                    append("tus propios documentos privados y actualizados")
                }
                append(" sin tener que reentrenar el modelo.")
            },
            style = MaterialTheme.typography.bodyLarge,
            color = ext.textSecondary,
        )

        AnalogyCalloutCard(
            title = "La analogía del examen a libro abierto",
            icon = Icons.Rounded.Lightbulb,
            body = buildAnnotatedString {
                append("Usar un LLM normal es como hacer un examen ")
                withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.textPrimary)) {
                    append("de memoria")
                }
                append(": si le preguntas por un documento interno de tu empresa o por una noticia de ayer, se inventará la respuesta (")
                withStyle(SpanStyle(fontStyle = FontStyle.Italic)) {
                    append("alucinación")
                }
                append(").\n\n")
                withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.textPrimary)) {
                    append("RAG es darle acceso al libro abierto: ")
                }
                append("primero un buscador encuentra las 3 páginas exactas que necesita, se las entrega al LLM y le dice: ")
                withStyle(SpanStyle(fontStyle = FontStyle.Italic)) {
                    append("\"Responde SOLO usando estas páginas\"")
                }
                append(".")
            },
        )

        AdaptiveCardGroup(isWide = isWide, columns = 3) { mod ->
            ConceptInfoCard(
                title = "1. R — Retrieval",
                description = "Un buscador inteligente localiza los fragmentos más relevantes dentro de tus PDFs, bases de datos o wikis.",
                icon = Icons.Rounded.Search,
                accentColor = ext.primaryAccent,
                modifier = mod,
            )
            ConceptInfoCard(
                title = "2. A — Augmented",
                description = "Esos fragmentos recuperados se inyectan dentro del prompt junto con la pregunta del usuario como contexto.",
                icon = Icons.Rounded.Subtitles,
                accentColor = ext.cyanAccent,
                modifier = mod,
            )
            ConceptInfoCard(
                title = "3. G — Generation",
                description = "El LLM lee el contexto entregado y redacta una respuesta clara, veraz y citando las fuentes.",
                icon = Icons.Rounded.AutoStories,
                accentColor = ext.emeraldAccent,
                modifier = mod,
            )
        }

        DarkLabSandbox(
            title = "Mini-Simulador: LLM normal vs. LLM con RAG",
            options = listOf(
                RagDemoMode.NO_RAG to "Sin RAG",
                RagDemoMode.WITH_RAG to "Con RAG",
            ),
            selectedOption = demoMode,
            onSelectOption = onSelectDemoMode,
            queryText = "Pregunta del empleado: \"¿Cuántos días de teletrabajo tenemos en nuestra empresa este año?\"",
            testTagPrefix = "rag_demo",
        ) { mode ->
            when (mode) {
                RagDemoMode.NO_RAG -> {
                    LabResultCard(
                        tag = "Alucinación / Respuesta Genérica",
                        tone = LabTone.BAD,
                        body = AnnotatedString("\"Normalmente las empresas ofrecen entre 2 y 3 días de teletrabajo a la semana. Te recomiendo consultar con Recursos Humanos.\""),
                        footnote = buildAnnotatedString {
                            withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.labTextPrimary)) {
                                append("¿Qué pasó? ")
                            }
                            append("El LLM no tiene acceso a tu intranet privada, así que da una respuesta vaga o inventada.")
                        },
                    )
                }

                RagDemoMode.WITH_RAG -> {
                    LabResultCard(
                        tag = "Fragmento recuperado (Manual_RRHH_2026.pdf, pág. 14)",
                        tone = LabTone.INFO,
                        body = AnnotatedString("\"A partir de enero de 2026, todo el personal con más de 3 meses de antigüedad dispone de 3 días de teletrabajo semanal y 15 días extra al año desde cualquier ubicación de la UE.\""),
                    )
                    LabResultCard(
                        tag = "Respuesta Generada con RAG",
                        tone = LabTone.GOOD,
                        body = buildAnnotatedString {
                            append("\"Según el ")
                            withStyle(SpanStyle(fontWeight = FontWeight.Bold)) {
                                append("Manual de RRHH 2026 (pág. 14)")
                            }
                            append(", si llevas más de 3 meses en la empresa tienes derecho a ")
                            withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.labEmeraldSoft)) {
                                append("3 días de teletrabajo a la semana")
                            }
                            append(" más ")
                            withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.labEmeraldSoft)) {
                                append("15 días adicionales al año")
                            }
                            append(" desde cualquier país de la UE.\"")
                        },
                    )
                }
            }
        }
    }
}

@Composable
fun Module2ChunkingPanel(
    chunkMode: ChunkDemoMode,
    onSelectChunkMode: (ChunkDemoMode) -> Unit,
    isWide: Boolean,
) {
    val ext = RagAcademyTheme.colors

    Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
        ModuleBadgeChip(text = "Módulo 2 • Indexación (Los Cimientos)")

        Text(
            text = "Chunking y Embeddings: Cómo \"lee\" tus archivos un RAG",
            style = MaterialTheme.typography.headlineMedium,
            color = ext.textPrimary,
        )

        Text(
            text = buildAnnotatedString {
                append("Un LLM no puede leer 10.000 PDFs de golpe en cada pregunta. Antes de que el usuario pregunte nada, debemos trocear los documentos (")
                withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.textPrimary)) {
                    append("Chunking")
                }
                append(") y traducir su significado a números (")
                withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.textPrimary)) {
                    append("Embeddings")
                }
                append(").")
            },
            style = MaterialTheme.typography.bodyLarge,
            color = ext.textSecondary,
        )

        AdaptiveCardGroup(isWide = isWide, columns = 2) { mod ->
            ConceptInfoCard(
                title = "¿Qué es el Chunking?",
                description = buildAnnotatedString {
                    append("Dividir documentos largos en bloques pequeños (por ejemplo, de 300 a 500 palabras). Si los trozos son ")
                    withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.textPrimary)) {
                        append("muy grandes")
                    }
                    append(", meten ruido; si son ")
                    withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.textPrimary)) {
                        append("muy pequeños")
                    }
                    append(", pierden el contexto.")
                },
                icon = Icons.Rounded.ContentCut,
                accentColor = ext.primaryAccent,
                modifier = mod,
            )
            ConceptInfoCard(
                title = "¿Qué son los Embeddings?",
                description = buildAnnotatedString {
                    append("Son listas de números (vectores) que representan el ")
                    withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.textPrimary)) {
                        append("significado")
                    }
                    append(" de un texto. En este mapa matemático, ")
                    withStyle(SpanStyle(fontStyle = FontStyle.Italic)) {
                        append("\"perro\"")
                    }
                    append(" y ")
                    withStyle(SpanStyle(fontStyle = FontStyle.Italic)) {
                        append("\"cachorro\"")
                    }
                    append(" viven muy cerca, aunque no compartan letras.")
                },
                icon = Icons.Rounded.Explore,
                accentColor = ext.cyanAccent,
                modifier = mod,
            )
        }

        AnalogyCalloutCard(
            title = "Técnicas de Optimización para principiantes en esta fase",
            icon = Icons.Rounded.RocketLaunch,
            body = buildAnnotatedString {
                withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.textPrimary)) {
                    append("1. Parent-Child Chunking (Pequeño a Grande): ")
                }
                append("Buscas sobre frases cortas (máxima precisión), pero cuando encuentras una, le entregas al LLM el párrafo entero padre.\n\n")
                withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.textPrimary)) {
                    append("2. Contextual Retrieval: ")
                }
                append("Antes de guardar cada trozo, añades un encabezado automático indicando de qué archivo y capítulo viene, para que ningún chunk quede \"huérfano\".")
            },
        )

        DarkLabSandbox(
            title = "Laboratorio de Chunking: Básico vs. Optimizado",
            options = listOf(
                ChunkDemoMode.NAIVE to "Chunking Fijo (Novato)",
                ChunkDemoMode.SMART to "Contextual + Parent-Child",
            ),
            selectedOption = chunkMode,
            onSelectOption = onSelectChunkMode,
            testTagPrefix = "chunk_demo",
        ) { mode ->
            when (mode) {
                ChunkDemoMode.NAIVE -> {
                    LabResultCard(
                        tag = "Chunk #1 (Cortado a los 100 caracteres)",
                        tone = LabTone.BAD,
                        body = AnnotatedString("\"...El límite de reembolso para hoteles en viajes internacionales será de 180€ por noche, salvo en...\""),
                    )
                    LabResultCard(
                        tag = "Chunk #2 (Huérfano y sin contexto)",
                        tone = LabTone.BAD,
                        body = AnnotatedString("\"...Londres y Nueva York donde sube a 260€. No aplica a directivos de nivel C.\""),
                    )
                    Text(
                        text = buildAnnotatedString {
                            withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.labRoseSoft)) {
                                append("Problema: ")
                            }
                            append("Si el buscador recupera el Chunk #2, el LLM ni siquiera sabe que esos \"260€\" se refieren a hoteles internacionales.")
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = ext.labRoseSoft,
                    )
                }

                ChunkDemoMode.SMART -> {
                    LabResultCard(
                        tag = "Chunk Enriquecido (Contextual Retrieval + Bloque Completo)",
                        tone = LabTone.GOOD,
                        contextHeader = "[Contexto añadido: Política de Viajes Corporativos 2026 > Sección 4: Alojamiento y Hoteles]",
                        body = AnnotatedString("\"El límite de reembolso para hoteles en viajes internacionales será de 180€ por noche, salvo en Londres y Nueva York donde sube a 260€. Esta restricción no aplica a directivos de nivel C.\""),
                    )
                    Text(
                        text = buildAnnotatedString {
                            withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.labEmeraldSoft)) {
                                append("Resultado: ")
                            }
                            append("La frase nunca se parte y el encabezado contextual dispara la precisión de la búsqueda.")
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = ext.labEmeraldSoft,
                    )
                }
            }
        }
    }
}

@Composable
fun Module3HybridSearchPanel(
    searchMode: SearchDemoMode,
    onSelectSearchMode: (SearchDemoMode) -> Unit,
    isWide: Boolean,
) {
    val ext = RagAcademyTheme.colors

    Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
        ModuleBadgeChip(text = "Módulo 3 • Motor de Búsqueda")

        Text(
            text = "Búsqueda Híbrida: Por qué los vectores solos NO bastan",
            style = MaterialTheme.typography.headlineMedium,
            color = ext.textPrimary,
        )

        Text(
            text = buildAnnotatedString {
                append("El error número 1 de los principiantes es usar ")
                withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.textPrimary)) {
                    append("solo búsqueda vectorial")
                }
                append(". Los vectores son geniales entendiendo sinónimos, pero son terribles buscando códigos exactos, siglas, DNI o referencias de producto.")
            },
            style = MaterialTheme.typography.bodyLarge,
            color = ext.textSecondary,
        )

        AdaptiveCardGroup(isWide = isWide, columns = 3) { mod ->
            ConceptInfoCard(
                title = "Búsqueda Vectorial (Densa)",
                description = buildAnnotatedString {
                    append("Entiende la intención y el significado. Si buscas ")
                    withStyle(SpanStyle(fontStyle = FontStyle.Italic)) { append("\"avería en motor\"") }
                    append(", encuentra ")
                    withStyle(SpanStyle(fontStyle = FontStyle.Italic)) { append("\"fallo mecánico\"") }
                    append(".")
                },
                icon = Icons.Rounded.Psychology,
                accentColor = ext.primaryAccent,
                modifier = mod,
            )
            ConceptInfoCard(
                title = "Búsqueda BM25 (Léxica)",
                description = buildAnnotatedString {
                    append("Busca coincidencias exactas de palabras como Google clásico. Imbatible para códigos como ")
                    withStyle(SpanStyle(fontFamily = JetBrainsMonoFontFamily, fontWeight = FontWeight.Bold, color = ext.primaryAccent)) {
                        append("ERR-409B")
                    }
                    append(" o nombres propios.")
                },
                icon = Icons.Rounded.TravelExplore,
                accentColor = ext.amberAccent,
                modifier = mod,
            )
            ConceptInfoCard(
                title = "Fusión RRF (Híbrida)",
                description = buildAnnotatedString {
                    append("Ejecuta ")
                    withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.textPrimary)) {
                        append("ambas búsquedas a la vez")
                    }
                    append(" y usa el algoritmo ")
                    withStyle(SpanStyle(fontStyle = FontStyle.Italic)) {
                        append("Reciprocal Rank Fusion (RRF)")
                    }
                    append(" para combinar sus resultados en un ranking ganador.")
                },
                icon = Icons.Rounded.Balance,
                accentColor = ext.emeraldAccent,
                modifier = mod,
            )
        }

        DarkLabSandbox(
            title = "Simulador de Recuperación: Compara los 3 motores",
            options = listOf(
                SearchDemoMode.VECTOR to "Solo Vectores",
                SearchDemoMode.BM25 to "Solo BM25",
                SearchDemoMode.HYBRID to "Híbrida (RRF)",
            ),
            selectedOption = searchMode,
            onSelectOption = onSelectSearchMode,
            queryText = "Consulta: \"Procedimiento para resetear la válvula modelo KX-900 por sobrepresión\"",
            testTagPrefix = "search_demo",
        ) { mode ->
            when (mode) {
                SearchDemoMode.VECTOR -> {
                    LabResultCard(
                        tag = "#1 Recuperado — Modelo equivocado",
                        tone = LabTone.WARN,
                        body = buildAnnotatedString {
                            append("\"Guía general de reinicio para válvulas de presión ")
                            withStyle(SpanStyle(fontWeight = FontWeight.Bold, fontFamily = JetBrainsMonoFontFamily, color = ext.labAmberSoft)) {
                                append("serie KX-400")
                            }
                            append(" tras alertas térmicas.\"")
                        },
                        footnote = buildAnnotatedString {
                            withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.labTextPrimary)) {
                                append("Por qué falló: ")
                            }
                            append("Los vectores entendieron \"válvula\" y \"presión\", pero ignoraron la diferencia exacta entre KX-400 y KX-900.")
                        },
                    )
                }

                SearchDemoMode.BM25 -> {
                    LabResultCard(
                        tag = "#1 Recuperado — Solo coincide el código",
                        tone = LabTone.WARN,
                        body = buildAnnotatedString {
                            append("\"Lista de precios y recambios del catálogo 2026: Válvula ")
                            withStyle(SpanStyle(fontWeight = FontWeight.Bold, fontFamily = JetBrainsMonoFontFamily, color = ext.labAmberSoft)) {
                                append("KX-900")
                            }
                            append(" — 450€ (Stock disponible).\"")
                        },
                        footnote = buildAnnotatedString {
                            withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.labTextPrimary)) {
                                append("Por qué falló: ")
                            }
                            append("Encontró el texto exacto KX-900, pero no entendió que buscábamos un procedimiento técnico de reinicio (que en el manual usa la palabra \"purgado\").")
                        },
                    )
                }

                SearchDemoMode.HYBRID -> {
                    LabResultCard(
                        tag = "#1 Ganador por Fusión RRF (Vector + BM25)",
                        tone = LabTone.GOOD,
                        body = buildAnnotatedString {
                            append("\"Manual Técnico ")
                            withStyle(SpanStyle(fontWeight = FontWeight.Bold, fontFamily = JetBrainsMonoFontFamily, color = ext.labEmeraldSoft)) {
                                append("KX-900")
                            }
                            append(" (Sec. 8): En caso de exceso de presión, cierre la llave auxiliar y pulse el botón rojo 5 segundos para purgar y restaurar el sistema.\"")
                        },
                        footnote = buildAnnotatedString {
                            withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.labEmeraldSoft)) {
                                append("Lo mejor de dos mundos: ")
                            }
                            append("BM25 aseguró el código exacto KX-900 y los Vectores entendieron que \"resetear por sobrepresión\" equivale a \"purgar y restaurar por exceso de presión\".")
                        },
                    )
                }
            }
        }
    }
}

@Composable
fun Module4PreRetrievalPanel(
    queryMode: QueryDemoMode,
    onSelectQueryMode: (QueryDemoMode) -> Unit,
    isWide: Boolean,
) {
    val ext = RagAcademyTheme.colors

    Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
        ModuleBadgeChip(text = "Módulo 4 • Pre-Retrieval")

        Text(
            text = "Mejorando la pregunta ANTES de buscar",
            style = MaterialTheme.typography.headlineMedium,
            color = ext.textPrimary,
        )

        Text(
            text = buildAnnotatedString {
                append("Los usuarios reales escriben preguntas cortas, vagas o con faltas de ortografía. Las técnicas de ")
                withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.textPrimary)) {
                    append("Pre-Retrieval")
                }
                append(" usan un LLM rápido para transformar la pregunta antes de lanzarla contra tu base de datos.")
            },
            style = MaterialTheme.typography.bodyLarge,
            color = ext.textSecondary,
        )

        AdaptiveCardGroup(isWide = isWide, columns = 3) { mod ->
            ConceptInfoCard(
                title = "Query Rewriting",
                description = "Limpia el ruido de la conversación y reescribe la pregunta para que sea autocontenida y clara.",
                icon = Icons.Rounded.EditNote,
                accentColor = ext.primaryAccent,
                modifier = mod,
            )
            ConceptInfoCard(
                title = "Multi-Query",
                description = "Genera 3 variaciones distintas de la misma pregunta con sinónimos para lanzar 3 búsquedas en paralelo y no perder ningún dato.",
                icon = Icons.Rounded.ForkRight,
                accentColor = ext.cyanAccent,
                modifier = mod,
            )
            ConceptInfoCard(
                title = "HyDE",
                description = buildAnnotatedString {
                    withStyle(SpanStyle(fontStyle = FontStyle.Italic)) {
                        append("Hypothetical Document Embeddings: ")
                    }
                    append("El LLM inventa una respuesta de borrador y buscas documentos que se parezcan a esa respuesta (respuesta vs. respuesta funciona mejor).")
                },
                icon = Icons.Rounded.AutoFixHigh,
                accentColor = ext.violetAccent,
                modifier = mod,
            )
        }

        DarkLabSandbox(
            title = "Transformador de Consultas en Vivo",
            options = listOf(
                QueryDemoMode.REWRITE to "Rewriting",
                QueryDemoMode.MULTI to "Multi-Query",
                QueryDemoMode.HYDE to "HyDE",
            ),
            selectedOption = queryMode,
            onSelectOption = onSelectQueryMode,
            queryText = "Pregunta vaga del usuario: \"oye no me deja meter el ticket del taxi del martes\"",
            testTagPrefix = "query_demo",
        ) { mode ->
            when (mode) {
                QueryDemoMode.REWRITE -> {
                    LabResultCard(
                        tag = "Consulta limpia generada",
                        tone = LabTone.GOOD,
                        body = buildAnnotatedString {
                            withStyle(SpanStyle(fontWeight = FontWeight.Bold)) {
                                append("\"Error al registrar factura o recibo de transporte (taxi) en la plataforma de notas de gastos.\"")
                            }
                        },
                    )
                }

                QueryDemoMode.MULTI -> {
                    LabResultCard(
                        tag = "Variación 1",
                        tone = LabTone.INFO,
                        body = AnnotatedString("\"Cómo subir justificantes de taxi en la app de gastos\""),
                    )
                    LabResultCard(
                        tag = "Variación 2",
                        tone = LabTone.INFO,
                        body = AnnotatedString("\"Plazo límite para reportar recibos de transporte y dietas\""),
                    )
                    LabResultCard(
                        tag = "Variación 3",
                        tone = LabTone.INFO,
                        body = AnnotatedString("\"Solución de errores al adjuntar tickets de movilidad\""),
                    )
                }

                QueryDemoMode.HYDE -> {
                    LabResultCard(
                        tag = "Documento Hipotético generado por HyDE (se vectoriza esto para buscar)",
                        tone = LabTone.PURPLE,
                        body = buildAnnotatedString {
                            withStyle(SpanStyle(fontStyle = FontStyle.Italic)) {
                                append("\"Para registrar un gasto de taxi en el portal de empleados, el ticket debe incluir el NIF del conductor, fecha y trayecto, y debe subirse en formato PDF o JPG antes de que pasen 30 días desde el viaje...\"")
                            }
                        },
                        footnote = AnnotatedString("Este borrador usa exactamente el mismo vocabulario técnico que el manual real de la empresa, logrando una coincidencia vectorial altísima."),
                    )
                }
            }
        }
    }
}

@Composable
fun AdaptiveCardGroup(
    isWide: Boolean,
    columns: Int,
    content: @Composable (Modifier) -> Unit,
) {
    if (isWide && columns > 1) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            content(Modifier.weight(1f))
        }
    } else {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            content(Modifier.fillMaxWidth())
        }
    }
}
