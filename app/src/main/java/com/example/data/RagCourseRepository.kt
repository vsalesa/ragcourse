package com.example.data

import com.example.model.BadgeTone
import com.example.model.BusinessCaseScenario
import com.example.model.ExamDifficulty
import com.example.model.ExamQuestion
import com.example.model.GraphHopStep
import com.example.model.RadarChunkNode
import com.example.model.RadarQueryPreset
import com.example.model.RagModuleMeta
import com.example.model.RerankDocument
import com.example.model.RrfCandidateDoc

object RagCourseRepository {

    val modules: List<RagModuleMeta> = listOf(
        RagModuleMeta(
            index = 0,
            shortTitle = "Pipeline End-to-End",
            subtitle = "Cuasi-video 60 FPS interactivo",
            badgeText = "Módulo 1 • Pipeline End-to-End",
            badgeTone = BadgeTone.CYAN,
        ),
        RagModuleMeta(
            index = 1,
            shortTitle = "Embeddings 2D y Chunking",
            subtitle = "Radar vectorial + 3 estrategias",
            badgeText = "Módulo 2 • Indexación Avanzada",
            badgeTone = BadgeTone.PRIMARY,
        ),
        RagModuleMeta(
            index = 2,
            shortTitle = "Híbrida y Lab RRF",
            subtitle = "Fórmula en vivo + sliders k y peso",
            badgeText = "Módulo 3 • Fusión Matemática RRF",
            badgeTone = BadgeTone.AMBER,
        ),
        RagModuleMeta(
            index = 3,
            shortTitle = "Pre-Retrieval Pro",
            subtitle = "3 casos reales x 4 técnicas",
            badgeText = "Módulo 4 • Ingeniería de Consultas",
            badgeTone = BadgeTone.PRIMARY,
        ),
        RagModuleMeta(
            index = 4,
            shortTitle = "Re-ranking y CRAG",
            subtitle = "Atención cruzada + cutoff seguro",
            badgeText = "Módulo 5 • Cross-Encoder Rerank",
            badgeTone = BadgeTone.EMERALD,
        ),
        RagModuleMeta(
            index = 5,
            shortTitle = "Lost in the Middle",
            subtitle = "Curva en U + Compresión",
            badgeText = "Módulo 6 • Post-Retrieval",
            badgeTone = BadgeTone.CYAN,
        ),
        RagModuleMeta(
            index = 6,
            shortTitle = "GraphRAG y Agentes",
            subtitle = "Multi-Hop 4 saltos + ColPali",
            badgeText = "Módulo 7 • Arquitecturas Pro",
            badgeTone = BadgeTone.VIOLET,
        ),
        RagModuleMeta(
            index = 7,
            shortTitle = "Examen Oficial (8)",
            subtitle = "Escenarios reales + contrarreloj",
            badgeText = "Módulo 8 • Examen Oficial Pro",
            badgeTone = BadgeTone.AMBER,
        ),
    )

    // Module 2: 2D Vector Space Chunks (3 clusters)
    val radarChunks: List<RadarChunkNode> = listOf(
        // Cluster 0: RRHH / Vacaciones (top-left)
        RadarChunkNode("C1", "Vacaciones 23d", 0, 0.21f, 0.24f, "Política RRHH: 23 días laborables de vacaciones + 2 asuntos propios."),
        RadarChunkNode("C2", "Permisos UE", 0, 0.34f, 0.19f, "Teletrabajo desde cualquier país de la UE hasta 15 días al año."),
        RadarChunkNode("C3", "Festivos Locales", 0, 0.16f, 0.39f, "Calendario laboral 2026: compensación automática de festivos en sábado."),
        // Cluster 1: Infraestructura / SQL 503 (right)
        RadarChunkNode("C4", "Runbook SQL 503", 1, 0.78f, 0.26f, "HTTP 503 en clúster PostgreSQL: revisar pool PgBouncer y réplicas."),
        RadarChunkNode("C5", "Timeout DB", 1, 0.85f, 0.42f, "Latencia > 5s en queries sin índice dispara circuit-breaker 503."),
        RadarChunkNode("C6", "Failover Nodo", 1, 0.69f, 0.40f, "Procedimiento de promoción de réplica secundaria ante caída primaria."),
        // Cluster 2: Facturación / Reembolso (bottom-center)
        RadarChunkNode("C7", "Reembolso 14d", 2, 0.46f, 0.80f, "Suscripciones anuales: devolución completa dentro de los primeros 14 días."),
        RadarChunkNode("C8", "Factura Anual", 2, 0.60f, 0.75f, "Descarga de facturas anuales con IVA desglosado en Portal de Pagos."),
        RadarChunkNode("C9", "Cancelación Pro", 2, 0.34f, 0.74f, "Baja de renovación automática y política de reembolso prorrateado."),
    )

