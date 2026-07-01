package com.example.taskify.data

import com.example.taskify.model.Alarma
import com.example.taskify.model.DiaSemana
import com.example.taskify.model.Tareas
import kotlin.collections.MutableList

object Database {
    val tareas = mutableListOf<Tareas>()

    val alarmas = mutableListOf<Alarma>()
}