package com.example.taskify.model

data class Alarma(
    val id: Int = 0,
    val hora: String,           // Ej: "7:00 AM"
    val descripcion: String,    // Ej: "Despertar y ejercicio matutino"
    val dias: List<DiaSemana> = DiaSemana.entries, // Días activos
    val activa: Boolean = true,
    val tareaId: Int? = null    // Vincular con una tarea
)

enum class DiaSemana(val etiqueta: String) {
    LUNES("L"),
    MARTES("M"),
    MIERCOLES("Mi"),
    JUEVES("J"),
    VIERNES("V"),
    SABADO("S"),
    DOMINGO("D")
}
