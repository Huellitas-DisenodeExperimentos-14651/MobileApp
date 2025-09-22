package com.example.nutricontrol.analysis.presentation

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

import com.example.nutricontrol.dashboard.presentation.components.BottomNavigationBar
import com.example.nutricontrol.dashboard.presentation.components.TopBarNutriControl
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Path
import okhttp3.OkHttpClient
import androidx.datastore.preferences.core.stringPreferencesKey
import com.example.nutricontrol.analisis.RefugioCercanoCard
import com.example.nutricontrol.dataStore

val jwtTokenKey = stringPreferencesKey("jwt_token")
val usernameKey = stringPreferencesKey("username")

suspend fun getJwtToken(context: android.content.Context): String? {
    return context.dataStore.data.first()[jwtTokenKey]
}

suspend fun getUsername(context: android.content.Context): String? {
    return context.dataStore.data.first()[usernameKey]
}

// ==== Modelos ====

data class Sensor(
    val id: Int,
    val type: String,
    val unitOfMeasurement: String,
    val status: String
)

data class SensorReading(
    val timestamp: String,
    val value: Double
)

// ==== API ====

interface SensorApiService {
    @GET("api/Device/sensors/by-user/{username}")
    suspend fun getSensorsByUser(
        @Path("username") username: String,
        @Header("Authorization") authHeader: String
    ): List<Sensor>

    @GET("api/Device/sensors/{sensorId}/readings")
    suspend fun getSensorReadings(
        @Path("sensorId") sensorId: Int,
        @Header("Authorization") authHeader: String
    ): List<SensorReading>
}

fun provideSensorApiService(): SensorApiService {
    val client = OkHttpClient.Builder().build()
    val retrofit = Retrofit.Builder()
        .baseUrl("https://nutricontrolapifilesadministration-bvf4bbbpgpb5h5dw.brazilsouth-01.azurewebsites.net/")
        .client(client)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
    return retrofit.create(SensorApiService::class.java)
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun RefugiosCercanosScreen(
    navController: NavHostController,
    onMiPerfilClick: () -> Unit = {},
    onLogoutClick: () -> Unit = {}
) {
    var searchText by remember { mutableStateOf("") }
    val refugios = remember {
        listOf(
            Refugio(
                nombre = "Refugio Patitas Felices",
                direccion = "Av. Los Pinos 123, Lima",
                telefono = "987654321",
                horario = "Lun-Dom 9am-6pm",
                servicios = listOf("Adopción", "Vacunación", "Cuidado temporal")
            ),
            Refugio(
                nombre = "Hogar Animal Perú",
                direccion = "Calle Las Flores 456, Surco",
                telefono = "912345678",
                horario = "Lun-Sab 10am-5pm",
                servicios = listOf("Adopción", "Esterilización", "Charlas educativas")
            ),
            Refugio(
                nombre = "Rescate Canino Lima",
                direccion = "Jr. Mascotas 789, Miraflores",
                telefono = "934567890",
                horario = "Lun-Vie 8am-4pm",
                servicios = listOf("Adopción", "Rescate", "Albergue")
            )
        )
    }
    val refugiosFiltrados = refugios.filter {
        it.nombre.contains(searchText, ignoreCase = true) ||
        it.direccion.contains(searchText, ignoreCase = true)
    }

    Scaffold(
        bottomBar = { BottomNavigationBar(navController = navController) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .fillMaxSize()
        ) {
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                Spacer(modifier = Modifier.height(8.dp))

                TopBarNutriControl(
                    searchText = searchText,
                    onSearchChange = { searchText = it },
                    onMiPerfilClick = onMiPerfilClick,
                    onCerrarSesionClick = onLogoutClick
                )

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Refugios cercanos",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF2E7D32),
                    modifier = Modifier.padding(horizontal = 16.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                refugiosFiltrados.forEach { refugio ->
                    RefugioCercanoCard(
                        nombre = refugio.nombre,
                        direccion = refugio.direccion,
                        telefono = refugio.telefono,
                        horario = refugio.horario,
                        servicios = refugio.servicios,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                    )
                }

                if (refugiosFiltrados.isEmpty()) {
                    Text(
                        text = "No se encontraron refugios con ese criterio.",
                        color = Color.Gray,
                        fontSize = 16.sp,
                        modifier = Modifier.padding(24.dp)
                    )
                }

                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

// Modelo de datos para refugio
 data class Refugio(
    val nombre: String,
    val direccion: String,
    val telefono: String,
    val horario: String,
    val servicios: List<String>
)
