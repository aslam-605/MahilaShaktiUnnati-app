package com.example.mahilashaktiunnati.data

import kotlinx.coroutines.flow.Flow

class LoanPaymentRepository(private val loanPaymentDao: LoanPaymentDao) {

    suspend fun addPayment(loanId: Long, amount: Double, date: Long, notes: String = "") {
        val payment = LoanPayment(loanId = loanId, amount = amount, date = date, notes = notes)
        loanPaymentDao.addPayment(payment)
    }

    suspend fun updatePayment(payment: LoanPayment) {
        loanPaymentDao.updatePayment(payment)
    }

    suspend fun deletePayment(payment: LoanPayment) {
        loanPaymentDao.deletePayment(payment)
    }

    fun getPaymentsForLoan(loanId: Long): Flow<List<LoanPayment>> {
        return loanPaymentDao.getPaymentsForLoan(loanId)
    }

    fun getTotalPaidForLoan(loanId: Long): Flow<Double> {
        return loanPaymentDao.getTotalPaidForLoan(loanId)
    }

    suspend fun deletePaymentsForLoan(loanId: Long) {
        loanPaymentDao.deletePaymentsForLoan(loanId)
    }
}
