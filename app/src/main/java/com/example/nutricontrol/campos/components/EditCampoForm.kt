package com.example.nutricontrol.campos.components

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.nutricontrol.R
import com.example.nutricontrol.campos.Mascota

@OptIn(ExperimentalMaterial3Api::class)
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun EditMascotaForm(
    mascota: Mascota,
    onSave: (Mascota) -> Unit
) {
    var nombre    by remember { mutableStateOf(mascota.nombre) }
    var edad      by remember { mutableStateOf(mascota.edad) }
    var especie   by remember { mutableStateOf(mascota.especie) }
    var estado    by remember { mutableStateOf(mascota.estado) }

    val isFormValid = nombre.isNotBlank() && edad.isNotBlank() && especie.isNotBlank() && estado.isNotBlank()

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize()
    ) {
        Spacer(Modifier.height(16.dp))

        Card(
            shape     = RoundedCornerShape(12.dp),
            elevation = CardDefaults.cardElevation(4.dp),
            colors    = CardDefaults.cardColors(containerColor = Color.White),
            modifier  = Modifier
                .widthIn(max = 320.dp)
                .padding(horizontal = 8.dp)
        ) {
            Column(Modifier.padding(16.dp)) {
                Image(
                    painter           = painterResource(id = R.drawable.ic_fotoperro),
                    contentDescription = null,
                    modifier           = Modifier
                        .size(120.dp)
                        .align(Alignment.CenterHorizontally)
                )
                Spacer(Modifier.height(24.dp))

                OutlinedTextField(
                    value          = nombre,
                    onValueChange  = { nombre = it },
                    label          = { Text("Nombre de la mascota:", fontSize = 16.sp, color = Color(0xFF2E7D32))},
                    textStyle      = TextStyle(fontSize = 18.sp, color = Color(0xFF2E7D32)),
                    singleLine     = true,
                    modifier       = Modifier.fillMaxWidth(),
                    colors         = TextFieldDefaults.outlinedTextFieldColors(
                        focusedBorderColor   = Color(0xFF2E7D32),
                        unfocusedBorderColor = Color(0xFF2E7D32),
                        cursorColor          = Color(0xFF2E7D32)
                    )
                )
                Spacer(Modifier.height(16.dp))

                OutlinedTextField(
                    value          = edad,
                    onValueChange  = { edad = it.filter { c -> c.isDigit() } },
                    label          = { Text("Edad (en años):", fontSize = 16.sp, color = Color(0xFF2E7D32)) },
                    textStyle      = TextStyle(fontSize = 18.sp, color = Color(0xFF2E7D32)),
                    singleLine     = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier       = Modifier.fillMaxWidth(),
                    colors         = TextFieldDefaults.outlinedTextFieldColors(
                        focusedBorderColor   = Color(0xFF2E7D32),
                        unfocusedBorderColor = Color(0xFF2E7D32),
                        cursorColor          = Color(0xFF2E7D32)
                    )
                )
                Spacer(Modifier.height(16.dp))

                OutlinedTextField(
                    value          = especie,
                    onValueChange  = { especie = it },
                    label          = { Text("Especie:", fontSize = 16.sp, color = Color(0xFF2E7D32)) },
                    textStyle      = TextStyle(fontSize = 18.sp, color = Color(0xFF2E7D32)),
                    singleLine     = true,
                    modifier       = Modifier.fillMaxWidth(),
                    colors         = TextFieldDefaults.outlinedTextFieldColors(
                        focusedBorderColor   = Color(0xFF2E7D32),
                        unfocusedBorderColor = Color(0xFF2E7D32),
                        cursorColor          = Color(0xFF2E7D32)
                    )
                )
                Spacer(Modifier.height(16.dp))

                OutlinedTextField(
                    value          = estado,
                    onValueChange  = { estado = it },
                    label          = { Text("Estado:", fontSize = 16.sp, color = Color(0xFF2E7D32)) },
                    textStyle      = TextStyle(fontSize = 18.sp, color = Color(0xFF2E7D32)),
                    singleLine     = true,
                    modifier       = Modifier.fillMaxWidth(),
                    colors         = TextFieldDefaults.outlinedTextFieldColors(
                        focusedBorderColor   = Color(0xFF2E7D32),
                        unfocusedBorderColor = Color(0xFF2E7D32),
                        cursorColor          = Color(0xFF2E7D32)
                    )
                )

                Spacer(Modifier.height(32.dp))
            }
        }

        FloatingActionButton(
            onClick = {
                if (isFormValid) {
                    onSave(mascota.copy(
                        nombre = nombre,
                        edad = edad,
                        especie = especie,
                        estado = estado
                    ))
                }
            },
            shape          = CircleShape,
            modifier       = Modifier
                .offset(y = (-28).dp)
                .size(64.dp)
        ) {
            Icon(
                Icons.Filled.Check,
                contentDescription = "Guardar",
                tint = if (isFormValid) Color.White else Color.LightGray,
                modifier = Modifier.size(32.dp)
            )
        }
    }
}