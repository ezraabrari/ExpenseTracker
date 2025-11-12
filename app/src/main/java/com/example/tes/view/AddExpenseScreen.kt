package com.example.tes.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)  // Menandakan penggunaan API Material3 yang masih experimental
@Composable
fun AddExpenseScreen(
    onBackClick: () -> Unit,  // Callback untuk tombol back/batal
    onSaveClick: (String, Double, String, Date) -> Unit  // Callback untuk tombol simpan, mengirim 4 parameter
) {
    // State untuk menyimpan input nama pengeluaran, akan ter-recompose ketika berubah
    var namaPengeluaran by remember { mutableStateOf("") }

    // State untuk menyimpan input jumlah dalam bentuk String (karena dari keyboard input)
    var jumlah by remember { mutableStateOf("") }

    // State untuk menyimpan kategori yang dipilih, default "Makanan"
    var kategoriTerpilih by remember { mutableStateOf("Makanan") }

    // State untuk mengontrol apakah dropdown kategori sedang terbuka atau tidak
    var expandedKategori by remember { mutableStateOf(false) }

    // State untuk menyimpan tanggal yang dipilih, default tanggal saat ini
    var tanggalTerpilih by remember { mutableStateOf(Date()) }

    // List pilihan kategori yang akan ditampilkan di dropdown
    val kategoriList = listOf("Makanan", "Transportasi", "Hiburan", "Belanja", "Kesehatan", "Lainnya")

    // Scaffold menyediakan struktur layout dengan topBar
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tambah Pengeluaran") },  // Judul topBar
                navigationIcon = {
                    // IconButton untuk tombol back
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
        }
    ) { innerPadding ->
        // Column menyusun semua form input secara vertikal
        Column(
            modifier = Modifier
                .fillMaxSize()  // Mengisi seluruh layar
                .padding(innerPadding)  // Padding dari Scaffold
                .padding(20.dp),  // Padding tambahan 20dp
            verticalArrangement = Arrangement.spacedBy(16.dp)  // Jarak antar widget 16dp
        ) {
            // === Input Nama Pengeluaran ===
            Text(
                text = "Nama Pengeluaran",  // Label untuk input field
                fontWeight = FontWeight.Bold,  // Teks tebal
                fontSize = 16.sp  // Ukuran font 16sp
            )
            // TextField untuk input nama pengeluaran
            OutlinedTextField(
                value = namaPengeluaran,  // Nilai yang ditampilkan di TextField
                onValueChange = { namaPengeluaran = it },  // Update state ketika user mengetik
                modifier = Modifier.fillMaxWidth(),  // TextField mengisi lebar penuh
                placeholder = { Text("Contoh: Kopi Susu") },  // Text placeholder
                singleLine = true,  // Hanya 1 baris input
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF6200EE),  // Warna border saat fokus (ungu)
                    focusedLabelColor = Color(0xFF6200EE)  // Warna label saat fokus (ungu)
                )
            )

            // === Input Jumlah ===
            Text(
                text = "Jumlah (Rp)",  // Label untuk input jumlah
                fontWeight = FontWeight.Bold,  // Teks tebal
                fontSize = 16.sp  // Ukuran font 16sp
            )
            // TextField untuk input jumlah uang
            OutlinedTextField(
                value = jumlah,  // Nilai yang ditampilkan di TextField
                onValueChange = {
                    // Validasi input: hanya terima angka atau string kosong
                    if (it.isEmpty() || it.all { char -> char.isDigit() }) {
                        jumlah = it  // Update state hanya jika valid
                    }
                },
                modifier = Modifier.fillMaxWidth(),  // TextField mengisi lebar penuh
                placeholder = { Text("Contoh: 22000") },  // Text placeholder
                singleLine = true,  // Hanya 1 baris input
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),  // Keyboard hanya angka
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF6200EE),  // Warna border saat fokus (ungu)
                    focusedLabelColor = Color(0xFF6200EE)  // Warna label saat fokus (ungu)
                )
            )

            // === Dropdown Kategori ===
            Text(
                text = "Kategori",  // Label untuk dropdown kategori
                fontWeight = FontWeight.Bold,  // Teks tebal
                fontSize = 16.sp  // Ukuran font 16sp
            )
            // ExposedDropdownMenuBox adalah container untuk dropdown menu
            ExposedDropdownMenuBox(
                expanded = expandedKategori,  // Status apakah dropdown terbuka atau tidak
                onExpandedChange = { expandedKategori = !expandedKategori }  // Toggle status ketika diklik
            ) {
                // TextField yang berfungsi sebagai trigger untuk membuka dropdown
                OutlinedTextField(
                    value = kategoriTerpilih,  // Menampilkan kategori yang sedang dipilih
                    onValueChange = {},  // Tidak ada action karena readOnly
                    readOnly = true,  // TextField tidak bisa diedit manual, hanya bisa dipilih dari dropdown
                    trailingIcon = {
                        // Icon panah dropdown di sebelah kanan TextField
                        Icon(
                            Icons.Filled.ArrowDropDown,  // Icon panah ke bawah
                            contentDescription = "Pilih Kategori"  // Deskripsi untuk accessibility
                        )
                    },
                    modifier = Modifier
                        .menuAnchor()  // Modifier khusus untuk ExposedDropdownMenu
                        .fillMaxWidth(),  // TextField mengisi lebar penuh
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF6200EE),  // Warna border saat fokus (ungu)
                        focusedLabelColor = Color(0xFF6200EE)  // Warna label saat fokus (ungu)
                    )
                )
                // Menu dropdown yang muncul saat expanded = true
                ExposedDropdownMenu(
                    expanded = expandedKategori,  // Status apakah menu terbuka
                    onDismissRequest = { expandedKategori = false }  // Tutup menu ketika user klik di luar
                ) {
                    // Loop untuk membuat menu item dari setiap kategori di list
                    kategoriList.forEach { kategori ->
                        DropdownMenuItem(
                            text = { Text(kategori) },  // Text yang ditampilkan di menu item
                            onClick = {
                                kategoriTerpilih = kategori  // Update state dengan kategori yang dipilih
                                expandedKategori = false  // Tutup dropdown setelah memilih
                            }
                        )
                    }
                }
            }

            // === Input Tanggal (Display Only) ===
            Text(
                text = "Tanggal Transaksi",  // Label untuk tanggal
                fontWeight = FontWeight.Bold,  // Teks tebal
                fontSize = 16.sp  // Ukuran font 16sp
            )
            // Format tanggal menjadi format Indonesia (contoh: 13 November 2025)
            val dateFormat = SimpleDateFormat("dd MMMM yyyy", Locale("id", "ID"))
            // TextField untuk menampilkan tanggal (hanya display, tidak bisa diedit)
            OutlinedTextField(
                value = dateFormat.format(tanggalTerpilih),  // Format dan tampilkan tanggal
                onValueChange = {},  // Tidak ada action karena readOnly
                modifier = Modifier.fillMaxWidth(),  // TextField mengisi lebar penuh
                readOnly = true,  // TextField tidak bisa diedit (hanya display)
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF6200EE),  // Warna border saat fokus (ungu)
                    focusedLabelColor = Color(0xFF6200EE)  // Warna label saat fokus (ungu)
                )
            )

            Spacer(modifier = Modifier.height(24.dp))  // Ruang kosong 24dp sebelum tombol

            // === Tombol Simpan ===
            Button(
                onClick = {
                    // Validasi: pastikan nama dan jumlah tidak kosong sebelum menyimpan
                    if (namaPengeluaran.isNotBlank() && jumlah.isNotBlank()) {
                        // Panggil callback onSaveClick dengan semua parameter
                        onSaveClick(
                            namaPengeluaran,  // Parameter 1: nama pengeluaran
                            jumlah.toDouble(),  // Parameter 2: konversi String jumlah ke Double
                            kategoriTerpilih,  // Parameter 3: kategori yang dipilih
                            tanggalTerpilih  // Parameter 4: tanggal yang dipilih
                        )
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()  // Tombol mengisi lebar penuh
                    .height(56.dp),  // Tinggi tombol 56dp
                enabled = namaPengeluaran.isNotBlank() && jumlah.isNotBlank(),  // Tombol enabled hanya jika form valid
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF6200EE)  // Warna background tombol ungu
                )
            ) {
                Text(
                    text = "Simpan",  // Text pada tombol
                    fontSize = 18.sp,  // Ukuran font 18sp
                    fontWeight = FontWeight.SemiBold  // Ketebalan font semi-bold
                )
            }

            // === Tombol Batal ===
            // OutlinedButton adalah tombol dengan border saja (tidak ada fill background)
            OutlinedButton(
                onClick = onBackClick,  // Memanggil callback onBackClick untuk kembali
                modifier = Modifier
                    .fillMaxWidth()  // Tombol mengisi lebar penuh
                    .height(56.dp),  // Tinggi tombol 56dp
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = Color(0xFF6200EE)  // Warna text dan border ungu
                )
            ) {
                Text(
                    text = "Batal",  // Text pada tombol
                    fontSize = 18.sp,  // Ukuran font 18sp
                    fontWeight = FontWeight.SemiBold  // Ketebalan font semi-bold
                )
            }
        }
    }
}