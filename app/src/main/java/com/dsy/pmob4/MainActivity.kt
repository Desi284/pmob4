package com.dsy.pmob4

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.dsy.pmob4.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {


    private lateinit var binding: ActivityMainBinding


    private lateinit var wargaViewModel: WargaViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Inisialisasi ViewModel
        wargaViewModel = ViewModelProvider(this).get(WargaViewModel::class.java)

        // Setup Spinner (Dropdown)
        setupSpinner()

        // Setup Click Listeners (Tombol)
        setupClickListeners()

        //
        observeData()
    }

    private fun setupSpinner() {

        ArrayAdapter.createFromResource(
            this,
            R.array.status_pernikahan_options,
            android.R.layout.simple_spinner_item // Layout untuk item yang terpilih
        ).also { adapter ->
            // Layout untuk daftar dropdown
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            // Terapkan adapter ke spinner
            binding.spinnerStatus.adapter = adapter
        }
    }

    private fun setupClickListeners() {
        // Saat tombol Simpan Data diklik
        binding.btnSimpan.setOnClickListener {
            simpanData()
        }

        // Saat tombol Reset Data diklik
        binding.btnReset.setOnClickListener {
            resetData()
        }
    }

    private fun observeData() {

        wargaViewModel.allWarga.observe(this) { daftarWarga ->
            if (daftarWarga.isEmpty()) {
                // Tampilkan placeholder jika database kosong
                binding.tvDaftarWarga.text = getString(R.string.placeholder_daftar_warga)
            } else {
                // Ubah list data (List<Warga>) menjadi satu String yang terformat
                val formattedData = formatDataWarga(daftarWarga)
                binding.tvDaftarWarga.text = formattedData
            }
        }
    }

    private fun simpanData() {

        if (!isFormValid()) {
            tampilkanToast(getString(R.string.toast_form_kosong))
            return // Berhenti jika form tidak valid
        }


        val nama = binding.etNama.text.toString()
        val nik = binding.etNik.text.toString()
        val kabupaten = binding.etKabupaten.text.toString()
        val kecamatan = binding.etKecamatan.text.toString()
        val desa = binding.etDesa.text.toString()
        val rt = binding.etRt.text.toString()
        val rw = binding.etRw.text.toString()


        val selectedJenisKelaminId = binding.rgJenisKelamin.checkedRadioButtonId
        val jenisKelamin = findViewById<RadioButton>(selectedJenisKelaminId).text.toString()

        val statusPernikahan = binding.spinnerStatus.selectedItem.toString()


        val warga = Warga(
            nama = nama,
            nik = nik,
            kabupaten = kabupaten,
            kecamatan = kecamatan,
            desa = desa,
            rt = rt,
            rw = rw,
            jenisKelamin = jenisKelamin,
            statusPernikahan = statusPernikahan
        )


        wargaViewModel.insert(warga)


        tampilkanToast(getString(R.string.toast_data_disimpan))
        clearForm()
    }

    private fun resetData() {

        wargaViewModel.deleteAll()
        tampilkanToast(getString(R.string.toast_data_dihapus))
    }


    private fun isFormValid(): Boolean {
        return with(binding) {
            // Cek setiap EditText
            etNama.text.isNotBlank() &&
                    etNik.text.isNotBlank() &&
                    etKabupaten.text.isNotBlank() &&
                    etKecamatan.text.isNotBlank() &&
                    etDesa.text.isNotBlank() &&
                    etRt.text.isNotBlank() &&
                    etRw.text.isNotBlank() &&
                    // Cek RadioGroup (pastikan satu terpilih)
                    rgJenisKelamin.checkedRadioButtonId != -1

        }
    }


    private fun clearForm() {
        with(binding) {
            etNama.text.clear()
            etNik.text.clear()
            etKabupaten.text.clear()
            etKecamatan.text.clear()
            etDesa.text.clear()
            etRt.text.clear()
            etRw.text.clear()
            rgJenisKelamin.clearCheck() // Kosongkan pilihan RadioButton
            spinnerStatus.setSelection(0) // Kembalikan Spinner ke item pertama
            etNama.requestFocus() // Fokuskan kembali ke input Nama
        }
    }

    // Fungsi untuk mengubah List<Warga> menjadi String terformat
    private fun formatDataWarga(daftarWarga: List<Warga>): String {
        val stringBuilder = StringBuilder()
        // Looping setiap data warga
        daftarWarga.forEachIndexed { index, warga ->

            stringBuilder.append("${index + 1}. ${warga.nama} (${warga.jenisKelamin}) - ${warga.statusPernikahan}\n")

            stringBuilder.append("   NIK: ${warga.nik}\n")

            stringBuilder.append("   Alamat: RT ${warga.rt}/RW ${warga.rw}, ${warga.desa}, ${warga.kecamatan}, ${warga.kabupaten}\n\n")
        }
        return stringBuilder.toString().trimEnd()
    }

    // Fungsi helper untuk menampilkan Toast
    private fun tampilkanToast(pesan: String) {
        // Catatan: Gambar Anda menggunakan toast custom (dengan ikon).
        // Untuk tugas ini, Toast standar sudah cukup.
        Toast.makeText(this, pesan, Toast.LENGTH_SHORT).show()
    }
}