package com.example.yemektarafikitabi.roomdb

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.yemektarafikitabi.model.Tarif

@Database(entities = [Tarif::class], version = 1)
abstract class TarifDatabase : RoomDatabase() {
    abstract fun TarifDAO(): TarifDAO
}