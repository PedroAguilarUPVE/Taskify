package com.example.taskify.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.taskify.data.RepositorioAlarmas
import com.example.taskify.data.RepositorioTareas
import com.example.taskify.model.Alarma
import com.example.taskify.model.DiaSemana
import com.example.taskify.model.Tareas
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class TaskViewModel : ViewModel() {

    // Creamos una instancia del repositorio
    private val repositorio = RepositorioTareas()
    private val repositorioAlarmas = RepositorioAlarmas()

    // Lista de tareas que observará la interfaz
    var listaTareas: List<Tareas> by mutableStateOf(repositorio.obtenerTareas().toList())
        private set

    fun refrescarTareas() {
        listaTareas = repositorio.obtenerTareas().toList()
    }

    // Función para agregar una tarea
    fun agregarTarea(tarea: Tareas){
        val todasLasTareas = repositorio.obtenerTareas()
        val nuevoId = (todasLasTareas.maxOfOrNull { it.id } ?: 0) + 1
        val nuevaTarea = tarea.copy(id = nuevoId)

        repositorio.agregarTarea(nuevaTarea)
        
        // Si tiene recordatorio, crear una alarma
        if (nuevaTarea.recordatorio) {
            crearAlarmaParaTarea(nuevaTarea)
        }
        
        listaTareas = repositorio.obtenerTareas().toList()
    }

    // Función para eliminar una tarea
    fun eliminarTarea(tarea: Tareas) {
        repositorio.eliminarTarea(tarea)
        // Eliminar alarma asociada
        val alarmas = repositorioAlarmas.obtenerAlarmas()
        val alarmaAsociada = alarmas.find { it.tareaId == tarea.id }
        if (alarmaAsociada != null) {
            repositorioAlarmas.eliminarAlarma(alarmaAsociada)
        }
        listaTareas = repositorio.obtenerTareas().toList()
    }

    fun cambiarEstadoTarea(tarea: Tareas, estado: Boolean) {
        val index = listaTareas.indexOf(tarea)

        if (index != -1) {
            val nuevaLista = listaTareas.toMutableList()
            nuevaLista[index] = tarea.copy(completada = estado)
            listaTareas = nuevaLista
        }
    }

    fun cambiarRecordatorioTarea(tarea: Tareas, estado: Boolean) {
        val tareaActualizada = tarea.copy(recordatorio = estado)
        repositorio.actualizarTarea(tareaActualizada)
        
        val alarmas = repositorioAlarmas.obtenerAlarmas()
        val alarmaAsociada = alarmas.find { it.tareaId == tarea.id }
        
        if (estado) {
            if (alarmaAsociada == null) {
                crearAlarmaParaTarea(tareaActualizada)
            } else {
                repositorioAlarmas.actualizarAlarma(alarmaAsociada.copy(activa = true))
            }
        } else {
            if (alarmaAsociada != null) {
                repositorioAlarmas.actualizarAlarma(alarmaAsociada.copy(activa = false))
            }
        }
        
        listaTareas = repositorio.obtenerTareas().toList()
    }
    
    private fun crearAlarmaParaTarea(tarea: Tareas) {
        val todasLasAlarmas = repositorioAlarmas.obtenerAlarmas()
        val nuevoIdAlarma = (todasLasAlarmas.maxOfOrNull { it.id } ?: 0) + 1
        val diaSemana = obtenerDiaSemanaDeFecha(tarea.fecha)
        
        val nuevaAlarma = Alarma(
            id = nuevoIdAlarma,
            hora = tarea.hora,
            descripcion = "Recordatorio: ${tarea.titulo}",
            dias = if (diaSemana != null) listOf(diaSemana) else DiaSemana.entries,
            activa = true,
            tareaId = tarea.id
        )
        repositorioAlarmas.agregarAlarma(nuevaAlarma)
    }

    private fun obtenerDiaSemanaDeFecha(fecha: String): DiaSemana? {
        return try {
            val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            val date = sdf.parse(fecha)
            if (date != null) {
                val cal = Calendar.getInstance()
                cal.time = date
                when (cal.get(Calendar.DAY_OF_WEEK)) {
                    Calendar.MONDAY -> DiaSemana.LUNES
                    Calendar.TUESDAY -> DiaSemana.MARTES
                    Calendar.WEDNESDAY -> DiaSemana.MIERCOLES
                    Calendar.THURSDAY -> DiaSemana.JUEVES
                    Calendar.FRIDAY -> DiaSemana.VIERNES
                    Calendar.SATURDAY -> DiaSemana.SABADO
                    Calendar.SUNDAY -> DiaSemana.DOMINGO
                    else -> null
                }
            } else null
        } catch (e: Exception) {
            null
        }
    }
}//clas