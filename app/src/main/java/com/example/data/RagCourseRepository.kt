package com.example.data

import com.example.model.BadgeTone
import com.example.model.ProductionChecklistItem
import com.example.model.QuizQuestion
import com.example.model.RagModuleMeta
import com.example.model.RerankDocument

object RagCourseRepository {

    val modules: List<RagModuleMeta> = listOf(
        RagModuleMeta(
            index = 0,
            shortTitle = "¿Qué es RAG?",
            subtitle = "El concepto desde cero",
            badgeText = "Módulo 1 • Fundamentos",
            badgeTone = BadgeTone.PRIMARY,
        ),
        RagModuleMeta(
            index = 1,
            shortTitle = "Chunking y Embeddings",
            subtitle = "Preparar tus documentos",
            badgeText = "Módulo 2 • Indexación (Los Cimientos)",
            badgeTone = BadgeTone.PRIMARY,
        ),
        RagModuleMeta(
            index = 2,
            shortTitle = "Búsqueda Híbrida",
            subtitle = "Vectores + BM25 (RRF)",
            badgeText = "Módulo 3 • Motor de Búsqueda",
            badgeTone = BadgeTone.PRIMARY,
        ),
        RagModuleMeta(
            index = 3,
            shortTitle = "Pre-Retrieval",
            subtitle = "Multi-Query y HyDE",
            badgeText = "Módulo 4 • Pre-Retrieval",
            badgeTone = BadgeTone.PRIMARY,
        ),
        RagModuleMeta(
            index = 4,
            shortTitle = "Re-ranking (Cross-Encoder)",
            subtitle = "Laboratorio interactivo",
            badgeText = "Módulo 5 • Optimización Estrella",
            badgeTone = BadgeTone.EMERALD,
        ),
        RagModuleMeta(
            index = 5,
            shortTitle = "RAG Avanzado y Futuro",
            subtitle = "GraphRAG, CRAG y Agentes",
            badgeText = "Módulo 6 • Más Allá de lo Básico",
            badgeTone = BadgeTone.PRIMARY,
        ),
        RagModuleMeta(
            index = 6,
            shortTitle = "Reto Final + Checklist",
            subtitle = "Pon a prueba lo aprendido",
            badgeText = "Módulo 7 • Evaluación Final",
            badgeTone = BadgeTone.AMBER,
        ),
    )

    val rerankDocuments: List<RerankDocument> = listOf(
        RerankDocument(
            id = "A",
            text = "\"Nuestra suscripción anual ofrece un 20% de descuento frente al plan mensual. Puedes mejorar tu plan en cualquier momento.\"",
            vecScore = 0.84f,
            rerankScore = 0.14f,
            vecReason = "Alta similitud superficial: repite \"suscripción anual\" y \"20\".",
            rerankReason = "Descartado por Cross-Encoder: habla de descuentos (20%), NO de cancelación ni reembolsos.",
        ),
        RerankDocument(
            id = "B",
            text = "\"Los reembolsos para suscripciones anuales solo se aprueban durante los primeros 14 días naturales tras el cobro. Pasado ese plazo no hay devolución.\"",
            vecScore = 0.79f,
            rerankScore = 0.98f,
            vecReason = "Quedó #2 porque usa \"devolución\" y \"14 días\" en vez de \"20 días\".",
            rerankReason = "Respuesta exacta: responde directamente a si tras 20 días hay reembolso (NO, el límite son 14 días).",
        ),
        RerankDocument(
            id = "C",
            text = "\"Para cancelar una cuenta ve a Ajustes > Facturación > Cancelar renovación automática. Seguirás teniendo acceso hasta fin de ciclo.\"",
            vecScore = 0.77f,
            rerankScore = 0.89f,
            vecReason = "Quedó #3 por coincidir con \"cancelar\".",
            rerankReason = "Muy útil: explica paso a paso cómo ejecutar la cancelación.",
        ),
        RerankDocument(
            id = "D",
            text = "\"Historia de la compañía: en los últimos 20 días hemos superado los 50.000 suscriptores anuales en Europa.\"",
            vecScore = 0.75f,
            rerankScore = 0.04f,
            vecReason = "Falso positivo clásico: contiene \"20 días\" y \"suscriptores anuales\".",
            rerankReason = "Descartado: es una nota de prensa irrelevante.",
        ),
        RerankDocument(
            id = "E",
            text = "\"Excepciones de reembolso fuera de plazo: si sufriste un fallo técnico grave documentado, soporte puede evaluar un reembolso prorrateado.\"",
            vecScore = 0.71f,
            rerankScore = 0.82f,
            vecReason = "Estaba al final (#5) y casi queda fuera del Top-3.",
            rerankReason = "Rescatado al Top-3: aporta el matiz crucial sobre excepciones pasados los 14 días.",
        ),
    )

