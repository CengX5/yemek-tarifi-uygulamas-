package com.example.yemektarafikitabi.roomdb

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.yemektarafikitabi.model.Tarif
import io.reactivex.rxjava3.core.Completable
import io.reactivex.rxjava3.core.Flowable
import io.reactivex.rxjava3.internal.operators.flowable.FlowableAll

@Dao
interface TarifDAO {

    @Query("select * from Tarif")
    fun getAll() : Flowable<List<Tarif>>

    @Query ( "select * from Tarif where id == :id")
    fun findById (id: Int) : Flowable<Tarif>

    @Insert
    fun insert(tarif:Tarif) : Completable

    @Delete
    fun delete(tarif: Tarif) : Completable
}