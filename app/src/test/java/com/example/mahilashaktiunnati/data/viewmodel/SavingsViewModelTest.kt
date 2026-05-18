package com.example.mahilashaktiunnati.data.viewmodel

import com.example.mahilashaktiunnati.data.Savings
import com.example.mahilashaktiunnati.data.SavingsRepository
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.Mockito.*
import org.mockito.MockitoAnnotations

class SavingsViewModelTest {

    @Mock
    private lateinit var savingsRepository: SavingsRepository

    private lateinit var savingsViewModel: SavingsViewModel

    @Before
    fun setup() {
        MockitoAnnotations.openMocks(this)
        savingsViewModel = SavingsViewModel(savingsRepository)
    }

    @Test
    fun addSavings_valid() = runBlocking {
        val memberId = 1L
        val amount = 100.0
        val date = 123456789L
        val status = "Paid"

        savingsViewModel.addSavings(memberId, amount, date, status)

        verify(savingsRepository).insert(any(Savings::class.java))
    }

    @Test
    fun addSavings_invalidAmount() = runBlocking {
        val memberId = 1L
        val amount = -10.0
        val date = 123456789L
        val status = "Paid"

        savingsViewModel.addSavings(memberId, amount, date, status)

        verify(savingsRepository, never()).insert(any(Savings::class.java))
    }

    @Test
    fun updateSavings() = runBlocking {
        val savings = Savings(id = 1, memberId = 1, amount = 100.0, date = 123456789L, status = "Paid")

        savingsViewModel.updateSavings(savings)

        verify(savingsRepository).update(savings)
    }

    @Test
    fun deleteSavings() = runBlocking {
        val savings = Savings(id = 1, memberId = 1, amount = 100.0, date = 123456789L, status = "Paid")

        savingsViewModel.deleteSavings(savings)

        verify(savingsRepository).delete(savings)
    }

    @Test
    fun getTotalSavingsByMember_filtersPaid() {
        val savingsList = listOf(
            Savings(amount = 100.0, status = "Paid", memberId = 1L, date = 123456789L),
            Savings(amount = 200.0, status = "Pending", memberId = 1L, date = 123456789L),
            Savings(amount = 50.0, status = "Paid", memberId = 1L, date = 123456789L)
        )

        val total = savingsViewModel.getTotalSavingsByMember(savingsList)

        assertEquals(150.0, total, 0.0)
    }

    @Test
    fun validateSavings_valid() {
        val result = savingsViewModel.validateSavings(100.0, 1L)

        assertTrue(result.isValid)
        assertEquals("Valid savings entry", result.message)
    }

    @Test
    fun validateSavings_invalidAmount() {
        val result = savingsViewModel.validateSavings(-10.0, 1L)

        assertFalse(result.isValid)
        assertEquals("Amount must be greater than zero", result.message)
    }

    @Test
    fun validateSavings_invalidMemberId() {
        val result = savingsViewModel.validateSavings(100.0, 0L)

        assertFalse(result.isValid)
        assertEquals("Invalid member ID", result.message)
    }
}
