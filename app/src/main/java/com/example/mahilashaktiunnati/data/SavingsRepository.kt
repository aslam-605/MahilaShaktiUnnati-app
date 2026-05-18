package com.example.mahilashaktiunnati.data

class SavingsRepository(private val savingsDao: SavingsDao) {

    suspend fun insert(savings: Savings) = savingsDao.insert(savings)

    suspend fun update(savings: Savings) = savingsDao.update(savings)

    suspend fun delete(savings: Savings) = savingsDao.delete(savings)

    fun getSavingsByMember(memberId: Long) = savingsDao.getSavingsByMember(memberId)

    fun getAllSavings() = savingsDao.getAllSavings()
}
