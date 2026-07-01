package com.example.taskify.screens


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.FloatingActionButton
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.taskify.components.BottomMenu
import com.example.taskify.components.NuevaTareaDialog
import com.example.taskify.components.PantallaSeleccionada
import com.example.taskify.components.TarjetaTarea
import com.example.taskify.viewmodel.TaskViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

import androidx.navigation.NavController

//val listaTareas = tareasViewModel.listaTareas

@Composable

fun PantallaTareas(
    navController: NavController,
    tareasViewModel: TaskViewModel = viewModel()

) {
    LaunchedEffect(Unit) {
        tareasViewModel.refrescarTareas()
    }

    var mostrarDialogo by remember {
        mutableStateOf(false)
    }
    val listaTareas = tareasViewModel.listaTareas
    Box(
        modifier = Modifier.fillMaxSize().background(Color(0xFFE4F2F7))
    ) {

        // 1. Contenido principal
        Column(
            modifier = Modifier.fillMaxSize() .padding(20.dp)
            //horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Tareas",
                color = Color(0xFF12171A),
                fontSize = 34.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 25.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            LazyColumn ( contentPadding = PaddingValues(bottom = 120.dp)){

                items(
                    items = listaTareas,
                    key = { it.id }
                ) { tarea ->

                    TarjetaTarea(
                        tarea = tarea,
                        onCheckedChange = { estado ->
                            if (estado) {
                                tareasViewModel.eliminarTarea(tarea)
                            }
                        },
                        onReminderClick = {
                            tareasViewModel.cambiarRecordatorioTarea(tarea, !tarea.recordatorio)
                        }
                    )

                }

            }

        }

        // 2. Botón flotante
       /* FloatingActionButton(
            onClick = {
                mostrarDialogo = true
            },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(
                    end = 55.dp,
                    bottom = 130.dp
                )
                .size(72.dp),
            containerColor = Color(0xFF9ADBF2)

        ) */FloatingActionButton(

        onClick = {
            mostrarDialogo = true
        },

        modifier = Modifier
            .align(Alignment.BottomEnd)
            .padding(
                end =45.dp,
                bottom = 150.dp
            )
            .size(72.dp),

        containerColor = Color(0xFF68C3E5),
//dar forma de circulo al boton
        shape = CircleShape

    ){

            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "Agregar tarea",
                tint = Color.White,
                modifier = Modifier.size(36.dp)
            )

        }

        BottomMenu(
            pantallaActual = PantallaSeleccionada.TAREAS,
            onPantallaSeleccionada = { pantalla ->
                when (pantalla) {
                    PantallaSeleccionada.TAREAS -> {}
                    PantallaSeleccionada.ALARMAS -> navController.navigate("alarmas")
                    PantallaSeleccionada.CALENDARIO -> navController.navigate("calendario")
                }
            },
            modifier = Modifier.align(Alignment.BottomCenter)
        )

        // 3. Diálogo
        if (mostrarDialogo) {

            NuevaTareaDialog(

                onDismiss = {
                    mostrarDialogo = false
                },

                onGuardar = { tarea ->

                    tareasViewModel.agregarTarea(tarea)

                    mostrarDialogo = false

                }

            )

        }

    }
}