    val quizQuestions: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = 0,
            question = "1. Tu RAG responde bien a preguntas generales, pero falla estrepitosamente cuando los usuarios buscan códigos exactos de factura (ej. \"INV-8821-B\"). ¿Qué debes añadir primero?",
            options = listOf(
                "Cambiar a un LLM más caro y grande",
                "Búsqueda Híbrida combinando Vectores + BM25 (RRF)",
                "Hacer chunks más pequeños de 20 palabras",
            ),
            correctIndex = 1,
            explanation = "¡Exacto! Los embeddings vectoriales difuminan códigos y siglas; añadir BM25 en una Búsqueda Híbrida resuelve las coincidencias literales al instante.",
        ),
        QuizQuestion(
            id = 1,
            question = "2. Tu buscador vectorial recupera 20 fragmentos donde está la respuesta correcta, pero suele aparecer en la posición #9 mientras que en el #1 y #2 se cuela ruido. ¿Cuál es la mejor solución?",
            options = listOf(
                "Aplicar un modelo de Re-ranking (Cross-Encoder) sobre el Top-20 para quedarte con el mejor Top-3",
                "Subir la temperatura del LLM a 1.0",
                "Eliminar los metadatos de la base de datos",
            ),
            correctIndex = 0,
            explanation = "¡Correcto! Ese es exactamente el trabajo del Re-ranker: evaluar minuciosamente el par (pregunta, documento) para subir los fragmentos verdaderamente relevantes al Top-3.",
        ),
        QuizQuestion(
            id = 2,
            question = "3. ¿Por qué NO usamos un Cross-Encoder (Re-ranker) directamente sobre 1 millón de documentos desde el principio?",
            options = listOf(
                "Porque los Cross-Encoders no entienden español",
                "Porque sería demasiado lento y costoso computacionalmente; por eso primero filtramos rápido con Bi-Encoder/BM25 y luego reordenamos solo el Top-50",
                "Porque los Cross-Encoders tienen menos precisión que los vectores",
            ),
            correctIndex = 1,
            explanation = "¡Muy bien! Combinar recuperación rápida (Bi-Encoder/BM25) + reordenamiento preciso (Cross-Encoder) logra alta velocidad y máxima calidad.",
        ),
        QuizQuestion(
            id = 3,
            question = "4. Los fragmentos recuperados pierden sentido porque el documento habla de precios sin mencionar en cada párrafo de qué producto se trata. ¿Qué técnica de indexación ayuda más?",
            options = listOf(
                "Contextual Retrieval (añadir contexto del documento/sección a cada chunk) o Parent-Child Chunking",
                "Quitar el paso de Retrieval y preguntar de memoria al LLM",
                "Reducir el Top-K a 1",
            ),
            correctIndex = 0,
            explanation = "¡Brillante! Enriquecer cada chunk con su contexto de origen evita fragmentos huérfanos y mejora enormemente tanto la búsqueda como la respuesta final.",
        ),
    )

    val productionChecklist: List<ProductionChecklistItem> = listOf(
        ProductionChecklistItem(
            id = 1,
            title = "Parent-Child Chunking o Contextual Retrieval",
            detail = "Añade contexto del documento y sección a cada fragmento para evitar chunks huérfanos.",
        ),
        ProductionChecklistItem(
            id = 2,
            title = "Búsqueda Híbrida (Vectores + BM25 con RRF)",
            detail = "Combina comprensión semántica con coincidencia exacta de siglas, códigos y referencias.",
        ),
        ProductionChecklistItem(
            id = 3,
            title = "Re-ranker (Cross-Encoder) Top-50 ➔ Top-5",
            detail = "Recupera Top-25 o Top-50 candidatos rápidos y entrega solo el mejor Top-5 al LLM.",
        ),
        ProductionChecklistItem(
            id = 4,
            title = "Umbral mínimo de relevancia",
            detail = "Descarta el ruido cuando el dato no exista en tus fuentes para evitar alucinaciones.",
        ),
    )
}
