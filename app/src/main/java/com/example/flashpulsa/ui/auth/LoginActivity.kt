package com.example.flashpulsa.ui.auth

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.flashpulsa.ui.admin.AdminActivity // Perubahan: Diarahkan ke AdminActivity utama yang real-time
import com.example.flashpulsa.ui.user.TopUpActivity

class LoginActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                LoginScreen(
                    onRegister = {
                        startActivity(
                            Intent(this, RegisterActivity::class.java)
                        )
                    }
                )
            }
        }
    }
}

@Composable
fun LoginScreen(
    onRegister: () -> Unit
) {
    val context = LocalContext.current
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFF4A90E2),
                        Color(0xFF1E88E5)
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "FlashPulsa",
                color = Color.White,
                fontSize = 34.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Silahkan login terlebih dahulu",
                color = Color.White
            )

            Spacer(modifier = Modifier.height(28.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {
                    Text(
                        text = "Login Aplikasi",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    OutlinedTextField(
                        value = username,
                        onValueChange = { username = it },
                        label = { Text("Username") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = { Text("Password") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        trailingIcon = {
                            IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                Icon(
                                    imageVector = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                                    contentDescription = ""
                                )
                            }
                        }
                    )

                    Spacer(modifier = Modifier.height(22.dp))

                    // TOMBOL LOGIN USER
                    Button(
                        onClick = {
                            val cleanUsername = username.trim().lowercase()
                            val cleanPassword = password.trim()

                            if (cleanUsername.isBlank() || cleanPassword.isBlank()) {
                                Toast.makeText(context, "Isi username dan password!", Toast.LENGTH_SHORT).show()
                                return@Button
                            }

                            val prefs = context.getSharedPreferences("user_$cleanUsername", Context.MODE_PRIVATE)
                            val savedUsername = prefs.getString("username", null)
                            val savedPassword = prefs.getString("password", null)
                            val savedEmail = prefs.getString("email", "") ?: ""
                            val savedPhone = prefs.getString("phone", "") ?: ""

                            if (savedUsername == null || savedPassword == null) {
                                Toast.makeText(context, "Akun belum terdaftar!", Toast.LENGTH_SHORT).show()
                            } else if (cleanUsername == savedUsername.trim().lowercase() && cleanPassword == savedPassword) {

                                val sessionPrefs = context.getSharedPreferences("user_session", Context.MODE_PRIVATE)
                                sessionPrefs.edit()
                                    .putString("current_username", savedUsername)
                                    .putString("current_email", savedEmail)
                                    .putString("current_phone", savedPhone)
                                    .apply()

                                Toast.makeText(context, "Login User Berhasil!", Toast.LENGTH_SHORT).show()

                                val intent = Intent(context, TopUpActivity::class.java)
                                context.startActivity(intent)
                                (context as? ComponentActivity)?.finish()

                            } else {
                                Toast.makeText(context, "Password salah!", Toast.LENGTH_SHORT).show()
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(55.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E88E5))
                    ) {
                        Text("Login User")
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // TOMBOL LOGIN ADMIN (FIXED: Mengarah ke AdminActivity yang membaca DummyData)
                    OutlinedButton(
                        onClick = {
                            val cleanUsername = username.trim().lowercase()
                            val cleanPassword = password.trim()

                            val adminUsername = "admin"
                            val adminPassword = "admin123"

                            if (cleanUsername == adminUsername && cleanPassword == adminPassword) {
                                Toast.makeText(context, "Login Admin Berhasil!", Toast.LENGTH_SHORT).show()

                                // DIUBAH KE ADMINACTIVITY UTAMA
                                val intent = Intent(context, AdminActivity::class.java)
                                context.startActivity(intent)
                                (context as? ComponentActivity)?.finish()
                            } else {
                                Toast.makeText(context, "Akun admin salah! Periksa kembali.", Toast.LENGTH_SHORT).show()
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(55.dp),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text("Login Admin")
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    TextButton(
                        onClick = onRegister,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(text = "Belum punya akun? Register")
                    }
                }
            }
        }
    }
}