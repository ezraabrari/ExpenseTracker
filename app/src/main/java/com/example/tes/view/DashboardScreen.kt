package com.example.tes.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.NumberFormat
import java.util.*
import com.example.tes.R

@OptIn(ExperimentalMaterial3Api::class)  // Menandakan penggunaan API Material3 yang masih experimental
@Composable
fun DashboardScreen(
    totalPengeluaran: Double = 0.0,  // Parameter total pengeluaran dengan default value 0.0
    userName: String = "Ezra",  // Parameter nama user dengan default value "Ezra"
    onLihatSemuaClick: () -> Unit  // Callback function yang akan dipanggil ketika tombol "Lihat Semua" diklik
) {
    // Scaffold menyediakan struktur dasar layout dengan topBar, bottomBar, dll
    Scaffold(
        topBar = {
            // TopAppBar adalah komponen bar di bagian atas aplikasi
            TopAppBar(
                title = { Text("Dashboard") },  // Judul yang ditampilkan di topBar
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF6200EE),  // Warna background topBar (ungu)
                    titleContentColor = Color.White  // Warna teks judul (putih)
                )
            )
        }
    ) { innerPadding ->
        // Box adalah container yang bisa menumpuk widget di atasnya
        Box(
            modifier = Modifier
                .fillMaxSize()  // Mengisi seluruh ukuran layar
                .background(
                    // Membuat gradient background dari atas ke bawah
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFFE8DEF8),  // Warna ungu muda di atas
                            Color(0xFF957DDC)   // Warna ungu lebih gelap di bawah
                        )
                    )
                )
                .padding(innerPadding)  // Padding dari Scaffold agar tidak tertutup topBar
        ) {
            // Column menyusun widget secara vertikal (dari atas ke bawah)
            Column(
                modifier = Modifier
                    .fillMaxSize()  // Mengisi seluruh ukuran Box
                    .padding(24.dp),  // Padding dalam 24dp dari semua sisi
                horizontalAlignment = Alignment.CenterHorizontally,  // Mengatur semua child widget ke tengah horizontal
                verticalArrangement = Arrangement.spacedBy(24.dp)  // Jarak antar widget 24dp
            ) {
                Spacer(modifier = Modifier.height(28.dp))  // Spacer membuat ruang kosong setinggi 28dp

                // === Text Sapaan ===
                Text(
                    text = "Selamat Datang, $userName",  // Menampilkan sapaan dengan nama user
                    fontSize = 28.sp,  // Ukuran font 28sp
                    fontWeight = FontWeight.Bold,  // Teks tebal
                    color = Color(0xFF6200EE)  // Warna ungu
                )

                Spacer(modifier = Modifier.height(16.dp))  // Ruang kosong 16dp

                // === Card Total Pengeluaran ===
                Card(
                    modifier = Modifier
                        .fillMaxWidth()  // Card mengisi lebar penuh
                        .height(180.dp),  // Tinggi card 180dp
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF6200EE)  // Background card warna ungu
                    ),
                    shape = RoundedCornerShape(20.dp),  // Sudut card dibulatkan 20dp
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)  // Bayangan card 8dp
                ) {
                    // Column di dalam Card untuk menyusun konten vertikal
                    Column(
                        modifier = Modifier
                            .fillMaxSize()  // Mengisi seluruh ukuran Card
                            .padding(24.dp),  // Padding dalam card 24dp
                        verticalArrangement = Arrangement.Center,  // Konten di tengah vertikal
                        horizontalAlignment = Alignment.CenterHorizontally  // Konten di tengah horizontal
                    ) {
                        // Text label "Total Pengeluaran" dari string resource
                        Text(
                            stringResource(R.string.total),  // Mengambil text dari file strings.xml
                            fontSize = 20.sp,  // Ukuran font 20sp
                            color = Color.White.copy(alpha = 0.9f),  // Warna putih dengan transparansi 10%
                            fontWeight = FontWeight.Medium  // Ketebalan font medium
                        )

                        Spacer(modifier = Modifier.height(12.dp))  // Ruang kosong 12dp

                        // Format angka menjadi format mata uang Indonesia (Rp)
                        val formatter = NumberFormat.getCurrencyInstance(Locale("id", "ID"))
                        Text(
                            text = formatter.format(totalPengeluaran),  // Menampilkan total pengeluaran dalam format Rupiah
                            fontSize = 36.sp,  // Ukuran font besar 36sp
                            fontWeight = FontWeight.Bold,  // Teks tebal
                            color = Color.White  // Warna putih
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))  // Ruang kosong 24dp

                // === Tombol Lihat Semua Transaksi ===
                Button(
                    onClick = onLihatSemuaClick,  // Memanggil callback ketika tombol diklik
                    modifier = Modifier
                        .fillMaxWidth()  // Tombol mengisi lebar penuh
                        .height(56.dp),  // Tinggi tombol 56dp
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF6200EE)  // Warna background tombol ungu
                    ),
                    shape = RoundedCornerShape(16.dp)  // Sudut tombol dibulatkan 16dp
                ) {
                    Text(
                        text = "Lihat Semua Transaksi",  // Text pada tombol
                        fontSize = 18.sp,  // Ukuran font 18sp
                        fontWeight = FontWeight.SemiBold  // Ketebalan font semi-bold
                    )
                }
            }
        }
    }
}