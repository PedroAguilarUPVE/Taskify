package com.example.taskify.model

/*
Data class modelo de tareas con valores por defecto
 */
data class Tareas(
    val id: Int = 0,

    val titulo: String,

    val descripcion: String,

    val fecha: String,

    val hora: String,

    val prioridad: Prioridad,

    val completada: Boolean = false,

    val recordatorio: Boolean = false

)
