package com.example.mahilashaktiunnati.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface LoanPaymentDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addPayment(payment: LoanPayment)

    @Update
    suspend fun updatePayment(payment: LoanPayment)

    @Delete
    suspend fun deletePayment(payment: LoanPayment)

    @Query("SELECT * FROM loan_payments WHERE loanId = :loanId ORDER BY date DESC")
    fun getPaymentsForLoan(loanId: Long): Flow<List<LoanPayment>>

    @Query("SELECT COALESCE(SUM(amount), 0.0) FROM loan_payments WHERE loanId = :loanId")
    fun getTotalPaidForLoan(loanId: Long): Flow<Double>

    @Query("DELETE FROM loan_payments WHERE loanId = :loanId")
    suspend fun deletePaymentsForLoan(loanId: Long)
}
