package com.dsy.pmob4

import androidx.lifecycle.LiveData


class WargaRepository(private val wargaDao: WargaDao) {


    val allWarga: LiveData<List<Warga>> = wargaDao.getAllWarga()


    suspend fun insert(warga: Warga) {
        wargaDao.insert(warga)
    }


    suspend fun deleteAll() {
        wargaDao.deleteAll()
    }
}