    val radarQueries: List<RadarQueryPreset> = listOf(
        RadarQueryPreset(
            index = 0,
            title = "Vacaciones y días libres",
            x = 0.24f,
            y = 0.28f,
            topMatches = listOf("C1" to 0.95f, "C2" to 0.88f, "C3" to 0.84f),
        ),
        RadarQueryPreset(
            index = 1,
            title = "Error servidor SQL 503",
            x = 0.77f,
            y = 0.35f,
            topMatches = listOf("C4" to 0.96f, "C5" to 0.91f, "C6" to 0.83f),
        ),
        RadarQueryPreset(
            index = 2,
            title = "Reembolso factura anual",
            x = 0.48f,
            y = 0.76f,
            topMatches = listOf("C7" to 0.94f, "C8" to 0.89f, "C9" to 0.85f),
        ),
    )

    // Module 3: 4 Documents engineered so k=60 rewards Consensus (#2 & #2) while k=1 rewards Outlier (#1 & #15)
    val rrfCandidateDocs: List<RrfCandidateDoc> = listOf(
        RrfCandidateDoc(
            id = "D1",
            title = "Manual Técnico Válvula KX-900 (Purgado y Seguridad)",
            tag = "Consenso (#2 Vec, #2 BM25)",
            rankVec = 2,
            rankBm25 = 2,
            rawVecScore = 0.83f,
            rawBm25Score = 14.2f,
        ),
        RrfCandidateDoc(
            id = "D2",
            title = "Guía General de Sobrepresión (Serie KX-400)",
            tag = "Outlier Vectorial (#1 Vec, #14 BM25)",
            rankVec = 1,
            rankBm25 = 14,
            rawVecScore = 0.87f,
            rawBm25Score = 3.1f,
        ),
        RrfCandidateDoc(
            id = "D3",
            title = "Catálogo Precios 2026: Repuesto KX-900 — 450€",
            tag = "Outlier Léxico (#12 Vec, #1 BM25)",
            rankVec = 12,
            rankBm25 = 1,
            rawVecScore = 0.54f,
            rawBm25Score = 22.8f,
        ),
        RrfCandidateDoc(
            id = "D4",
            title = "Checklist Mantenimiento Preventivo Válvulas",
            tag = "Equilibrado (#3 Vec, #4 BM25)",
            rankVec = 3,
            rankBm25 = 4,
            rawVecScore = 0.78f,
            rawBm25Score = 11.4f,
        ),
    )

