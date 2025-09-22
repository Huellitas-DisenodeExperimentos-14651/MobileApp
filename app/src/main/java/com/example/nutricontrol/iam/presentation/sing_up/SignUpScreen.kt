package com.example.nutricontrol.iam.presentation.sing_up

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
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
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.nutricontrol.R
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.Response

// ---------- Modelos ----------

data class RegisterRequest(
    val username: String,
    val dniOrRuc: String,
    val role: String = "Farmer",
    val emailAddress: String,
    val phone: String,
    val passwordHashed: String,
    val confirmPassword: String
)

data class RegisterResponse(val id: Int)

// ---------- API ----------

interface UserApiService {
    @POST("api/v1/User/register")
    suspend fun register(@Body request: RegisterRequest): Response<RegisterResponse>
}

val retrofit = Retrofit.Builder()
    .baseUrl("https://nutricontrolapifilesadministration-bvf4bbbpgpb5h5dw.brazilsouth-01.azurewebsites.net/")
    .addConverterFactory(GsonConverterFactory.create())
    .build()

val userApi = retrofit.create(UserApiService::class.java)

// ---------- UI ----------

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignUpScreen(navController: NavHostController) {
    var username by remember { mutableStateOf("") }
    var dni by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }

    val context = LocalContext.current

    Column(modifier = Modifier
        .fillMaxSize()
        .background(Color.White)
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
                "¡Únete y ayuda a una mascota a encontrar hogar!",
                color = Color(0xFF2E7D32),
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "Regístrate",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2E7D32)
            )

            Spacer(modifier = Modifier.height(24.dp))

            OutlinedTextField(
                value = username,
                onValueChange = { username = it },
                placeholder = { Text("Nombre de usuario", color = Color(0xFFBDB76B)) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = Color(0xFF2E7D32),
                    focusedBorderColor = Color(0xFF2E7D32)
                )
            )
            OutlinedTextField(
                value = dni,
                onValueChange = { dni = it },
                placeholder = { Text("DNI o RUC", color = Color(0xFFBDB76B)) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = Color(0xFF2E7D32),
                    focusedBorderColor = Color(0xFF2E7D32)
                )
            )
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                placeholder = { Text("Correo electrónico", color = Color(0xFFBDB76B)) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = Color(0xFF2E7D32),
                    focusedBorderColor = Color(0xFF2E7D32)
                )
            )
            OutlinedTextField(
                value = phone,
                onValueChange = { phone = it },
                placeholder = { Text("Teléfono", color = Color(0xFFBDB76B)) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = Color(0xFF2E7D32),
                    focusedBorderColor = Color(0xFF2E7D32)
                )
            )
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                placeholder = { Text("Contraseña", color = Color(0xFFBDB76B)) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = Color(0xFF2E7D32),
                    focusedBorderColor = Color(0xFF2E7D32)
                ),
                visualTransformation = PasswordVisualTransformation()
            )
            OutlinedTextField(
                value = confirmPassword,
                onValueChange = { confirmPassword = it },
                placeholder = { Text("Confirmar contraseña", color = Color(0xFFBDB76B)) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = Color(0xFF2E7D32),
                    focusedBorderColor = Color(0xFF2E7D32)
                ),
                visualTransformation = PasswordVisualTransformation()
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    if (username.length !in 2..50) {
                        message = "El nombre debe tener entre 2 y 50 caracteres."
                        return@Button
                    }
                    if (!dni.matches(Regex("^\\d{8,11}$"))) {
                        message = "DNI/RUC debe tener entre 8 y 11 dígitos."
                        return@Button
                    }
                    if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                        message = "Correo electrónico inválido."
                        return@Button
                    }
                    if (!phone.matches(Regex("^\\d{9,12}$"))) {
                        message = "Teléfono debe tener entre 9 y 12 dígitos."
                        return@Button
                    }
                    if (password.length !in 8..25 || !password.matches(Regex("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^\\da-zA-Z]).{8,255}$"))) {
                        message = "La contraseña debe tener mayúscula, minúscula, número y símbolo."
                        return@Button
                    }
                    if (password != confirmPassword) {
                        message = "Las contraseñas no coinciden."
                        return@Button
                    }
                    isLoading = true
                    message = ""
                    // Simulación de registro local
                    // Usar CoroutineScope para actualizar el estado después de un pequeño retardo
                    CoroutineScope(Dispatchers.Main).launch {
                        kotlinx.coroutines.delay(800)
                        isLoading = false
                        message = "Registro exitoso. ¡Ahora inicia sesión!"
                    }
                },
                enabled = !isLoading,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFB300))
            ) {
                Text("Registrarse", color = Color.White, fontSize = 18.sp)
            }

            if (message.isNotEmpty()) {
                val isSuccess = message.contains("exitoso", ignoreCase = true)
                Text(
                    message,
                    color = if (isSuccess) Color(0xFF2E7D32) else Color.Red,
                    modifier = Modifier.padding(16.dp)
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            Button(
                onClick = { navController.popBackStack("sign_in", false) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32))
            ) {
                Text("¿Tienes una cuenta? Inicia sesión", color = Color.White, fontSize = 16.sp)
            }
        }
    }
}
