package com.example.flashpulsa.ui.user

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.flashpulsa.R

class TopUpActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TopUpScreen(
                onHome = {
                    // Berada di halaman utama
                },
                onHistory = {
                    startActivity(Intent(this, HistoryActivity::class.java))
                },
                onProfile = {
                    startActivity(Intent(this, ProfileActivity::class.java))
                }
            )
        }
    }
}

@Composable
fun TopUpScreen(
    onHome: () -> Unit,
    onHistory: () -> Unit,
    onProfile: () -> Unit
) {
    val context = LocalContext.current
    val session = remember { context.getSharedPreferences("user_session", Context.MODE_PRIVATE) }
    val username = session.getString("current_username", "Pengguna") ?: "Pengguna"

    var phone by remember { mutableStateOf("") }
    var selectedNominal by remember { mutableStateOf("10000") }
    var selectedOperator by remember { mutableStateOf("Telkomsel") }

    val nominalList = listOf("5000", "10000", "20000", "25000", "50000")
    val operators = listOf(
        Pair("Telkomsel", R.drawable.telkomsel),
        Pair("Indosat", R.drawable.indosat),
        Pair("XL", R.drawable.xl),
        Pair("Tri", R.drawable.tri),
        Pair("Smartfren", R.drawable.smartfren)
    )

    Scaffold(
        bottomBar = {
            BottomNavBar(
                onHome = onHome,
                onHistory = onHistory,
                onProfile = onProfile
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            Text(text = "Hai, Selamat datang! 👋", fontSize = 16.sp)
            Text(text = username, fontSize = 26.sp, fontWeight = FontWeight.Bold)

            Spacer(modifier = Modifier.height(20.dp))

            // BANNER
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp),
                shape = RoundedCornerShape(24.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            brush = Brush.horizontalGradient(
                                listOf(Color(0xFF4A90E2), Color(0xFF1E88E5))
                            )
                        )
                        .padding(20.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxSize(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(text = "FlashPulsa", color = Color.White, fontSize = 18.sp)
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "Top Up Cepat\n& Praktis ⚡",
                                color = Color.White,
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Image(
                            painter = painterResource(id = R.drawable.wallet),
                            contentDescription = "",
                            modifier = Modifier.size(90.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // INPUT NOMOR HP
            OutlinedTextField(
                value = phone,
                onValueChange = {
                    if (it.all { char -> char.isDigit() }) {
                        phone = it
                    }
                },
                label = { Text("Nomor HP") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(text = "Pilih Operator", fontWeight = FontWeight.SemiBold, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(12.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                operators.forEach { (name, logo) ->
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .height(85.dp)
                            .clickable { selectedOperator = name },
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (selectedOperator == name) Color(0xFFE3F2FD) else Color.White
                        )
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Image(
                                painter = painterResource(id = logo),
                                contentDescription = "",
                                modifier = Modifier.size(30.dp)
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(text = name, fontSize = 11.sp)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(text = "Pilih Nominal", fontWeight = FontWeight.SemiBold, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(12.dp))

            Column {
                nominalList.chunked(3).forEach { row ->
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        row.forEach { nominal ->
                            Card(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(65.dp)
                                    .clickable { selectedNominal = nominal },
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = if (selectedNominal == nominal) Color(0xFF1E88E5) else Color.White
                                )
                            ) {
                                Box(
                                    modifier = Modifier.fillMaxSize(),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "Rp $nominal",
                                        color = if (selectedNominal == nominal) Color.White else Color.Black,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            Button(
                onClick = {
                    if (phone.isBlank()) {
                        Toast.makeText(context, "Isi nomor dulu!", Toast.LENGTH_SHORT).show()
                    } else {
                        // Membawa data transaksi ke halaman PaymentActivity
                        val intent = Intent(context, PaymentActivity::class.java)
                        intent.putExtra("phone", phone)
                        intent.putExtra("nominal", selectedNominal)
                        intent.putExtra("operator", selectedOperator)
                        context.startActivity(intent)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp),
                shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E88E5))
            ) {
                Text(text = "Beli Sekarang", fontSize = 16.sp, color = Color.White)
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun BottomNavBar(
    onHome: () -> Unit,
    onHistory: () -> Unit,
    onProfile: () -> Unit
) {
    NavigationBar(containerColor = Color.White) {
        NavigationBarItem(
            selected = true,
            onClick = { onHome() },
            icon = { Icon(Icons.Default.Home, contentDescription = "") },
            label = { Text("Home") }
        )
        NavigationBarItem(
            selected = false,
            onClick = { onHistory() },
            icon = { Icon(Icons.Default.DateRange, contentDescription = "") },
            label = { Text("Riwayat") }
        )
        NavigationBarItem(
            selected = false,
            onClick = { onProfile() },
            icon = { Icon(Icons.Default.Person, contentDescription = "") },
            label = { Text("Profile") }
        )
    }
}