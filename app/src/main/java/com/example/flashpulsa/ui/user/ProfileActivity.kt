package com.example.flashpulsa.ui.user

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.flashpulsa.ui.auth.LoginActivity

class ProfileActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ProfileScreen(
                onLogout = {
                    logoutUser()
                }
            )
        }
    }

    override fun onResume() {
        super.onResume()
        setContent {
            ProfileScreen(
                onLogout = {
                    logoutUser()
                }
            )
        }
    }

    private fun logoutUser() {
        val session = getSharedPreferences("user_session", Context.MODE_PRIVATE)
        session.edit().clear().apply()

        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
}

@Composable
fun ProfileScreen(
    onLogout: () -> Unit
) {
    val context = LocalContext.current

    // 1. Kita cukup gunakan session utama "user_session" agar datanya tidak terpecah saat ganti nama
    val session = context.getSharedPreferences("user_session", Context.MODE_PRIVATE)

    val currentUsername = session.getString("current_username", "") ?: ""
    val currentEmail = session.getString("current_email", "") ?: ""
    val currentPhone = session.getString("current_phone", "") ?: ""

    // 2. Gunakan LaunchedEffect untuk memaksa form membaca ulang data terbaru dari session tiap kali halaman dimuat
    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }

    LaunchedEffect(currentUsername, currentEmail, currentPhone) {
        username = currentUsername
        email = currentEmail
        phone = currentPhone
    }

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
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(40.dp))

            // FOTO PROFILE
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .background(Color.White, shape = CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "",
                    tint = Color(0xFF1E88E5),
                    modifier = Modifier.size(60.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Profile Saya",
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(24.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {
                    // USERNAME
                    OutlinedTextField(
                        value = username,
                        onValueChange = { username = it },
                        label = { Text("Username") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // EMAIL (Disabled / Tidak bisa diedit)
                    OutlinedTextField(
                        value = email,
                        onValueChange = {},
                        enabled = false,
                        label = { Text("Email") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // NOMOR HP
                    OutlinedTextField(
                        value = phone,
                        onValueChange = {
                            if (it.all { char -> char.isDigit() }) {
                                phone = it
                            }
                        },
                        label = { Text("Nomor HP") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    // BUTTON SIMPAN
                    Button(
                        onClick = {
                            if (username.isBlank()) {
                                Toast.makeText(context, "Username tidak boleh kosong!", Toast.LENGTH_SHORT).show()
                                return@Button
                            }

                            // Update langsung ke session utama "user_session"
                            session.edit()
                                .putString("current_username", username)
                                .putString("current_email", email)
                                .putString("current_phone", phone)
                                .apply()

                            // Menyimpan cadangan ke database lokal user lama untuk sinkronisasi (Opsional)
                            val backupPrefs = context.getSharedPreferences("user_$currentUsername", Context.MODE_PRIVATE)
                            backupPrefs.edit()
                                .putString("username", username)
                                .putString("phone", phone)
                                .apply()

                            Toast.makeText(context, "Profile berhasil disimpan!", Toast.LENGTH_SHORT).show()

                            // Kembali ke halaman utama (Home)
                            val intent = Intent(context, TopUpActivity::class.java)
                            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                            context.startActivity(intent)
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E88E5)),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = "Simpan",
                            color = Color.White
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // LOGOUT
                    OutlinedButton(
                        onClick = { onLogout() },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Logout")
                    }
                }
            }
        }
    }
}