package com.example.mahilashaktiunnati.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface LoanDao {
    @Insert
    suspend fun insert(loan: Loan): Long

    @Update
    suspend fun update(loan: Loan)

    @Delete
    suspend fun delete(loan: Loan)

    @Query("SELECT * FROM loans WHERE memberId = :memberId")
    fun getLoansByMember(memberId: Long): Flow<List<Loan>>

    @Query("SELECT * FROM loans")
    fun getAllLoans(): Flow<List<Loan>>

    @Query("SELECT COUNT(*) FROM loans WHERE memberId = :memberId AND isPaid = 0")
    suspend fun getUnpaidLoanCount(memberId: Long): Int
}
