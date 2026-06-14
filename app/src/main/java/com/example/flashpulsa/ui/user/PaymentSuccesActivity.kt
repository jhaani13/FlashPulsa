package com.example.flashpulsa.ui.user

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class PaymentSuccessActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val phone = intent.getStringExtra("phone") ?: ""
        val nominal = intent.getStringExtra("nominal") ?: "0"
        val operator = intent.getStringExtra("operator") ?: ""

        // SIMPAN RIWAYAT
        val prefs = getSharedPreferences(
            "transaction_history",
            Context.MODE_PRIVATE
        )

        val oldHistory = prefs.getStringSet(
            "histories",
            mutableSetOf()
        ) ?: mutableSetOf()

        val newHistory = oldHistory.toMutableSet()

        newHistory.add(
            "$operator|$phone|Rp $nominal|Berhasil"
        )

        prefs.edit()
            .putStringSet("histories", newHistory)
            .apply()

        setContent {

            PaymentSuccessScreen(

                nominal = nominal,

                onBackHome = {

                    startActivity(
                        Intent(
                            this,
                            TopUpActivity::class.java
                        )
                    )

                    finish()
                }
            )
        }
    }
}

@Composable
fun PaymentSuccessScreen(
    nominal: String,
    onBackHome: () -> Unit
) {

    Box(

        modifier = Modifier
            .fillMaxSize()
            .background(

                brush = Brush.verticalGradient(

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

            horizontalAlignment =
                Alignment.CenterHorizontally,

            verticalArrangement =
                Arrangement.Center

        ) {

            Box(

                modifier = Modifier
                    .size(120.dp)
                    .background(
                        Color.White,
                        shape = CircleShape
                    ),

                contentAlignment = Alignment.Center

            ) {

                Icon(

                    Icons.Default.CheckCircle,

                    contentDescription = "",

                    tint = Color(0xFF1E88E5),

                    modifier = Modifier.size(80.dp)
                )
            }

            Spacer(modifier = Modifier.height(30.dp))

            Text(

                text = "Pembayaran Berhasil!",

                color = Color.White,

                fontSize = 30.sp,

                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(

                text = "Pulsa berhasil dibeli",

                color = Color.White.copy(alpha = 0.9f),

                fontSize = 16.sp
            )

            Spacer(modifier = Modifier.height(30.dp))

            Card(

                modifier = Modifier.fillMaxWidth(),

                shape = RoundedCornerShape(24.dp),

                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )

            ) {

                Column(

                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp)

                ) {

                    Text(

                        text = "Detail Pembayaran",

                        fontSize = 20.sp,

                        fontWeight = FontWeight.Bold,

                        color = Color(0xFF1E88E5)
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Row(

                        modifier = Modifier.fillMaxWidth(),

                        horizontalArrangement =
                            Arrangement.SpaceBetween

                    ) {

                        Text("Metode")

                        Text(
                            "QRIS",
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Row(

                        modifier = Modifier.fillMaxWidth(),

                        horizontalArrangement =
                            Arrangement.SpaceBetween

                    ) {

                        Text("Total")

                        Text(
                            "Rp $nominal",
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Row(

                        modifier = Modifier.fillMaxWidth(),

                        horizontalArrangement =
                            Arrangement.SpaceBetween

                    ) {

                        Text("Status")

                        Text(
                            "Berhasil",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            Button(

                onClick = {
                    onBackHome()
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp),

                shape = RoundedCornerShape(20.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White
                )

            ) {

                Icon(
                    Icons.Default.Home,
                    contentDescription = "",
                    tint = Color(0xFF1E88E5)
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(

                    text = "Kembali ke Beranda",

                    color = Color(0xFF1E88E5),

                    fontWeight = FontWeight.Bold,

                    fontSize = 16.sp
                )
            }
        }
    }
}