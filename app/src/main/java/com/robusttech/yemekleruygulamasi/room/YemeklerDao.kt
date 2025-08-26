package com.robusttech.yemekleruygulamasi.room

import androidx.room.Dao
import androidx.room.Query
import com.robusttech.yemekleruygulamasi.entitiy.Yemekler

@Dao
interface YemeklerDao {
    @Query("SELECT *  FROM yemekler")
    suspend fun tumYemekler(): List<Yemekler>
}