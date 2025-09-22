package com.example.nutricontrol.dashboard.presentation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.nutricontrol.dashboard.presentation.components.*
import com.example.nutricontrol.iam.presentation.sign_in.TokenManager
import kotlin.random.Random

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun DashboardScreen(
    navController: NavHostController,
    userName: String = "Hernan Morales",
    onMiPerfilClick: () -> Unit,
    onCerrarSesionClick: () -> Unit
) {
    var searchText by remember { mutableStateOf("") }
    val animTrigger = remember { mutableStateOf(false) }

    val context = LocalContext.current
    val tokenManager = remember { TokenManager(context) }
    var storedUsername by remember { mutableStateOf(userName) }

    // Lista aleatoria para gráfico de agua ahorrada
    var randomWaterData by remember { mutableStateOf(listOf<Int>()) }

    LaunchedEffect(Unit) {
        animTrigger.value = false
        animTrigger.value = true

        val loadedUsername = tokenManager.getUsername()
        if (!loadedUsername.isNullOrBlank()) {
            storedUsername = loadedUsername
        }

        // Generar 7 valores aleatorios entre 1 y 10
        randomWaterData = List(7) { Random.nextInt(1, 11) }
    }

    Scaffold(
        bottomBar = { BottomNavigationBar(navController = navController) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                Spacer(modifier = Modifier.height(8.dp))

                TopBarNutriControl(
                    searchText,
                    onSearchChange = { searchText = it },
                    onMiPerfilClick = onMiPerfilClick,
                    onCerrarSesionClick = {
                        navController.navigate("sign_in") {
                            popUpTo("sign_in") { inclusive = true }
                        }
                    }
                )

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Bienvenido a Huellitas Conectadas,",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF2E7D32),
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                Text(
                    text = storedUsername,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFFFB300),
                    modifier = Modifier.padding(horizontal = 16.dp)
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Carrusel de banners de campañas (solo color y texto, sin imagen)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp)
                        .background(Color(0xFFFFF8E1), shape = androidx.compose.foundation.shape.RoundedCornerShape(18.dp))
                        .padding(0.dp)
                ) {
                    Text(
                        text = "¡Adopta un amigo este mes!",
                        color = Color(0xFF2E7D32),
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                Spacer(modifier = Modifier.height(18.dp))

                // Mascotas destacadas (solo nombres, sin imagen)
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFE8F5E9), shape = androidx.compose.foundation.shape.RoundedCornerShape(18.dp))
                        .padding(12.dp)
                ) {
                    Text(
                        text = "🐾 Mascotas destacadas",
                        color = Color(0xFF2E7D32),
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                        Text("Nina", color = Color(0xFF2E7D32), fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                        Text("Milo", color = Color(0xFF2E7D32), fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                        Text("Toby", color = Color(0xFF2E7D32), fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                // Historias recientes de adopciones exitosas (solo texto, sin imagen)
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFFFF3E0), shape = androidx.compose.foundation.shape.RoundedCornerShape(18.dp))
                        .padding(14.dp)
                ) {
                    Text(
                        text = "✨ Historias recientes de adopciones exitosas",
                        color = Color(0xFFFFB300),
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        "Nina fue adoptada por una familia amorosa. Milo encontró un hogar con niños. Toby ahora vive feliz en el campo.",
                        color = Color(0xFF2E7D32),
                        fontSize = 15.sp,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }

                Spacer(modifier = Modifier.height(28.dp))
            }
        }
    }
}
