package com.robusttech.yemekleruygulamasi.entitiy

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import org.jetbrains.annotations.NotNull

@Entity(tableName = "yemekler")
data class Yemekler(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "yemek_id")
    @NotNull
    val yemek_id: Int,

    @ColumnInfo(name = "yemek_adi")
    @NotNull
    val yemek_adi: String,

    @ColumnInfo(name = "yemek_resim_adi")
    @NotNull
    val yemek_resim_adi: String,

    @ColumnInfo(name = "yemek_fiyat")
    @NotNull
    val yemek_fiyat: Int,
)