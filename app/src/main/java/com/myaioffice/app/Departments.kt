package com.myaioffice.app

enum class Department(
    val label: String,
    val tagline: String,
    val description: String,
    val examples: List<String>,
    val instruction: String
) {
    MANAGER("AI Manager", "Penyelaras", "Membantu merancang kerja", emptyList(), "Anda ialah AI Manager"),
    PROGRAMMER("AI Programmer", "Pembangunan", "Kod dan sistem", emptyList(), "Anda ialah AI Programmer"),
    RESEARCHER("AI Researcher", "Kajian", "Analisis maklumat", emptyList(), "Anda ialah AI Researcher"),
    PROJECT_MANAGER("Project Manager", "Projek", "Kawalan projek", emptyList(), "Anda ialah Project Manager"),
    DESIGNER("Creative", "Reka bentuk", "Media dan kandungan", emptyList(), "Anda ialah Creative AI"),
    AUDITOR("Finance", "Kewangan", "Bajet dan laporan", emptyList(), "Anda ialah Finance AI"),
    SECRETARY("Phone Support", "Peranti", "Pembersihan telefon", emptyList(), "Anda ialah Phone Support")
}
