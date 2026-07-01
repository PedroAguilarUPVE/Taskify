package com.example.taskify.data

import com.example.taskify.model.Alarma

class RepositorioAlarmas {

    fun obtenerAlarmas(): MutableList<Alarma> {
        return Database.alarmas
    }

    fun agregarAlarma(alarma: Alarma) {
        Database.alarmas.add(alarma)
    }

    fun eliminarAlarma(alarma: Alarma) {
        Database.alarmas.remove(alarma)
    }

    fun actualizarAlarma(alarmaActualizada: Alarma) {
        val index = Database.alarmas.indexOfFirst { it.id == alarmaActualizada.id }
        if (index != -1) {
            Database.alarmas[index] = alarmaActualizada
        }
    }
}