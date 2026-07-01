package com.example.taskify.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDefaults
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TimePicker
import androidx.compose.material3.TimePickerDefaults
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SwitchDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.taskify.model.Prioridad
import com.example.taskify.model.Tareas
import com.example.taskify.ui.theme.AzulBoton
import com.example.taskify.ui.theme.AzulOscuro
import com.example.taskify.ui.theme.FondoModal
import com.example.taskify.ui.theme.TextoPrincipal
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NuevaTareaDialog(
    onDismiss: () -> Unit,
    onGuardar: (Tareas) -> Unit

) {

    var titulo by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var fecha by remember { mutableStateOf("Seleccionar fecha") }
    var hora by remember { mutableStateOf("Seleccionar hora") }
    var prioridadSeleccionada by remember {mutableStateOf(Prioridad.MEDIA) }
    var activarRecordatorio by remember { mutableStateOf(false) }

    var mostrarDatePicker by remember {
        mutableStateOf(false)
    }

    var mostrarTimePicker by remember {
        mutableStateOf(false)
    }

// Calendario
    val calendar = Calendar.getInstance()

    AlertDialog(
        containerColor = Color(0xFFFFF9F9),
        shape = RoundedCornerShape(20.dp),
        onDismissRequest = {
            onDismiss()

        },
        title = {
            Text(
                text = "Nueva Tarea",
                color = Color(0xFF565050),
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column {
                OutlinedTextField(
                    value = titulo,
                    onValueChange = {
                        titulo = it
                    },
                    label = {
                        Text(
                            text = "Título",
                            //color = Color(0xFF9A9898)
                        )

                    },
                    colors = OutlinedTextFieldDefaults.colors(

                        focusedBorderColor = AzulOscuro,
                        unfocusedBorderColor = Color.LightGray,

                        focusedLabelColor = AzulOscuro,
                        unfocusedLabelColor = Color.Gray,

                        cursorColor = AzulOscuro

                    ),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    singleLine = true
                )
                //fin de text
                Spacer(modifier = Modifier.height(14.dp))
                OutlinedTextField(
                    value = descripcion,
                    onValueChange = {
                        descripcion = it
                    },
                    label = {
                        Text(
                            text = "Descripción",
                            color = Color(0xFF9A9898)
                        )
                    },
                    colors = OutlinedTextFieldDefaults.colors(

                        focusedBorderColor = AzulOscuro,
                        unfocusedBorderColor = Color.LightGray,

                        focusedLabelColor = AzulOscuro,
                        unfocusedLabelColor = Color.Gray,

                        cursorColor = AzulOscuro

                    ),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedButton(

                    onClick = {
                        mostrarDatePicker = true
                    },

                    modifier = Modifier.fillMaxWidth()

                ) {

                    Icon(
                        imageVector = Icons.Default.CalendarToday,
                        contentDescription = null,
                        tint = Color.Gray
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        text = fecha,
                        color = Color.Gray
                    )

                }
                //fin datepicker
                Spacer(modifier = Modifier.height(10.dp))
                OutlinedButton(
                    onClick = {
                        mostrarTimePicker = true
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(
                        imageVector = Icons.Default.AccessTime,
                        contentDescription = null,
                        tint = Color.Gray
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = hora,
                        color = Color.Gray
                    )
                }
                //fin time picker
                Spacer(modifier = Modifier.height(18.dp))

                Text(
                    text = "Prioridad",
                    color = Color(0xFF9A9898),
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Button(
                        onClick = {
                            prioridadSeleccionada = Prioridad.BAJA

                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor =
                                if (prioridadSeleccionada == Prioridad.BAJA)
                                    Color(0xFF4CAF50)
                                else
                                    Color(0xFFEAEAEA)
                        )

                    ) {
                        Text(
                            "Baja",
                            color = Color.Black
                        )
                    }
                    Button(
                        onClick = {
                            prioridadSeleccionada = Prioridad.MEDIA
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor =
                                if (prioridadSeleccionada == Prioridad.MEDIA)
                                    Color(0xFFFFC107)
                                else
                                    Color(0xFFEAEAEA)
                        )
                    ) {
                        Text(
                            "Media",
                            color = Color.Black
                        )
                    }
                    Button(
                        onClick = {
                            prioridadSeleccionada = Prioridad.ALTA
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor =
                                if (prioridadSeleccionada == Prioridad.ALTA)
                                    Color(0xFFF44336)
                                else
                                    Color(0xFFEAEAEA)
                        )
                    ) {
                        Text(
                            "Alta",
                            color = Color.White
                        )
                    }
                }
                Spacer(modifier = Modifier.height(18.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "Activar recordatorio",
                        color = Color(0xFF9A9898)
                    )
                    Switch(
                        checked = activarRecordatorio,
                        onCheckedChange = {
                            activarRecordatorio = it
                        },
                        colors = SwitchDefaults.colors(

                            checkedThumbColor = AzulOscuro,
                            checkedTrackColor = AzulBoton,
                            checkedBorderColor = AzulOscuro

                        )
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val nuevaTarea = Tareas(
                        titulo = titulo,
                        descripcion = descripcion,
                        fecha = fecha,
                        hora = hora,
                        prioridad = prioridadSeleccionada,
                        recordatorio = activarRecordatorio
                    )
                    onGuardar(nuevaTarea)
                },
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFA8D8EA)
                )
            ) {
                Text(
                    "Guardar",
                    color = Color.Black
                )
            }
        },
        dismissButton = {
            Button(
                onClick = {
                    onDismiss()
                },
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFE0E0E0)
                )
            ) {
                Text(
                    "Cancelar",
                    color = Color.Black
                )
            }
        }
    )

    // Diálogo para el DatePicker
    if (mostrarDatePicker) {
        val estadoFecha = rememberDatePickerState()
        DatePickerDialog(
            onDismissRequest = {
                mostrarDatePicker = false
            },
            confirmButton = {
                Button(
                    onClick = {
                        estadoFecha.selectedDateMillis?.let { millis ->
                            val formato = SimpleDateFormat(
                                "dd/MM/yyyy",
                                Locale.getDefault()
                            ).apply {
                                timeZone = java.util.TimeZone.getTimeZone("UTC")
                            }
                            fecha = formato.format(Date(millis))
                            activarRecordatorio = true
                        }
                        mostrarDatePicker = false
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AzulOscuro,
                        contentColor = Color.White
                    )
                ) {
                    Text("Aceptar")
                }
            },
            dismissButton = {
                Button(
                    onClick = {
                        mostrarDatePicker = false
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFE0E0E0),
                        contentColor = Color.Black
                    )
                ) {
                    Text("Cancelar")
                }
            }
        ) {
            DatePicker(
                state = estadoFecha,
                colors = DatePickerDefaults.colors(
                    containerColor = FondoModal,
                    titleContentColor = TextoPrincipal,
                    headlineContentColor = TextoPrincipal,
                    weekdayContentColor = Color.Gray,
                    dayContentColor = TextoPrincipal,
                    todayContentColor = AzulOscuro,
                    selectedDayContainerColor = AzulOscuro,
                    selectedDayContentColor = Color.White,
                    todayDateBorderColor = AzulOscuro
                )
            )
        }
    }

    // Diálogo para el TimePicker
    if (mostrarTimePicker) {
        val estadoHora = rememberTimePickerState(
            initialHour = calendar.get(Calendar.HOUR_OF_DAY),
            initialMinute = calendar.get(Calendar.MINUTE),
            is24Hour = true
        )

        AlertDialog(
            onDismissRequest = { mostrarTimePicker = false },
            confirmButton = {
                Button(
                    onClick = {
                        val horaFormateada = String.format(Locale.getDefault(), "%02d:%02d", estadoHora.hour, estadoHora.minute)
                        hora = horaFormateada
                        activarRecordatorio = true
                        mostrarTimePicker = false
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AzulOscuro,
                        contentColor = Color.White
                    )
                ) {
                    Text("Aceptar")
                }
            },
            dismissButton = {
                Button(
                    onClick = { mostrarTimePicker = false },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFE0E0E0),
                        contentColor = Color.Black
                    )
                ) {
                    Text("Cancelar")
                }
            },
            text = {
                TimePicker(
                    state = estadoHora,
                    colors = TimePickerDefaults.colors(
                        clockDialColor = Color(0xFFEAEAEA),
                        clockDialSelectedContentColor = Color.White,
                        clockDialUnselectedContentColor = TextoPrincipal,
                        selectorColor = AzulOscuro,
                        periodSelectorBorderColor = AzulOscuro,
                        periodSelectorSelectedContainerColor = AzulOscuro,
                        periodSelectorUnselectedContainerColor = Color.Transparent,
                        periodSelectorSelectedContentColor = Color.White,
                        periodSelectorUnselectedContentColor = TextoPrincipal,
                        timeSelectorSelectedContainerColor = AzulOscuro,
                        timeSelectorUnselectedContainerColor = Color(0xFFEAEAEA),
                        timeSelectorSelectedContentColor = Color.White,
                        timeSelectorUnselectedContentColor = TextoPrincipal
                    )
                )
            }
        )
    }
}
