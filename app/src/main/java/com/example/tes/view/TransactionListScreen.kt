package com.example.tes.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tes.model.Expense
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)  // Menandakan penggunaan API Material3 yang masih experimental
@Composable
fun TransactionListScreen(
    expenses: List<Expense> = emptyList(),  // Parameter list pengeluaran dengan default value list kosong
    onBackClick: () -> Unit,  // Callback untuk tombol back
    onAddClick: () -> Unit  // Callback untuk tombol tambah
) {
    // Scaffold menyediakan struktur layout dengan topBar dan floatingActionButton
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Daftar Transaksi") },  // Judul topBar
                navigationIcon = {
                    // IconButton untuk tombol back di kiri topBar
                    IconButton(onClick = onBackClick) {  // Memanggil callback onBackClick ketika diklik
                        Icon(
                            Icons.Filled.ArrowBack,  // Icon panah kembali
                            contentDescription = "Kembali",  // Deskripsi untuk accessibility
                            tint = Color.White  // Warna icon putih
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF6200EE),  // Background ungu
                    titleContentColor = Color.White  // Warna judul putih
                )
            )
        },
        floatingActionButton = {
            // FloatingActionButton adalah tombol bulat yang melayang di kanan bawah
            FloatingActionButton(
                onClick = onAddClick,  // Memanggil callback onAddClick ketika diklik
                containerColor = Color(0xFF6200EE)  // Warna background tombol ungu
            ) {
                Icon(
                    Icons.Filled.Add,  // Icon tambah (+)
                    contentDescription = "Tambah Pengeluaran",  // Deskripsi untuk accessibility
                    tint = Color.White  // Warna icon putih
                )
            }
        }
    ) { innerPadding ->
        // Cek apakah list expenses kosong atau tidak
        if (expenses.isEmpty()) {
            // Jika kosong, tampilkan pesan "Belum Ada Transaksi"
            Box(
                modifier = Modifier
                    .fillMaxSize()  // Mengisi seluruh layar
                    .padding(innerPadding),  // Padding dari Scaffold
                contentAlignment = Alignment.Center  // Konten di tengah layar
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,  // Text di tengah horizontal
                    verticalArrangement = Arrangement.spacedBy(12.dp)  // Jarak antar text 12dp
                ) {
                    Text(
                        text = "Belum Ada Transaksi",  // Pesan utama
                        fontSize = 18.sp,  // Ukuran font 18sp
                        color = Color.Gray,  // Warna abu-abu
                        fontWeight = FontWeight.Medium  // Ketebalan medium
                    )
                    Text(
                        text = "Klik tombol + untuk menambah",  // Pesan petunjuk
                        fontSize = 14.sp,  // Ukuran font 14sp
                        color = Color.Gray  // Warna abu-abu
                    )
                }
            }
        } else {
            // Jika ada data, tampilkan list transaksi
            // LazyColumn adalah list yang hanya me-render item yang terlihat (efficient untuk list panjang)
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()  // Mengisi seluruh layar
                    .padding(innerPadding)  // Padding dari Scaffold
                    .padding(16.dp),  // Padding tambahan 16dp
                verticalArrangement = Arrangement.spacedBy(12.dp)  // Jarak antar item 12dp
            ) {
                // items() function untuk me-render setiap item di list
                // sortedByDescending mengurutkan dari tanggal terbaru ke terlama
                items(expenses.sortedByDescending { it.tanggal }) { expense ->
                    // Memanggil TransactionCard untuk setiap expense
                    TransactionCard(expense = expense)
                }
            }
        }
    }
}

@Composable
fun TransactionCard(expense: Expense) {  // Composable untuk menampilkan satu item transaksi
    // Card adalah container dengan elevation dan rounded corner
    Card(
        modifier = Modifier.fillMaxWidth(),  // Card mengisi lebar penuh
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF3E5F5)  // Background card ungu muda
        ),
        shape = RoundedCornerShape(12.dp),  // Sudut card dibulatkan 12dp
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)  // Bayangan card 2dp
    ) {
        // Row menyusun konten secara horizontal (kiri ke kanan)
        Row(
            modifier = Modifier
                .fillMaxWidth()  // Mengisi lebar penuh card
                .padding(16.dp),  // Padding dalam card 16dp
            horizontalArrangement = Arrangement.SpaceBetween,  // Konten di kiri dan kanan (space between)
            verticalAlignment = Alignment.CenterVertically  // Konten di tengah vertikal
        ) {
            // Column kiri berisi nama, kategori, dan tanggal
            Column(
                modifier = Modifier.weight(1f)  // Mengambil sisa ruang yang tersedia
            ) {
                // Nama pengeluaran
                Text(
                    text = expense.nama,  // Mengambil nama dari object expense
                    fontSize = 18.sp,  // Ukuran font 18sp
                    fontWeight = FontWeight.Bold,  // Teks tebal
                    color = Color(0xFF6200EE)  // Warna ungu
                )
                Spacer(modifier = Modifier.height(4.dp))  // Ruang kosong 4dp

                // Kategori pengeluaran
                Text(
                    text = expense.kategori,  // Mengambil kategori dari object expense
                    fontSize = 14.sp,  // Ukuran font 14sp
                    color = Color(0xFF9C27B0)  // Warna ungu lebih terang
                )
                Spacer(modifier = Modifier.height(4.dp))  // Ruang kosong 4dp

                // Format tanggal menjadi format Indonesia (contoh: 13 Nov 2025)
                val dateFormat = SimpleDateFormat("dd MMM yyyy", Locale("id", "ID"))
                Text(
                    text = dateFormat.format(expense.tanggal),  // Format tanggal dari object expense
                    fontSize = 12.sp,  // Ukuran font 12sp
                    color = Color.Gray  // Warna abu-abu
                )
            }

            // Text di kanan untuk menampilkan jumlah pengeluaran
            // Format angka menjadi format mata uang Indonesia
            val formatter = NumberFormat.getCurrencyInstance(Locale("id", "ID"))
            Text(
                text = formatter.format(expense.jumlah),  // Format jumlah dari object expense menjadi Rupiah
                fontSize = 16.sp,  // Ukuran font 16sp
                fontWeight = FontWeight.Bold,  // Teks tebal
                color = Color(0xFFD32F2F)  // Warna merah untuk pengeluaran
            )
        }
    }
}