package com.example.taskify

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.dp
import com.example.taskify.ui.theme.TaskifyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TaskifyTheme {
                TaskifyApp()
            }
        }

    }

}

@PreviewScreenSizes
@Composable
fun TaskifyApp() {
    var currentDestination by rememberSaveable { mutableStateOf(AppDestinations.TAREAS) }

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            AppDestinations.entries.forEach {
                item(
                    icon = {
                        Icon(
                            painterResource(it.icon),
                            contentDescription = it.label
                        )
                    },
                    label = { Text(it.label) },
                    selected = it == currentDestination,
                    onClick = { currentDestination = it }
                )
            }
        }
    ) {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            when (currentDestination) {
                AppDestinations.TAREAS -> {
                    Box(
                        modifier = Modifier.padding(innerPadding)
                    ) { PantallaTareas() }


                }

                AppDestinations.ALARMAS -> {
                    Text(
                        text = "Pantalla de alarmas",
                        modifier = Modifier.padding(innerPadding)
                    )
                }

                AppDestinations.CALENDARIO -> {
                    Text(
                        text = "Pantalla de calendario",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

enum class AppDestinations(
    val label: String,
    val icon: Int,
) {
    TAREAS("Tareas", R.drawable.ic_home),
    ALARMAS("Alarmas", R.drawable.ic_favorite),
    CALENDARIO("Calendario", R.drawable.ic_account_box),
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TaskifyTheme {
        Greeting("Pedro")
    }

}

@Composable
fun PantallaTareas() {
    var  tareas by rememberSaveable {
        mutableStateOf(
            listOf<Tarea>(
                Tarea("Estudiar Android"),
                Tarea("Hacer reporte"),
                Tarea("Revisar calendario")
            )
        )
    }

    var mostrarDialogo by rememberSaveable { mutableStateOf(false) }

    var nombreTarea by rememberSaveable { mutableStateOf("") }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .padding(bottom = 80.dp)
        ) {
            Text("Lista de tareas")

            tareas
                .sortedBy { it.completada }
                .forEach { tarea ->
                    CajaTarea(
                        tarea = tarea,
                        onCambiarEstado = {
                            tareas = tareas.map {
                                if (it == tarea) {
                                    it.copy(completada = !it.completada)
                                } else {
                                    it
                                }
                            }
                        }
                    )
                }
        }

        Button(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(16.dp),
            onClick = {
                mostrarDialogo = true
            }
        ) {
            Text("Agregar tarea")
        }
    }

    if (mostrarDialogo) if (mostrarDialogo) {

        DialogoNuevaTarea(

            onAgregar = { nombre ->

                tareas = tareas + Tarea(nombre)
                mostrarDialogo = false
            },

            onCerrar = {

                mostrarDialogo = false
            }
        )
    }
}

@Composable
fun DialogoNuevaTarea(
    onAgregar: (String) -> Unit,
    onCerrar: () -> Unit
){
    var nombreTarea by rememberSaveable {
        mutableStateOf("")
    }

    AlertDialog(
        onDismissRequest = {
            onCerrar()
        },

        title = {
            Text("Nueva tarea")
        },
        text = {
            OutlinedTextField(
                value = nombreTarea,
                onValueChange = { nombreTarea = it },
                label = { Text("Nombre de la tarea") }
            )
        },

        confirmButton = {
            Button(
                onClick = {
                    if (nombreTarea.isNotBlank()) {
                        onAgregar(nombreTarea)
                    }
                }
            ) {
                Text("Guardar")
            }
        },

        dismissButton = {
            Button(
                onClick = {
                    onCerrar()
                }
            ) {
                Text("Cancelar")
            }
        }
    )
}


@Composable
fun CajaTarea(
    tarea: Tarea,
    onCambiarEstado: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 8.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = tarea.completada,
                onCheckedChange = {
                    onCambiarEstado()
                }
            )

            Text(
                text = tarea.titulo,
                modifier = Modifier.padding(start = 8.dp)
            )
        }
    }
}