package com.example.taskify.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.taskify.components.BottomMenu
import com.example.taskify.components.NuevaAlarmaDialog
import com.example.taskify.components.PantallaSeleccionada
import com.example.taskify.components.TarjetaAlarma
import com.example.taskify.ui.theme.TaskifyTheme
import com.example.taskify.viewmodel.AlarmaViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

import androidx.navigation.NavHostController

@Composable
fun PantallaAlarmas(
    navController: NavHostController,
    alarmaViewModel: AlarmaViewModel = viewModel()
) {
    LaunchedEffect(Unit) {
        alarmaViewModel.refrescarAlarmas()
    }

    var mostrarDialogo by remember { mutableStateOf(false) }
    val listaAlarmas = alarmaViewModel.listaAlarmas

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE4F2F7))
    ) {

        // 1. Contenido principal
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {
            Text(
                text = "Alarmas",
                color = Color(0xFF12171A),
                fontSize = 34.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 25.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(bottom = 200.dp)
            ) {
                items(
                    items = listaAlarmas,
                    key = { it.id }
                ) { alarma ->
                    TarjetaAlarma(
                        alarma = alarma,
                        onEliminar = { alarmaViewModel.eliminarAlarma(alarma) },
                        onActivaChange = { estado -> alarmaViewModel.cambiarEstadoAlarma(alarma, estado) },
                        onDiasChange = { nuevosDias -> alarmaViewModel.cambiarDiasAlarma(alarma, nuevosDias) }
                    )
                }
            }
        }

        // 2. Botón flotante
        FloatingActionButton(
            onClick = { mostrarDialogo = true },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(
                    end = 45.dp,
                    bottom = 150.dp
                )
                .size(72.dp),
            containerColor = Color(0xFF68C3E5),
            shape = CircleShape
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "Agregar alarma",
                tint = Color.White,
                modifier = Modifier.size(36.dp)
            )
        }

        BottomMenu(

            pantallaActual = PantallaSeleccionada.ALARMAS,

            onPantallaSeleccionada = { pantalla ->
                when (pantalla) {
                    PantallaSeleccionada.TAREAS -> navController.navigate("tareas")
                    PantallaSeleccionada.ALARMAS -> {}
                    PantallaSeleccionada.CALENDARIO -> navController.navigate("calendario")
                }
            },

            modifier = Modifier
                .align(Alignment.BottomCenter)

        )
        // 3. Diálogo
        if (mostrarDialogo) {
            NuevaAlarmaDialog(
                onDismiss = { mostrarDialogo = false },
                onGuardar = { alarma ->
                    alarmaViewModel.agregarAlarma(alarma)
                    mostrarDialogo = false
                }
            )
        }
    }
}

