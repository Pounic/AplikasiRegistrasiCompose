package com.example.regristasi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Panggil fungsi Composable Anda di sini agar tampil saat aplikasi berjalan
            RegistrationScreen()
        }
    }
}

@Composable
fun RegistrationScreen() {
    // State untuk menyimpan nilai dari setiap input field
    // Dikosongkan agar bisa diisi oleh pengguna
    var nim by remember { mutableStateOf("") }
    var nama by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var tanggalLahir by remember { mutableStateOf("Pilih Tanggal Lahir") }
    // Di aplikasi nyata, Anda akan menggunakan DatePickerDialog untuk memilih tanggal.
    // Untuk kesederhanaan, kita akan menggunakan TextField biasa.

    // Tampilan utama menggunakan MaterialTheme
    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            // Box digunakan untuk menumpuk elemen dan menempatkannya di posisi tertentu
            Box(modifier = Modifier.fillMaxSize()) {
                // Kolom untuk Nama dan NIM di pojok kiri atas
                Column(
                    modifier = Modifier
                        .align(Alignment.TopStart) // Posisikan di pojok kiri atas
                        .padding(16.dp),
                    horizontalAlignment = Alignment.Start // Ratakan teks ke kiri
                ) {
                    Text(
                        text = "Mahendra Anggaraksa Wijaya",
                        fontWeight = FontWeight.Bold
                    )
                    Text(text = "23515040711012")
                }

                // Kolom untuk form pendaftaran di tengah layar
                Column(
                    modifier = Modifier
                        .align(Alignment.Center) // Posisikan di tengah
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    // Judul halaman
                    Text(
                        text = "Form Pendaftaran",
                        style = MaterialTheme.typography.headlineMedium,
                        modifier = Modifier.padding(bottom = 24.dp)
                    )

                    // Input field untuk NIM
                    OutlinedTextField(
                        value = nim,
                        onValueChange = { nim = it },
                        label = { Text("NIM (Nomor Induk Mahasiswa)") },
                        modifier = Modifier.fillMaxWidth(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Input field untuk Nama
                    OutlinedTextField(
                        value = nama,
                        onValueChange = { nama = it },
                        label = { Text("Nama Lengkap") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Input field untuk Email
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = { Text("Email") },
                        modifier = Modifier.fillMaxWidth(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Input field untuk Tanggal Lahir
                    // Di aplikasi nyata, ini akan memicu DatePickerDialog
                    OutlinedTextField(
                        value = tanggalLahir,
                        onValueChange = { tanggalLahir = it },
                        label = { Text("Tanggal Lahir (DD/MM/YYYY)") },
                        modifier = Modifier.fillMaxWidth(),
                        readOnly = true, // Sebaiknya readOnly dan dibuka dengan dialog
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(32.dp))

                    // Tombol Daftar
                    Button(
                        onClick = {
                            // Logika untuk pendaftaran akan ditambahkan di sini
                            // Contoh: Lakukan validasi dan kirim data ke server
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                    ) {
                        Text("DAFTAR")
                    }
                }
            }
        }
    }
}

/**
 * Fungsi Preview untuk melihat tampilan RegistrationScreen di Android Studio.
 */
@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    RegistrationScreen()
}

