package com.example.mahilashaktiunnati.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface SavingsDao {
    @Insert
    suspend fun insert(savings: Savings): Long

    @Update
    suspend fun update(savings: Savings)

    @Delete
    suspend fun delete(savings: Savings)

    @Query("SELECT * FROM savings WHERE memberId = :memberId")
    fun getSavingsByMember(memberId: Long): Flow<List<Savings>>

    @Query("SELECT * FROM savings")
    fun getAllSavings(): Flow<List<Savings>>
}
