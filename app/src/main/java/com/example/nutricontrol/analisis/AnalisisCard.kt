package com.example.nutricontrol.analisis

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.nutricontrol.R


@Composable
fun RefugioCercanoCard(
    nombre: String,
    direccion: String,
    telefono: String,
    horario: String,
    servicios: List<String>,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        elevation = CardDefaults.cardElevation(4.dp),
        colors    = CardDefaults.cardColors(containerColor = Color.White),
        shape     = CardDefaults.shape
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(
                nombre,
                fontSize   = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color      = Color(0xFF2E7D32)
            )
            Spacer(Modifier.height(8.dp))
            Text(
                "Dirección: $direccion",
                fontSize = 14.sp,
                color = Color.Black
            )
            Text(
                "Teléfono: $telefono",
                fontSize = 14.sp,
                color = Color.Black
            )
            Text(
                "Horario: $horario",
                fontSize = 14.sp,
                color = Color.Black
            )
            Spacer(Modifier.height(8.dp))
            Text(
                "Servicios:",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2E7D32)
            )
            Spacer(Modifier.height(4.dp))
            servicios.forEach { servicio ->
                Text(
                    "• $servicio",
                    fontSize = 13.sp,
                    color    = Color.Black,
                    modifier = Modifier.padding(start = 8.dp, top = 2.dp)
                )
            }
        }
    }
}