package com.example.flashpulsa.ui.user

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.flashpulsa.R
import com.example.flashpulsa.data.DummyData
import com.example.flashpulsa.data.PaymentData
import com.example.flashpulsa.data.TransaksiBaru
import kotlinx.coroutines.delay

class PaymentActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val phone = intent.getStringExtra("phone") ?: ""
        val nominal = intent.getStringExtra("nominal") ?: "0"
        val operator = intent.getStringExtra("operator") ?: ""

        setContent {
            MaterialTheme {
                PaymentScreen(
                    phone = phone,
                    nominal = nominal,
                    operator = operator,
                    onBack = { finish() },
                    onSuccess = {
                        val intent = Intent(this, PaymentSuccessActivity::class.java).apply {
                            putExtra("phone", phone)
                            putExtra("nominal", nominal)
                            putExtra("operator", operator)
                        }
                        startActivity(intent)
                        finish()
                    }
                )
            }
        }
    }
}

@Composable
fun PaymentScreen(
    phone: String,
    nominal: String,
    operator: String,
    onBack: () -> Unit,
    onSuccess: () -> Unit
) {
    var isWaiting by remember { mutableStateOf(false) }

    LaunchedEffect(isWaiting) {
        while (isWaiting) {
            delay(1000)
            if (PaymentData.status == "approved") {
                isWaiting = false
                val index = DummyData.transactionList.indexOfLast { it.phone == phone }
                if (index != -1) {
                    DummyData.transactionList[index] = TransaksiBaru(
                        phone = phone,
                        operator = operator,
                        nominal = nominal,
                        tanggal = DummyData.transactionList[index].tanggal,
                        status = "Approved"
                    )
                }
                onSuccess()
                break
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(Color(0xFFF5F7FF))
    ) {
        // HEADER
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
                .background(
                    brush = Brush.verticalGradient(listOf(Color(0xFF4A90E2), Color(0xFF1E88E5))),
                    shape = RoundedCornerShape(bottomStart = 30.dp, bottomEnd = 30.dp)
                )
                .padding(20.dp)
        ) {
            Column {
                IconButton(onClick = onBack) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Kembali", tint = Color.White)
                }
                Spacer(modifier = Modifier.height(10.dp))
                Text(text = "Pembayaran", color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = "Selesaikan pembayaran top up kamu", color = Color.White.copy(alpha = 0.9f), fontSize = 15.sp)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // CARD DETAIL
        Card(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
            shape = RoundedCornerShape(24.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        ) {
            Column(modifier = Modifier.fillMaxWidth().padding(20.dp)) {
                Text(text = "Detail Transaksi", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(24.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.PhoneAndroid, contentDescription = null, tint = Color(0xFF1E88E5))
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(text = "Nomor HP", color = Color.Gray, fontSize = 13.sp)
                        Text(text = phone, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                    }
                }
                Spacer(modifier = Modifier.height(20.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.CreditCard, contentDescription = null, tint = Color(0xFF1E88E5))
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(text = "Operator", color = Color.Gray, fontSize = 13.sp)
                        Text(text = operator, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                    }
                }
                Spacer(modifier = Modifier.height(20.dp))
                HorizontalDivider()
                Spacer(modifier = Modifier.height(20.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(text = "Total Pembayaran", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                    Text(text = "Rp $nominal", fontSize = 20.sp, color = Color(0xFF1E88E5), fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
        Text(text = "Metode Pembayaran", modifier = Modifier.padding(horizontal = 20.dp), fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(14.dp))

        // CARD QRIS
        Card(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp), shape = RoundedCornerShape(20.dp)) {
            Column(modifier = Modifier.fillMaxWidth().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = "QRIS", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Spacer(modifier = Modifier.height(10.dp))
                Text(text = "Scan QR di bawah ini", color = Color.Gray)
                Spacer(modifier = Modifier.height(20.dp))
                Image(painter = painterResource(id = R.drawable.qris), contentDescription = "QRIS Code", modifier = Modifier.size(220.dp), contentScale = ContentScale.Crop)
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        if (isWaiting) {
            Card(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3CD))
            ) {
                Column(modifier = Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    CircularProgressIndicator(color = Color(0xFF856404))
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(text = "Menunggu Persetujuan Admin...", fontWeight = FontWeight.Bold, color = Color(0xFF856404))
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = "Silakan tunggu admin memverifikasi pembayaran kamu", color = Color.DarkGray)
                }
            }
            Spacer(modifier = Modifier.height(30.dp))
        }

        Button(
            onClick = {
                PaymentData.phone = phone
                PaymentData.nominal = nominal
                PaymentData.operator = operator
                PaymentData.status = "pending"

                // PERBAIKAN: Mengubah format format tanggal menjadi "dd-MM-yyyy" agar sinkron dengan Filter Kalender Admin
                val tanggalSekarang = java.text.SimpleDateFormat(
                    "dd-MM-yyyy",
                    java.util.Locale.getDefault()
                ).format(java.util.Date())

                DummyData.transactionList.add(
                    TransaksiBaru(
                        phone = phone,
                        operator = operator,
                        nominal = nominal,
                        tanggal = tanggalSekarang,
                        status = "Pending"
                    )
                )
                isWaiting = true
            },
            enabled = !isWaiting,
            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp).height(58.dp),
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E88E5))
        ) {
            Text(text = if (isWaiting) "Menunggu Admin..." else "Saya Sudah Bayar", fontSize = 16.sp)
        }
        Spacer(modifier = Modifier.height(30.dp))
    }
}