    // Module 4: 3 Real Business Cases x 4 Pre-Retrieval Techniques
    val businessCases: List<BusinessCaseScenario> = listOf(
        BusinessCaseScenario(
            id = 0,
            shortTitle = "Gastos / Taxi",
            userQuery = "\"oye no me deja meter el ticket del taxi del martes en la app\"",
            rewriteOutput = "\"Error al adjuntar comprobante de gasto de transporte (taxi) en la plataforma corporativa de notas de gastos.\"",
            rewriteNote = "Elimina el tono coloquial y explicita entidad (app de notas de gastos) y acción (adjuntar comprobante).",
            multiQueries = listOf(
                "Cómo subir recibos o facturas de taxi en el portal de gastos",
                "Requisitos de formato PDF/JPG y límite de plazo para tickets de movilidad",
                "Solución de errores técnicos al registrar dietas y transporte urbano",
            ),
            subQuestions = listOf(
                "1) ¿Qué datos obligatorios exige el ticket de taxi (NIF, fecha, origen/destino)?",
                "2) ¿Cuál es el plazo máximo en días para reportar gastos desde la fecha del viaje?",
                "3) ¿Qué restricciones de tamaño o formato tiene la app corporativa al subir archivos?",
            ),
            hydeDraft = "\"Para registrar un ticket de taxi en el portal de gastos corporativos, la factura simplificada debe incluir el NIF del conductor, fecha e importe legible en formato PDF o JPG inferior a 5 MB, y presentarse antes de 30 días naturales.\"",
            hydeWarning = "NO uses HyDE si el empleado pregunta por un código de error específico de tu app (ej. ERR-EXP-409) o un límite numérico recién cambiado ayer: el borrador hipotético inventaría cifras falsas que distorsionan el vector.",
        ),
        BusinessCaseScenario(
            id = 1,
            shortTitle = "Contrato CloudX",
            userQuery = "\"si nos vamos de CloudX antes de diciembre nos cobran multa o qué pasa con nuestros datos?\"",
            rewriteOutput = "\"Cláusulas de rescisión anticipada, penalización económica y política de portabilidad/eliminación de datos en el contrato con CloudX.\"",
            rewriteNote = "Traduce la pregunta informal a terminología contractual exacta usada en documentos legales.",
            multiQueries = listOf(
                "Penalización por cancelación anticipada del acuerdo SaaS CloudX",
                "Cláusula de devolución, exportación y borrado de datos tras terminación CloudX",
                "Plazo de preaviso obligatorio para no renovación de contrato CloudX",
            ),
            subQuestions = listOf(
                "1) ¿Existe penalización económica por cancelar el contrato de CloudX antes de su vencimiento?",
                "2) ¿Qué plazo de preaviso requiere la cláusula de terminación?",
                "3) ¿Durante cuántos días conserva CloudX nuestros datos y cómo se solicita la exportación/borrado?",
            ),
            hydeDraft = "\"En caso de resolución anticipada del contrato de servicios con CloudX antes de la fecha de vencimiento anual, el Cliente abonará el 25% de las cuotas pendientes y dispondrá de 30 días para exportar sus datos antes del borrado certificado.\"",
            hydeWarning = "PELIGRO CON HyDE EN LEGAL: Si buscas una cláusula específica numerada (ej. Anexo IV-B) o una cifra exacta de penalización privada, un borrador hipotético puede arrastrar el embedding hacia plantillas genéricas en lugar de tu contrato real.",
        ),
        BusinessCaseScenario(
            id = 2,
            shortTitle = "Finanzas ES vs FR",
            userQuery = "\"cómo fue el margen operativo en España comparado con Francia el último trimestre?\"",
            rewriteOutput = "\"Comparativa del margen operativo (EBITDA / ingresos) entre la filial de España y la filial de Francia en el Q4 2025.\"",
            rewriteNote = "Resuelve la ambigüedad temporal ('último trimestre' -> Q4 2025) y define la métrica financiera.",
            multiQueries = listOf(
                "Resultados financieros y margen operativo Q4 2025 filial España",
                "Resultados financieros y margen operativo Q4 2025 filial Francia",
                "Informe consolidado Europa Occidental comparativa rentabilidad países",
            ),
            subQuestions = listOf(
                "1) ¿Cuál fue el margen operativo de la filial de España en el último trimestre?",
                "2) ¿Cuál fue el margen operativo de la filial de Francia en el último trimestre?",
                "3) ¿Qué factores de costes o ingresos explican la diferencia entre ambos mercados?",
            ),
            hydeDraft = "\"Durante el último trimestre fiscal, la filial de España registró un margen operativo sólido impulsado por servicios recurrentes, mientras que Francia experimentó una compresión temporal por inversión en expansión logística.\"",
            hydeWarning = "NO uses HyDE para consultas comparativas multi-entidad con cifras financieras reales: HyDE suele mezclar ambas regiones en un solo vector borroso. Aquí Sub-Question Decomposition es infinitamente superior.",
        ),
    )

