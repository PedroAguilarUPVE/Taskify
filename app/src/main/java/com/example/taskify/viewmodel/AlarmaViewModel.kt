package com.example.taskify.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.taskify.data.RepositorioAlarmas
import com.example.taskify.data.RepositorioTareas
import com.example.taskify.model.Alarma
import com.example.taskify.model.DiaSemana

class AlarmaViewModel : ViewModel() {

    private val repositorio = RepositorioAlarmas()
    private val repositorioTareas = RepositorioTareas()

    var listaAlarmas: List<Alarma> by mutableStateOf(repositorio.obtenerAlarmas().toList())
        private set

    fun refrescarAlarmas() {
        listaAlarmas = repositorio.obtenerAlarmas().toList()
    }

    fun agregarAlarma(alarma: Alarma) {
        val nuevaAlarma = alarma.copy(id = (listaAlarmas.maxOfOrNull { it.id } ?: 0) + 1)
        repositorio.agregarAlarma(nuevaAlarma)
        listaAlarmas = repositorio.obtenerAlarmas().toList()
    }

    fun eliminarAlarma(alarma: Alarma) {
        repositorio.eliminarAlarma(alarma)
        
        // Si estaba vinculada a una tarea, desactivar recordatorio en la tarea
        alarma.tareaId?.let { idTarea ->
            val tarea = repositorioTareas.obtenerTareas().find { it.id == idTarea }
            if (tarea != null) {
                repositorioTareas.actualizarTarea(tarea.copy(recordatorio = false))
            }
        }
        
        listaAlarmas = repositorio.obtenerAlarmas().toList()
    }

    fun cambiarEstadoAlarma(alarma: Alarma, activa: Boolean) {
        val alarmaActualizada = alarma.copy(activa = activa)
        repositorio.actualizarAlarma(alarmaActualizada)
        
        // Sincronizar con la tarea vinculada
        alarma.tareaId?.let { idTarea ->
            val tarea = repositorioTareas.obtenerTareas().find { it.id == idTarea }
            if (tarea != null) {
                repositorioTareas.actualizarTarea(tarea.copy(recordatorio = activa))
            }
        }

        listaAlarmas = repositorio.obtenerAlarmas().toList()
    }

    fun cambiarDiasAlarma(alarma: Alarma, nuevosDias: List<DiaSemana>) {
        val alarmaActualizada = alarma.copy(dias = nuevosDias)
        repositorio.actualizarAlarma(alarmaActualizada)
        listaAlarmas = repositorio.obtenerAlarmas().toList()
    }
}