package com.example.mahilashaktiunnati.data

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.mahilashaktiunnati.data.Member
import com.example.mahilashaktiunnati.data.Savings
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SavingsDaoTest {

    private lateinit var database: MicroFinanceDatabase
    private lateinit var savingsDao: SavingsDao
    private lateinit var memberDao: MemberDao

    @Before
    fun setup() {
        database = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            MicroFinanceDatabase::class.java
        ).allowMainThreadQueries().build()
        savingsDao = database.savingsDao()
        memberDao = database.memberDao()
    }

    @After
    fun teardown() {
        database.close()
    }

    @Test
    fun insertAndGetSavings() = runBlocking {
        // Insert member first
        val member = Member(name = "Test Member", phone = "1234567890")
        val memberId = memberDao.insert(member)

        // Insert savings
        val savings = Savings(memberId = memberId, amount = 100.0, date = System.currentTimeMillis(), status = "Paid")
        val savingsId = savingsDao.insert(savings)

        // Get savings by member
        val savingsList = savingsDao.getSavingsByMember(memberId).value
        assertEquals(1, savingsList.size)
        assertEquals(savingsId, savingsList[0].id)
        assertEquals(100.0, savingsList[0].amount, 0.0)
    }

    @Test
    fun updateSavings() = runBlocking {
        val member = Member(name = "Test Member", phone = "1234567890")
        val memberId = memberDao.insert(member)

        val savings = Savings(memberId = memberId, amount = 100.0, date = System.currentTimeMillis(), status = "Paid")
        val savingsId = savingsDao.insert(savings)

        val updatedSavings = savings.copy(amount = 200.0)
        savingsDao.update(updatedSavings)

        val savingsList = savingsDao.getSavingsByMember(memberId).value
        assertEquals(200.0, savingsList[0].amount, 0.0)
    }

    @Test
    fun deleteSavings() = runBlocking {
        val member = Member(name = "Test Member", phone = "1234567890")
        val memberId = memberDao.insert(member)

        val savings = Savings(memberId = memberId, amount = 100.0, date = System.currentTimeMillis(), status = "Paid")
        savingsDao.insert(savings)

        val savingsListBefore = savingsDao.getSavingsByMember(memberId).value
        assertEquals(1, savingsListBefore.size)

        savingsDao.delete(savingsListBefore[0])

        val savingsListAfter = savingsDao.getSavingsByMember(memberId).value
        assertEquals(0, savingsListAfter.size)
    }

    @Test
    fun getAllSavings() = runBlocking {
        val member1 = Member(name = "Member1", phone = "1")
        val member1Id = memberDao.insert(member1)
        val member2 = Member(name = "Member2", phone = "2")
        val member2Id = memberDao.insert(member2)

        val savings1 = Savings(memberId = member1Id, amount = 100.0, date = System.currentTimeMillis(), status = "Paid")
        val savings2 = Savings(memberId = member2Id, amount = 200.0, date = System.currentTimeMillis(), status = "Pending")
        savingsDao.insert(savings1)
        savingsDao.insert(savings2)

        val allSavings = savingsDao.getAllSavings().value
        assertEquals(2, allSavings.size)
    }

    @Test
    fun cascadeDeleteMemberDeletesSavings() = runBlocking {
        val member = Member(name = "Test Member", phone = "1234567890")
        val memberId = memberDao.insert(member)

        val savings = Savings(memberId = memberId, amount = 100.0, date = System.currentTimeMillis(), status = "Paid")
        savingsDao.insert(savings)

        // Verify savings exists
        val savingsList = savingsDao.getSavingsByMember(memberId).value
        assertEquals(1, savingsList.size)

        // Delete member
        memberDao.delete(member.copy(id = memberId))

        // Check savings are deleted
        val savingsAfter = savingsDao.getSavingsByMember(memberId).value
        assertEquals(0, savingsAfter.size)
    }
}
