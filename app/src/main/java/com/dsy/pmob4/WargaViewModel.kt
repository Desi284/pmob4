package com.dsy.pmob4

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch


class WargaViewModel(application: Application) : AndroidViewModel(application) {


    private val repository: WargaRepository
    val allWarga: LiveData<List<Warga>>

    init {
        
        val wargaDao = WargaDatabase.getDatabase(application).wargaDao()
        repository = WargaRepository(wargaDao)
        allWarga = repository.allWarga
    }

    /**
     * Fungsi untuk insert data.
     * Kita menggunakan viewModelScope.launch untuk menjalankan
     * fungsi 'suspend' dari Repository di background thread.
     */
    fun insert(warga: Warga) = viewModelScope.launch {
        repository.insert(warga)
    }

    /**
     * Fungsi untuk menghapus semua data.
     */
    fun deleteAll() = viewModelScope.launch {
        repository.deleteAll()
    }
}