    // Module 5: 6 Candidate Documents for Cross-Encoder + CRAG Cutoff Simulator
    val rerankDocuments: List<RerankDocument> = listOf(
        RerankDocument(
            id = "D1",
            source = "Promo_Planes_2026.pdf",
            text = "\"Nuestra suscripción anual ofrece un 20% de descuento frente al plan mensual. Puedes mejorar tu plan en cualquier momento.\"",
            vecScore = 0.86f,
            rerankScore = 0.14f,
            vecReason = "Falso positivo #1: repite literalmente \"suscripción anual\" y el número \"20\".",
            rerankReason = "Descartado por Cross-Encoder: habla de descuentos (20%), NO de reembolsos ni cancelación.",
            isRelevant = false,
        ),
        RerankDocument(
            id = "D2",
            source = "Prensa_Hito_Europa.pdf",
            text = "\"Nota de prensa: en los últimos 20 días hemos superado los 50.000 suscriptores anuales activos en Europa.\"",
            vecScore = 0.82f,
            rerankScore = 0.05f,
            vecReason = "Falso positivo #2: coincide en \"20 días\" y \"suscriptores anuales\".",
            rerankReason = "Ruido puro eliminado: es una noticia corporativa irrelevante para reembolsos.",
            isRelevant = false,
        ),
        RerankDocument(
            id = "D3",
            source = "Terminos_Facturacion.pdf",
            text = "\"Los reembolsos para suscripciones anuales solo se aprueban durante los primeros 14 días naturales tras el cobro. Pasado ese plazo no hay devolución.\"",
            vecScore = 0.78f,
            rerankScore = 0.97f,
            vecReason = "Quedó #3 en vectores porque usa \"devolución\" y \"14 días\" en vez de \"20 días\".",
            rerankReason = "Top #1 exacto: responde directamente que tras 20 días se superó el límite de 14 días.",
            isRelevant = true,
        ),
        RerankDocument(
            id = "D4",
            source = "Guia_Cuenta_Usuario.pdf",
            text = "\"Para cancelar tu suscripción ve a Ajustes > Facturación > Desactivar renovación automática. Mantendrás acceso hasta fin del ciclo anual.\"",
            vecScore = 0.74f,
            rerankScore = 0.89f,
            vecReason = "Quedó #4 en vectores y se habría perdido si usáramos Top-3 directo.",
            rerankReason = "Subido a Top #2: explica el procedimiento exacto de cancelación tras los 14 días.",
            isRelevant = true,
        ),
        RerankDocument(
            id = "D5",
            source = "Manual_Seguridad_Anual.pdf",
            text = "\"Auditoría anual de cumplimiento: todas las cuentas corporativas renuevan sus claves de acceso cada 20 días.\"",
            vecScore = 0.71f,
            rerankScore = 0.08f,
            vecReason = "Colado en #5 por contener \"anual\" y \"20 días\".",
            rerankReason = "Descartado: trata sobre rotación de contraseñas, sin relación con pagos.",
            isRelevant = false,
        ),
        RerankDocument(
            id = "D6",
            source = "SLA_Excepciones_Soporte.pdf",
            text = "\"Excepciones de reembolso fuera de plazo: si existió una caída técnica crítica documentada, soporte puede aprobar un reembolso prorrateado.\"",
            vecScore = 0.67f,
            rerankScore = 0.82f,
            vecReason = "Último (#6) en vectores porque no menciona la palabra \"anual\" ni \"20 días\".",
            rerankReason = "Rescatado al Top #3: aporta la única excepción válida fuera del plazo de 14 días.",
            isRelevant = true,
        ),
    )

    // Module 6: Lost in the Middle U-Curve Attention Data
    val attentionCurvePercents: List<Int> = listOf(96, 62, 41, 58, 91)

    val lostInMiddleDocs: List<Pair<Int, String>> = listOf(
        1 to "Doc #1 (98% relevancia — Clave principal)",
        2 to "Doc #2 (91% relevancia — Excepción crítica)",
        3 to "Doc #3 (74% relevancia — Procedimiento)",
        4 to "Doc #4 (60% relevancia — Contexto extra)",
        5 to "Doc #5 (48% relevancia — Nota menor)",
    )

    // Module 7: GraphRAG 4-Hop Chain
    val graphHops: List<GraphHopStep> = listOf(
        GraphHopStep(
            hopIndex = 0,
            nodeId = "BUSAN",
            nodeTitle = "Puerto Busan",
            nodeType = "Evento / Hub",
            edgeLabel = null,
            detail = "Salto 1: Se detecta alerta climática y huelga portuaria de 10 días en el Puerto de Busan.",
        ),
        GraphHopStep(
            hopIndex = 1,
            nodeId = "KLINE",
            nodeTitle = "Naviera K-Line",
            nodeType = "Proveedor Logístico",
            edgeLabel = "bloquea ruta",
            detail = "Salto 2: La relación [bloquea ruta] conecta el Puerto Busan con los buques de Naviera K-Line.",
        ),
        GraphHopStep(
            hopIndex = 2,
            nodeId = "SENSORX",
            nodeTitle = "Chip Sensor-X",
            nodeType = "Componente",
            edgeLabel = "transporta lote",
            detail = "Salto 3: El grafo identifica que K-Line [transporta lote] del crítico Chip Sensor-X.",
        ),
        GraphHopStep(
            hopIndex = 3,
            nodeId = "ZPRO",
            nodeTitle = "Producto Z-Pro",
            nodeType = "Producto Final",
            edgeLabel = "componente de",
            detail = "Salto 4: Sensor-X es [componente de] Producto Z-Pro. Conclusión: el lanzamiento de Z-Pro sufrirá retraso.",
        ),
    )

