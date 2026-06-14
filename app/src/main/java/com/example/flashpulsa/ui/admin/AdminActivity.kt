package com.example.flashpulsa.ui.admin

import android.app.DatePickerDialog
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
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
import com.example.flashpulsa.data.DummyData
import com.example.flashpulsa.data.PaymentData
import com.example.flashpulsa.ui.auth.LoginActivity
import java.util.*

class AdminActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                AdminScreen(
                    onLogout = {
                        startActivity(Intent(this, LoginActivity::class.java))
                        finish()
                    }
                )
            }
        }
    }
}

@Composable
fun AdminScreen(onLogout: () -> Unit) {
    val context = LocalContext.current

    // SINKRONISASI: Mengambil list transaksi dari DummyData
    val transactionList = DummyData.transactionList

    // Otomatis mencari transaksi paling terakhir yang statusnya masih "Pending"
    val pendingTransaction = transactionList.lastOrNull { it.status.equals("Pending", ignoreCase = true) }

    // STATE KALENDER: Menyimpan tanggal yang dipilih oleh admin (Format ex: "15-05-2026" atau "15")
    // Kita buat default-nya kosong "" agar di awal menampilkan semua data laporan
    var selectedDateFilter by remember { mutableStateOf("") }

    // Setup Calendar Instance untuk mengambil tanggal hari ini sebagai default pop-up
    val calendar = Calendar.getInstance()
    val year = calendar.get(Calendar.YEAR)
    val month = calendar.get(Calendar.MONTH)
    val day = calendar.get(Calendar.DAY_OF_MONTH)

    // Dialog Kalender HP Bawaan
    val datePickerDialog = DatePickerDialog(
        context,
        { _, selectedYear, selectedMonth, selectedDayOfMonth ->
            // Mengubah format hasil pilih menjadi string. Kita sesuaikan dengan format inputan usermu.
            // Contoh jika formatnya "DD-MM-YYYY":
            val formattedDay = if (selectedDayOfMonth < 10) "0$selectedDayOfMonth" else "$selectedDayOfMonth"
            val formattedMonth = if (selectedMonth + 1 < 10) "0${selectedMonth + 1}" else "${selectedMonth + 1}"

            // Set filter berdasarkan tanggal yang dipilih (Misal: "15-05-2026")
            // Jika format tanggal di aplikasi kamu hanya angka hari (misal "15"), ganti kode bawah jadi: selectedDayOfMonth.toString()
            selectedDateFilter = "$formattedDay-$formattedMonth-$selectedYear"
        },
        year, month, day
    )

    // LOGIKA FILTER: Saring laporan transaksi berdasarkan tanggal yang dipilih admin
    val filteredTransactions = if (selectedDateFilter.isEmpty()) {
        transactionList // Kalau kosong, tampilkan semua
    } else {
        transactionList.filter { transaksi ->
            // Mencocokkan apakah tanggal transaksi mengandung tanggal yang dipilih admin
            transaksi.tanggal.contains(selectedDateFilter, ignoreCase = true)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F7FF))
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        Text(
            text = "Halaman Admin",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1E88E5)
        )

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = onLogout,
            colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
            shape = RoundedCornerShape(10.dp)
        ) {
            Text("Logout", color = Color.White)
        }

        Spacer(modifier = Modifier.height(30.dp))

        // --- BAGIAN FITUR FILTER KALENDER ---
        Text(
            text = "Laporan Transaksi",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Tombol Pilih Tanggal Kalender
            Button(
                onClick = { datePickerDialog.show() },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E88E5)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = if (selectedDateFilter.isEmpty()) "Pilih Tanggal Kalender" else "Tanggal: $selectedDateFilter",
                    fontSize = 14.sp
                )
            }

            // Tombol Reset Filter (Untuk memunculkan semua data lagi)
            if (selectedDateFilter.isNotEmpty()) {
                OutlinedButton(
                    onClick = { selectedDateFilter = "" },
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Red)
                ) {
                    Text("Reset")
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // MENAMPILKAN HASIL FILTER LAPORAN
        if (filteredTransactions.isEmpty()) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 20.dp),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Box(modifier = Modifier.padding(20.dp), contentAlignment = Alignment.Center) {
                    Text(
                        text = if (selectedDateFilter.isEmpty()) "Belum ada laporan transaksi." else "Tidak ada laporan transaksi pada tanggal $selectedDateFilter",
                        color = Color.Gray,
                        fontSize = 14.sp
                    )
                }
            }
        } else {
            filteredTransactions.forEach { transaksi ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = "Nomor HP : ${transaksi.phone}")
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(text = "Operator : ${transaksi.operator}")
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(text = "Nominal : Rp ${transaksi.nominal}")
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(text = "Tanggal : ${transaksi.tanggal}")
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Status : ${transaksi.status}",
                            fontWeight = FontWeight.Bold,
                            color = if (transaksi.status.equals("Approved", ignoreCase = true)) Color(0xFF2E7D32) else Color(0xFFE65100)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // --- BAGIAN PERSETUJUAN PEMBAYARAN (TETAP SAMA) ---
        Text(
            text = "Persetujuan Pembayaran",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        if (pendingTransaction == null) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE0E0E0).copy(alpha = 0.5f))
            ) {
                Text(
                    text = "Saat ini tidak ada antrean pembayaran.",
                    modifier = Modifier.padding(20.dp),
                    color = Color.Gray,
                    fontSize = 15.sp
                )
            }
        } else {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "Detail Permintaan Pembayaran",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = Color.DarkGray
                    )

                    Spacer(modifier = Modifier.height(14.dp))
                    HorizontalDivider()
                    Spacer(modifier = Modifier.height(14.dp))

                    Text(text = "Nomor HP : ${pendingTransaction.phone}", fontSize = 16.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = "Operator : ${pendingTransaction.operator}", fontSize = 16.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = "Nominal  : Rp ${pendingTransaction.nominal}", fontSize = 16.sp, fontWeight = FontWeight.Medium)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Status   : ${pendingTransaction.status}",
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFE65100)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = "Tanggal : ${pendingTransaction.tanggal}", fontSize = 16.sp)

                    Spacer(modifier = Modifier.height(20.dp))

                    Button(
                        onClick = {
                            PaymentData.status = "approved"
                            val index = transactionList.indexOf(pendingTransaction)
                            if (index != -1) {
                                transactionList[index] = pendingTransaction.copy(status = "Approved")
                            }
                            Toast.makeText(context, "Pembayaran Berhasil Disetujui!", Toast.LENGTH_SHORT).show()
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E88E5)),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(text = "Setujui Pembayaran", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}