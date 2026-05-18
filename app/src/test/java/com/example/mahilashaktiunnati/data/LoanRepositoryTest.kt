package com.example.mahilashaktiunnati.data

import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.Mockito.*
import org.mockito.MockitoAnnotations

class LoanRepositoryTest {

    @Mock
    private lateinit var loanDao: LoanDao

    private lateinit var loanRepository: LoanRepository

    @Before
    fun setup() {
        MockitoAnnotations.openMocks(this)
        loanRepository = LoanRepository(loanDao)
    }

    @Test
    fun insertLoan() = runBlocking {
        val loan = Loan(memberId = 1, principal = 1000.0, interestRate = 5.0, timePeriod = 12, isPaid = false)
        `when`(loanDao.insert(loan)).thenReturn(1L)

        val result = loanRepository.insert(loan)

        assertEquals(1L, result)
        verify(loanDao).insert(loan)
    }

    @Test
    fun updateLoan() = runBlocking {
        val loan = Loan(id = 1, memberId = 1, principal = 1000.0, interestRate = 5.0, timePeriod = 12, isPaid = false)

        loanRepository.update(loan)

        verify(loanDao).update(loan)
    }

    @Test
    fun deleteLoan() = runBlocking {
        val loan = Loan(id = 1, memberId = 1, principal = 1000.0, interestRate = 5.0, timePeriod = 12, isPaid = false)

        loanRepository.delete(loan)

        verify(loanDao).delete(loan)
    }

    @Test
    fun getLoansByMember() {
        val memberId = 1L
        val flow = loanRepository.getLoansByMember(memberId)

        verify(loanDao).getLoansByMember(memberId)
        assertNotNull(flow)
    }

    @Test
    fun getAllLoans() {
        val flow = loanRepository.getAllLoans()

        verify(loanDao).getAllLoans()
        assertNotNull(flow)
    }

    @Test
    fun hasUnpaidLoans() = runBlocking {
        val memberId = 1L
        `when`(loanDao.getUnpaidLoanCount(memberId)).thenReturn(1)

        val result = loanRepository.hasUnpaidLoans(memberId)

        assertTrue(result)
        verify(loanDao).getUnpaidLoanCount(memberId)
    }

    @Test
    fun hasNoUnpaidLoans() = runBlocking {
        val memberId = 1L
        `when`(loanDao.getUnpaidLoanCount(memberId)).thenReturn(0)

        val result = loanRepository.hasUnpaidLoans(memberId)

        assertFalse(result)
        verify(loanDao).getUnpaidLoanCount(memberId)
    }
}
