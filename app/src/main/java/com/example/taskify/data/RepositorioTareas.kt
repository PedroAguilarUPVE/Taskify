package com.example.taskify.data

import com.example.taskify.model.Tareas

class RepositorioTareas {
    fun obtenerTareas(): MutableList<Tareas>{
        return Database.tareas
    }

    fun agregarTarea(tarea: Tareas) {
        Database.tareas.add(tarea)
    }

    fun eliminarTarea(tarea: Tareas) {
        Database.tareas.remove(tarea)
    }

    fun actualizarTarea(tareaActualizada: Tareas) {
        val index = Database.tareas.indexOfFirst { it.id == tareaActualizada.id }
        if (index != -1) {
            Database.tareas[index] = tareaActualizada
        }
    }
}