    // Module 8: Official Production Exam (8 Scenarios)
    val examQuestions: List<ExamQuestion> = listOf(
        ExamQuestion(
            id = 0,
            topic = "RRF y k=60",
            difficulty = ExamDifficulty.INTERMEDIATE,
            question = "1. En un buscador híbrido con RRF, el Documento A queda #2 en Vectores y #2 en BM25, mientras que el Documento B queda #1 en Vectores y #14 en BM25. ¿Qué ocurre al usar k = 60 frente a k = 1?",
            options = listOf(
                "Con k=60 gana el Documento A (premia el consenso en ambos motores); con k=1 domina el Documento B (un #1 solitario pesa demasiado)",
                "Con k=60 siempre gana el que tenga mayor puntuación coseno bruta",
                "La constante k no afecta al orden final, solo escala los números visualmente",
            ),
            correctIndex = 0,
            explanation = "Con k=60, 1/62 + 1/62 = 0.0323 supera a 1/61 + 1/74 = 0.0299, premiando el consenso. Con k=1, 1/2 = 0.50 domina frente a 1/3 + 1/3 = 0.66 solo si hay empate extremo o pesos asimétricos; en general k pequeño dispara el peso del #1 solitario.",
        ),
        ExamQuestion(
            id = 1,
            topic = "Bi-Encoder vs Cross-Encoder",
            difficulty = ExamDifficulty.BASIC,
            question = "2. ¿Cuál es la arquitectura estándar en producción para lograr velocidad en millones de chunks y precisión de atención palabra a palabra?",
            options = listOf(
                "Ejecutar un Cross-Encoder directamente sobre el millón de documentos en cada consulta",
                "Recuperar Top-50 rápido con Bi-Encoder + BM25 (RRF) y reordenar solo esos 50 candidatos con un Cross-Encoder para pasar el Top-3/Top-5 al LLM",
                "Usar únicamente embeddings de 128 dimensiones sin re-ranking",
            ),
            correctIndex = 1,
            explanation = "El Bi-Encoder precalcula vectores (milisegundos sobre millones de textos) y el Cross-Encoder aplica atención cruzada profunda únicamente sobre el pequeño conjunto candidato (Top-50), equilibrando latencia (<300 ms) y máxima precisión.",
        ),
        ExamQuestion(
            id = 2,
            topic = "Contextual Retrieval",
            difficulty = ExamDifficulty.BASIC,
            question = "3. Tus documentos financieros tienen tablas y párrafos que dicen \"creció un 18% respecto al periodo anterior\" sin nombrar la empresa ni el año en ese párrafo. ¿Qué técnica de indexación resuelve mejor estos chunks huérfanos?",
            options = listOf(
                "Contextual Retrieval (anteponer un resumen con documento, empresa y sección a cada chunk antes de vectorizar) + metadatos filtrables",
                "Dividir los textos en fragmentos fijos de 50 caracteres sin solapamiento",
                "Subir la temperatura del LLM para que deduzca el año",
            ),
            correctIndex = 0,
            explanation = "Contextual Retrieval inyecta el contexto del documento en cada chunk antes de generar el embedding e indexar en BM25, reduciendo drásticamente los fallos de recuperación en fragmentos ambiguos.",
        ),
        ExamQuestion(
            id = 3,
            topic = "Sub-Question Decomposition",
            difficulty = ExamDifficulty.INTERMEDIATE,
            question = "4. Un directivo pregunta: \"Compara el margen operativo de España frente al de Francia en Q4 2025\". Un solo embedding vectorial recupera solo un país. ¿Qué técnica de Pre-Retrieval es la más adecuada?",
            options = listOf(
                "HyDE inventando cifras financieras de ambos países",
                "Sub-Question Decomposition: dividir la consulta en sub-preguntas independientes por país, recuperar evidencia de cada una y sintetizar",
                "Quitar BM25 y usar solo búsqueda vectorial",
            ),
            correctIndex = 1,
            explanation = "Las preguntas comparativas multi-entidad requieren descomposición en sub-consultas paralelas para garantizar evidencia completa de ambas entidades antes de la síntesis final.",
        ),
        ExamQuestion(
            id = 4,
            topic = "Lost in the Middle",
            difficulty = ExamDifficulty.INTERMEDIATE,
            question = "5. Tras el Re-ranking tienes 5 chunks ordenados por relevancia (#1 el mejor, #5 el menos relevante). Para mitigar el efecto \"Lost in the Middle\" del LLM, ¿en qué orden conviene colocarlos en el prompt?",
            options = listOf(
                "En orden #1, #2, #3, #4, #5 estrictamente",
                "Poner el #1 y #2 en el centro del prompt (#4, #1, #2, #3, #5)",
                "Colocar los más relevantes en los extremos de máxima atención: #1, #3, #5, #4, #2",
            ),
            correctIndex = 2,
            explanation = "La atención de los LLMs sigue una curva en U (máxima al inicio y al final, mínima en el centro). Reordenar a (#1, #3, #5, #4, #2) sitúa los dos documentos más valiosos en los picos de 96% y 91%.",
        ),
        ExamQuestion(
            id = 5,
            topic = "Umbral CRAG",
            difficulty = ExamDifficulty.ADVANCED,
            question = "6. Un usuario pregunta sobre una política que NO existe en tu base documental. Tras el Cross-Encoder, el mejor documento obtiene una puntuación de 0.19 y tu umbral CRAG está en 0.45. ¿Qué debe hacer el sistema?",
            options = listOf(
                "Pasar los 3 mejores documentos al LLM igualmente para que intente responder",
                "Activar la acción correctiva (CRAG): descartar el contexto irrelevante y ejecutar un fallback seguro (búsqueda externa o responder que no consta en las fuentes)",
                "Bajar el parámetro k de RRF a 1",
            ),
            correctIndex = 1,
            explanation = "Corrective RAG (CRAG) usa un umbral de confianza para interceptar contextos pobres antes de que contaminen al LLM, previniendo alucinaciones con respuestas seguras o fuentes alternativas.",
        ),
        ExamQuestion(
            id = 6,
            topic = "GraphRAG Multi-Hop",
            difficulty = ExamDifficulty.ADVANCED,
            question = "7. Necesitas responder: \"¿Qué productos finales se verán afectados si cierra el Puerto de Busan?\", donde la conexión atraviesa 4 documentos distintos (puerto → naviera → chip → producto). ¿Qué arquitectura destaca aquí?",
            options = listOf(
                "RAG básico con Top-3 vectorial",
                "GraphRAG: recorrer relaciones explícitas multi-salto en un Grafo de Conocimiento conectado a tus documentos",
                "Chunking fijo de 100 tokens",
            ),
            correctIndex = 1,
            explanation = "El RAG vectorial estándar falla en razonamiento multi-hop porque el documento del Puerto de Busan nunca menciona el Producto Z-Pro. GraphRAG atraviesa las aristas explícitas para descubrir el impacto en cadena.",
        ),
        ExamQuestion(
            id = 7,
            topic = "Multimodal / HyDE",
            difficulty = ExamDifficulty.ADVANCED,
            question = "8. Tu empresa tiene miles de PDFs técnicos con planos eléctricos y tablas financieras complejas que se rompen al usar extractores OCR/texto clásicos. ¿Cuál es la solución más moderna?",
            options = listOf(
                "Multimodal RAG con modelos visión-lenguaje por parches (como ColPali) que indexan visualmente cada página sin destruir tablas ni diagramas",
                "Aplicar HyDE sobre texto extraído con errores",
                "Eliminar las tablas y conservar solo los títulos",
            ),
            correctIndex = 0,
            explanation = "Multimodal RAG (ej. ColPali + Late Interaction) codifica la página del PDF como imagen en embeddings multi-vector, preservando intacta la estructura visual de tablas, gráficos y planos.",
        ),
    )
}
