package com.example.tugasmobile1

import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register) // Sesuaikan dengan nama file layout XML kamu

        // 1. Kenalkan semua komponen dari XML ke Kotlin
        val etNama = findViewById<EditText>(R.id.etNama)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val etConfirmPassword = findViewById<EditText>(R.id.etConfirmPassword)

        val rgGender = findViewById<RadioGroup>(R.id.rgGender)

        val cbOlahraga = findViewById<CheckBox>(R.id.cbOlahraga)
        val cbMemasak = findViewById<CheckBox>(R.id.cbMemasak)
        val cbMembaca = findViewById<CheckBox>(R.id.cbMembaca)
        val cbNgegame = findViewById<CheckBox>(R.id.cbNgegame)
        val cbLainnya = findViewById<CheckBox>(R.id.cbLainnya)

        val btnDaftar = findViewById<Button>(R.id.btnDaftar)

        // 2. Beri perintah saat tombol Daftar diklik
        btnDaftar.setOnClickListener {
            // Ambil teks yang diketik user
            val nama = etNama.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()
            val confirmPassword = etConfirmPassword.text.toString().trim()

            // Cek apakah ada RadioButton yang dipilih (-1 berarti tidak ada yang dipilih)
            val isGenderSelected = rgGender.checkedRadioButtonId != -1

            // 1. Kumpulkan semua CheckBox ke dalam sebuah List dan hitung yang dicentang
            val daftarHobi = listOf(cbOlahraga, cbMemasak, cbMembaca, cbNgegame, cbLainnya)
            val jumlahHobiDicentang = daftarHobi.count { it.isChecked }

            // 2. Logika Pengecekan (Validasi) yang baru
            if (nama.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty() || !isGenderSelected) {
                // Jika teks atau gender ada yang kosong
                Toast.makeText(this, "Peringatan: Semua form teks dan jenis kelamin wajib diisi!", Toast.LENGTH_LONG).show()

            } else if (jumlahHobiDicentang < 3) {
                // Memunculkan peringatan KHUSUS jika CheckBox yang dipilih kurang dari 3
                Toast.makeText(this, "Peringatan: Check box hobi harus diisi minimal 3!", Toast.LENGTH_LONG).show()

            } else if (password != confirmPassword) {
                // Pengecekan kesamaan password
                Toast.makeText(this, "Password dan Konfirmasi Password tidak cocok!", Toast.LENGTH_SHORT).show()

            } else {
                // Jika semua syarat terpenuhi (form terisi, hobi >= 3, password sama)
                val builder = AlertDialog.Builder(this)
                builder.setTitle("Konfirmasi Pendaftaran")
                builder.setMessage("Apakah anda yakin data yang dimasukkan sudah benar?")

                // ... (Lanjutkan dengan kode tombol Ya dan Tidak milikmu sebelumnya)
                builder.setPositiveButton("Ya") { dialog, which ->
                    Toast.makeText(this, "Pendaftaran Berhasil diproses!", Toast.LENGTH_SHORT).show()
                }
                builder.setNegativeButton("Tidak") { dialog, which ->
                    dialog.dismiss()
                }
                builder.show()
            }


        }
    }
}
