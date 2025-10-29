package com.dsy.pmob4

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface WargaDao {


    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(warga: Warga)


    @Query("DELETE FROM tabel_warga")
    suspend fun deleteAll()


    @Query("SELECT * FROM tabel_warga ORDER BY id ASC")
    fun getAllWarga(): LiveData<List<Warga>>
}