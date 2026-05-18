package com.example.mahilashaktiunnati.data

import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.Mockito.*
import org.mockito.MockitoAnnotations

class SavingsRepositoryTest {

    @Mock
    private lateinit var savingsDao: SavingsDao

    private lateinit var savingsRepository: SavingsRepository

    @Before
    fun setup() {
        MockitoAnnotations.openMocks(this)
        savingsRepository = SavingsRepository(savingsDao)
    }

    @Test
    fun insertSavings() = runBlocking {
        val savings = Savings(memberId = 1, amount = 100.0, date = 123456789L, status = "Paid")
        `when`(savingsDao.insert(savings)).thenReturn(1L)

        val result = savingsRepository.insert(savings)

        assertEquals(1L, result)
        verify(savingsDao).insert(savings)
    }

    @Test
    fun updateSavings() = runBlocking {
        val savings = Savings(id = 1, memberId = 1, amount = 100.0, date = 123456789L, status = "Paid")

        savingsRepository.update(savings)

        verify(savingsDao).update(savings)
    }

    @Test
    fun deleteSavings() = runBlocking {
        val savings = Savings(id = 1, memberId = 1, amount = 100.0, date = 123456789L, status = "Paid")

        savingsRepository.delete(savings)

        verify(savingsDao).delete(savings)
    }

    @Test
    fun getSavingsByMember() {
        val memberId = 1L
        val flow = savingsRepository.getSavingsByMember(memberId)

        verify(savingsDao).getSavingsByMember(memberId)
        assertNotNull(flow)
    }

    @Test
    fun getAllSavings() {
        val flow = savingsRepository.getAllSavings()

        verify(savingsDao).getAllSavings()
        assertNotNull(flow)
    }
}
