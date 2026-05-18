package com.example.mahilashaktiunnati.data

class LoanRepository(private val loanDao: LoanDao) {

    suspend fun insert(loan: Loan) = loanDao.insert(loan)

    suspend fun update(loan: Loan) = loanDao.update(loan)

    suspend fun delete(loan: Loan) = loanDao.delete(loan)

    fun getLoansByMember(memberId: Long) = loanDao.getLoansByMember(memberId)

    fun getAllLoans() = loanDao.getAllLoans()

    suspend fun hasUnpaidLoans(memberId: Long): Boolean {
        return loanDao.getUnpaidLoanCount(memberId) > 0
    }
}
