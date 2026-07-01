package com.example.taskify.components


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.NotificationsOff
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.taskify.model.Prioridad
import com.example.taskify.model.Tareas
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.taskify.ui.theme.AzulOscuro
import com.example.taskify.ui.theme.FondoModal
import com.example.taskify.ui.theme.TextoPrincipal


fun obtenerColorPrioridad(prioridad: Prioridad): Color {
    return when (prioridad) {
        Prioridad.ALTA -> Color(0xFFF44336)   // rojo
        Prioridad.MEDIA -> Color(0xFFFFC107)  // amarillo
        Prioridad.BAJA -> Color(0xFF4CAF50)   // verde
    
    }
}


@Composable
fun TarjetaTarea(
    tarea: Tareas,
    onCheckedChange: (Boolean) -> Unit,
    onReminderClick: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 8.dp),

        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = FondoModal
        )

    ) {

        Row(
            modifier = Modifier.padding(16.dp)
        ) {

            Box(

                modifier = Modifier
                    .width(6.dp)
                    .height(70.dp)
                    .background(obtenerColorPrioridad(tarea.prioridad))

            )
            Checkbox(
                checked = tarea.completada,

                onCheckedChange = { nuevoEstado ->
                    onCheckedChange(nuevoEstado)
                },

                colors = CheckboxDefaults.colors(

                    checkedColor = AzulOscuro,

                    uncheckedColor = Color.Gray

                )

            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = tarea.titulo,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextoPrincipal
                )

                Text(
                    text = tarea.descripcion,
                    color = Color.Gray,
                    fontSize = 13.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "${tarea.fecha} • ${tarea.hora}",
                    color = Color.Gray,
                    fontSize = 11.sp
                )

            }

            
            IconButton(
                onClick = onReminderClick
            ) {

                Icon(

                    imageVector =
                        if(tarea.recordatorio)
                            Icons.Default.Notifications
                        else
                            Icons.Default.NotificationsOff,

                    contentDescription = null,

                    tint =
                        if(tarea.recordatorio)
                            AzulOscuro
                        else
                            Color.Gray

                )

            }

        }

    }

}