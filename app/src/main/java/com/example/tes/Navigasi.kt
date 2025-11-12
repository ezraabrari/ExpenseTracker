package com.example.tes

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.tes.model.Expense
import com.example.tes.view.AddExpenseScreen
import com.example.tes.view.DashboardScreen
import com.example.tes.view.TransactionListScreen

// Enum untuk mendefinisikan nama-nama rute navigasi yang akan digunakan dalam aplikasi
enum class Navigasi {
    Dashboard,        // Rute untuk halaman dashboard
    TransactionList,  // Rute untuk halaman daftar transaksi
    AddExpense        // Rute untuk halaman tambah pengeluaran
}

@Composable
fun ExpenseTrackerApp(
    // Parameter navController dengan nilai default rememberNavController() untuk mengatur navigasi antar halaman
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier
) {
    // State untuk menyimpan daftar semua pengeluaran menggunakan mutableStateOf
    // Ketika nilai berubah, UI akan otomatis ter-recompose
    var expenseList by remember { mutableStateOf(listOf<Expense>()) }

    // Menghitung total pengeluaran dengan menjumlahkan semua nilai 'jumlah' dari setiap item di expenseList
    val totalPengeluaran = expenseList.sumOf { it.jumlah }

    // Scaffold adalah layout dasar Material Design yang menyediakan struktur aplikasi
    Scaffold { isiRuang ->
        // NavHost mengelola navigasi antar composable screens
        NavHost(
            navController = navController,  // Controller yang mengatur perpindahan halaman
            startDestination = Navigasi.Dashboard.name,  // Halaman pertama yang ditampilkan saat aplikasi dibuka
            modifier = Modifier.padding(isiRuang)  // Padding dari Scaffold
        ) {
            // === HALAMAN 1: Dashboard ===
            // Mendefinisikan composable untuk route Dashboard
            composable(route = Navigasi.Dashboard.name) {
                DashboardScreen(
                    totalPengeluaran = totalPengeluaran,  // Mengirim total pengeluaran ke DashboardScreen
                    userName = "Pengguna",  // Nama user yang ditampilkan di dashboard
                    onLihatSemuaClick = {
                        // Callback ketika tombol "Lihat Semua Transaksi" diklik
                        // Navigasi ke halaman TransactionList
                        navController.navigate(Navigasi.TransactionList.name)
                    }
                )
            }

            // === HALAMAN 2: Daftar Transaksi ===
            // Mendefinisikan composable untuk route TransactionList
            composable(route = Navigasi.TransactionList.name) {
                TransactionListScreen(
                    expenses = expenseList,  // Mengirim seluruh list pengeluaran ke TransactionListScreen
                    onBackClick = {
                        // Callback ketika tombol back diklik
                        // popBackStack() menghapus halaman saat ini dari navigation stack dan kembali ke halaman sebelumnya
                        navController.popBackStack()
                    },
                    onAddClick = {
                        // Callback ketika tombol tambah (+) diklik
                        // Navigasi ke halaman AddExpense untuk menambah pengeluaran baru
                        navController.navigate(Navigasi.AddExpense.name)
                    }
                )
            }

            // === HALAMAN 3: Tambah Pengeluaran ===
            // Mendefinisikan composable untuk route AddExpense
            composable(route = Navigasi.AddExpense.name) {
                AddExpenseScreen(
                    onBackClick = {
                        // Callback ketika tombol batal atau back diklik
                        // Kembali ke halaman sebelumnya
                        navController.popBackStack()
                    },
                    onSaveClick = { nama, jumlah, kategori, tanggal ->
                        // Callback ketika tombol simpan diklik
                        // Menerima 4 parameter: nama, jumlah, kategori, dan tanggal dari form

                        // Membuat object Expense baru dengan data yang diinput user
                        val newExpense = Expense(
                            nama = nama,        // Nama pengeluaran (misal: "Kopi Susu")
                            jumlah = jumlah,    // Jumlah uang yang dikeluarkan
                            kategori = kategori, // Kategori pengeluaran (misal: "Makanan")
                            tanggal = tanggal   // Tanggal transaksi
                        )

                        // Menambahkan expense baru ke dalam list menggunakan operator +
                        // Ini akan membuat list baru dengan semua item lama + item baru
                        expenseList = expenseList + newExpense

                        // Kembali ke halaman TransactionList setelah menyimpan
                        // popBackStack dengan inclusive = false akan menghapus halaman AddExpense
                        // dan menampilkan halaman TransactionList (tidak ikut dihapus)
                        navController.popBackStack(
                            Navigasi.TransactionList.name,  // Target halaman yang ingin ditampilkan
                            inclusive = false  // false = halaman target tidak ikut dihapus dari stack
                        )
                    }
                )
            }
        }
    }
}