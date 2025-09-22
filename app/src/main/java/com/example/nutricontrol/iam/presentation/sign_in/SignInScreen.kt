package com.example.nutricontrol.iam.presentation.sign_in

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.ClickableText
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.nutricontrol.R
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import androidx.datastore.preferences.core.*
import com.example.nutricontrol.dataStore

/* ------------------ TOKEN MANAGER ------------------ */

class TokenManager(private val context: Context) {
    companion object {
        val TOKEN_KEY = stringPreferencesKey("jwt_token")
        val USERNAME_KEY = stringPreferencesKey("username")
    }

    suspend fun saveToken(token: String) {
        context.dataStore.edit { preferences ->
            preferences[TOKEN_KEY] = token
        }
        println("🟢 Token guardado: $token")
    }

    suspend fun saveUsername(username: String) {
        context.dataStore.edit { preferences ->
            preferences[USERNAME_KEY] = username
        }
        println("🟢 Username guardado: $username")
    }

    suspend fun getToken(): String? {
        return context.dataStore.data.map { it[TOKEN_KEY] }.first()
    }

    suspend fun getUsername(): String? {
        return context.dataStore.data.map { it[USERNAME_KEY] }.first()
    }

    suspend fun clearAll() {
        context.dataStore.edit {
            it.remove(TOKEN_KEY)
            it.remove(USERNAME_KEY)
        }
    }
}

/* ------------------ UI ------------------ */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignInScreen(navController: NavHostController) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    val context = LocalContext.current
    val tokenManager = remember { TokenManager(context) }

    Column(modifier = Modifier
        .fillMaxSize()
        .background(Color.White) // Fondo blanco total
    ) {
        Box(
            modifier = Modifier
                .height(260.dp)
                .fillMaxWidth()
                .background(Color.White)
        ) {
            Image(
                painter = painterResource(id = R.drawable.logo_nutricontrol),
                contentDescription = "Logo",
                modifier = Modifier
                    .align(Alignment.Center)
                    .size(180.dp)
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "¡Encuentra a tu nuevo mejor amigo!",
                color = Color(0xFF2E7D32), // Verde principal
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "Inicia sesión",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2E7D32) // Verde principal
            )

            Spacer(modifier = Modifier.height(24.dp))

            OutlinedTextField(
                value = username,
                onValueChange = { username = it },
                placeholder = { Text("Nombre de usuario", color = Color(0xFFBDB76B)) }, // Amarillo suave para placeholder
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = Color(0xFF2E7D32),
                    focusedBorderColor = Color(0xFF2E7D32)
                )
            )

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                placeholder = { Text("Contraseña", color = Color(0xFFBDB76B)) }, // Amarillo suave para placeholder
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = Color(0xFF2E7D32),
                    focusedBorderColor = Color(0xFF2E7D32)
                )
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    CoroutineScope(Dispatchers.IO).launch {
                        if (username == "admin" && password == "admin") {
                            val fakeToken = "token_local_simulado"
                            tokenManager.saveToken(fakeToken)
                            tokenManager.saveUsername(username)
                            withContext(Dispatchers.Main) {
                                Toast.makeText(context, "Inicio de sesión exitoso", Toast.LENGTH_SHORT).show()
                                navController.navigate("dashboard") {
                                    popUpTo("sign_in") { inclusive = true }
                                }
                            }
                        } else {
                            withContext(Dispatchers.Main) {
                                message = "Credenciales incorrectas"
                            }
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32)), // Verde principal
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Iniciar sesión", color = Color.White, fontSize = 18.sp)
            }

            if (message.isNotEmpty()) {
                Text(message, color = Color.Red, modifier = Modifier.padding(16.dp))
            }

            Spacer(modifier = Modifier.height(18.dp))

            Button(
                onClick = { navController.navigate("sign_up") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFB300)), // Amarillo medio-anaranjado
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Regístrate", color = Color.White, fontSize = 16.sp)
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "¿No tienes una cuenta?",
                color = Color(0xFF8D6E63), // Marrón claro para suavidad
                fontSize = 14.sp,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}
