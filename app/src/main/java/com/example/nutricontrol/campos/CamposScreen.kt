package com.example.nutricontrol.campos

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Edit
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import com.example.nutricontrol.R
import com.example.nutricontrol.dashboard.presentation.components.BottomNavigationBar
import com.example.nutricontrol.dashboard.presentation.components.TopBarNutriControl
import androidx.compose.foundation.clickable
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.ui.window.Dialog
import androidx.compose.material.icons.filled.Close
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.window.DialogProperties
import com.example.nutricontrol.campos.components.CardMascota
import com.example.nutricontrol.campos.components.EditMascotaForm


// --- NUEVO DATA CLASS PARA MASCOTAS ---
data class Mascota(
    val nombre: String,
    val edad: String,
    val especie: String,
    val estado: String
)

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun MascotasScreen(
    navController: NavHostController,
    onMiPerfilClick: () -> Unit,
    onLogoutClick: () -> Unit
) {
    var searchText by remember { mutableStateOf("") }

    // Lista de ejemplo de mascotas
    val mascotas = remember {
        mutableStateListOf(
            Mascota("Nina", "2", "Perro", "Disponible"),
            Mascota("Milo", "1", "Gato", "Adoptado"),
            Mascota("Toby", "3", "Perro", "Disponible")
        )
    }

    var editingMascota by remember { mutableStateOf<Mascota?>(null) }
    var editingIndex  by remember { mutableStateOf(-1) }
    var maxHeight by remember { mutableStateOf(0.dp) }

    // Calcula una altura aproximada para que todas las cartas coincidan
    LaunchedEffect(mascotas) {
        val tmp = mascotas.maxOf {
            it.nombre.length.dp +
            it.edad.length.dp +
            it.especie.length.dp +
            it.estado.length.dp
        }
        maxHeight = tmp
    }

    Scaffold(
        bottomBar = { BottomNavigationBar(navController) },
        floatingActionButton = {
            if (editingMascota == null) {
                FloatingActionButton(
                    onClick = {
                        editingIndex = -1
                        editingMascota = Mascota("", "", "", "")
                    },
                    containerColor = Color(0xFF2E7D32),
                    shape = CircleShape
                ) {
                    Icon(Icons.Filled.Add, contentDescription = "Añadir Mascota", tint = Color.White)
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(8.dp))

            TopBarNutriControl(
                searchText        = searchText,
                onSearchChange    = { searchText = it },
                onMiPerfilClick   = onMiPerfilClick,
                onCerrarSesionClick = onLogoutClick
            )

            Spacer(Modifier.height(24.dp))

            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment     = Alignment.CenterVertically
            ) {
                Text(
                    "Tus Mascotas",
                    fontSize   = 24.sp,
                    fontWeight = FontWeight.SemiBold,
                    color      = Color(0xFF2E7D32),
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                if (editingMascota != null) {
                    IconButton(
                        onClick = { editingMascota = null },
                        modifier = Modifier
                            .size(40.dp)
                            .background(Color(0xFF2E7D32), shape = CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = "Volver",
                            tint = Color.White
                        )
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            if (editingMascota != null) {
                if (editingIndex == -1) {
                    Text(
                        "Nueva Mascota:",
                        fontSize   = 22.sp,
                        fontWeight = FontWeight.SemiBold,
                        color      = Color(0xFF2E7D32),
                        modifier   = Modifier.fillMaxWidth().padding(start = 4.dp)
                    )
                    Spacer(Modifier.height(10.dp))
                }
                EditMascotaForm(
                    mascota = editingMascota!!,
                    onSave = { updated ->
                        if (editingIndex == -1) {
                            mascotas.add(updated)
                        } else {
                            mascotas[editingIndex] = updated
                        }
                        editingMascota = null
                    }
                )
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(
                        bottom = innerPadding.calculateBottomPadding()
                    )
                ) {
                    itemsIndexed(mascotas) { idx, mascota ->
                        CardMascota(
                            nombreMascota = mascota.nombre,
                            edad          = mascota.edad,
                            especie       = mascota.especie,
                            estado        = mascota.estado,
                            onEdit        = {
                                editingIndex = idx
                                editingMascota = mascota
                            },
                            modifier = Modifier
                                .padding(8.dp)
                                .fillMaxWidth()
                                .heightIn(min = maxHeight)
                        )
                    }
                }
            }
        }
    }
}