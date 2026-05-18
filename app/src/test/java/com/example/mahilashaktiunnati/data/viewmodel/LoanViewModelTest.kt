package com.example.mahilashaktiunnati.data.viewmodel

import com.example.mahilashaktiunnati.data.Loan
import com.example.mahilashaktiunnati.data.LoanRepository
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.Mockito.*
import org.mockito.MockitoAnnotations

class LoanViewModelTest {

    @Mock
    private lateinit var loanRepository: LoanRepository

    private lateinit var loanViewModel: LoanViewModel

    @Before
    fun setup() {
        MockitoAnnotations.openMocks(this)
        loanViewModel = LoanViewModel(loanRepository)
    }

    @Test
    fun addLoan_valid_noUnpaid() = runBlocking {
        val memberId = 1L
        val principal = 1000.0
        val interestRate = 5.0
        val timePeriod = 12

        `when`(loanRepository.hasUnpaidLoans(memberId)).thenReturn(false)

        loanViewModel.addLoan(memberId, principal, interestRate, timePeriod)

        verify(loanRepository).insert(any(Loan::class.java))
    }

    @Test
    fun addLoan_hasUnpaid_doesNotAdd() = runBlocking {
        val memberId = 1L
        val principal = 1000.0
        val interestRate = 5.0
        val timePeriod = 12

        `when`(loanRepository.hasUnpaidLoans(memberId)).thenReturn(true)

        loanViewModel.addLoan(memberId, principal, interestRate, timePeriod)

        verify(loanRepository, never()).insert(any(Loan::class.java))
    }

    @Test
    fun updateLoan() = runBlocking {
        val loan = Loan(id = 1, memberId = 1, principal = 1000.0, interestRate = 5.0, timePeriod = 12, isPaid = false)

        loanViewModel.updateLoan(loan)

        verify(loanRepository).update(loan)
    }

    @Test
    fun deleteLoan() = runBlocking {
        val loan = Loan(id = 1, memberId = 1, principal = 1000.0, interestRate = 5.0, timePeriod = 12, isPaid = false)

        loanViewModel.deleteLoan(loan)

        verify(loanRepository).delete(loan)
    }

    @Test
    fun markLoanAsPaid() = runBlocking {
        val loan = Loan(id = 1, memberId = 1, principal = 1000.0, interestRate = 5.0, timePeriod = 12, isPaid = false)

        loanViewModel.markLoanAsPaid(loan)

        verify(loanRepository).update(loan.copy(isPaid = true))
    }

    @Test
    fun calculateTotalWithInterest() {
        val loan = Loan(principal = 1000.0, interestRate = 5.0, timePeriod = 12, isPaid = false, memberId = 1L)

        val total = loanViewModel.calculateTotalWithInterest(loan)

        // SI = (1000 * 5 * 12) / 100 = 600, total = 1000 + 600 = 1600
        assertEquals(1600.0, total, 0.0)
    }

    @Test
    fun calculateMonthlyPayment() {
        val loan = Loan(principal = 1000.0, interestRate = 5.0, timePeriod = 12, isPaid = false, memberId = 1L)

        val monthly = loanViewModel.calculateMonthlyPayment(loan)

        val total = 1600.0
        assertEquals(total / 12, monthly, 0.0)
    }

    @Test
    fun getTotalOutstandingByMember() {
        val loans = listOf(
            Loan(principal = 1000.0, interestRate = 5.0, timePeriod = 12, isPaid = false, memberId = 1L),
            Loan(principal = 2000.0, interestRate = 5.0, timePeriod = 12, isPaid = true, memberId = 1L)
        )

        val total = loanViewModel.getTotalOutstandingByMember(loans)

        // Only unpaid: 1000 + (1000*5*12)/100 = 1600
        assertEquals(1600.0, total, 0.0)
    }

    @Test
    fun validateLoan_valid() {
        val result = loanViewModel.validateLoan(1000.0, 5.0, 12, 1L)

        assertTrue(result.isValid)
        assertEquals("Valid loan entry", result.message)
    }

    @Test
    fun validateLoan_invalidMemberId() {
        val result = loanViewModel.validateLoan(1000.0, 5.0, 12, 0L)

        assertFalse(result.isValid)
        assertEquals("Invalid member ID", result.message)
    }

    @Test
    fun validateLoan_invalidPrincipal() {
        val result = loanViewModel.validateLoan(-100.0, 5.0, 12, 1L)

        assertFalse(result.isValid)
        assertEquals("Principal amount must be greater than zero", result.message)
    }

    @Test
    fun validateLoan_invalidInterestRate_negative() {
        val result = loanViewModel.validateLoan(1000.0, -1.0, 12, 1L)

        assertFalse(result.isValid)
        assertEquals("Interest rate cannot be negative", result.message)
    }

    @Test
    fun validateLoan_invalidInterestRate_tooHigh() {
        val result = loanViewModel.validateLoan(1000.0, 101.0, 12, 1L)

        assertFalse(result.isValid)
        assertEquals("Interest rate cannot exceed 100%", result.message)
    }

    @Test
    fun validateLoan_invalidTimePeriod_zero() {
        val result = loanViewModel.validateLoan(1000.0, 5.0, 0, 1L)

        assertFalse(result.isValid)
        assertEquals("Time period must be at least 1 month", result.message)
    }

    @Test
    fun validateLoan_invalidTimePeriod_tooLong() {
        val result = loanViewModel.validateLoan(1000.0, 5.0, 361, 1L)

        assertFalse(result.isValid)
        assertEquals("Time period cannot exceed 30 years (360 months)", result.message)
    }
}
