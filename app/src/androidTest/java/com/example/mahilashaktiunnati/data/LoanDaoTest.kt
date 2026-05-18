package com.example.mahilashaktiunnati.data

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class LoanDaoTest {

    private lateinit var database: MicroFinanceDatabase
    private lateinit var loanDao: LoanDao
    private lateinit var memberDao: MemberDao

    @Before
    fun setup() {
        database = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            MicroFinanceDatabase::class.java
        ).allowMainThreadQueries().build()
        loanDao = database.loanDao()
        memberDao = database.memberDao()
    }

    @After
    fun teardown() {
        database.close()
    }

    @Test
    fun insertAndGetLoans() = runBlocking {
        val member = Member(name = "Test Member", phone = "1234567890")
        val memberId = memberDao.insert(member)

        val loan = Loan(memberId = memberId, principal = 1000.0, interestRate = 5.0, timePeriod = 12, isPaid = false)
        val loanId = loanDao.insert(loan)

        val loansList = loanDao.getLoansByMember(memberId).value
        assertEquals(1, loansList.size)
        assertEquals(loanId, loansList[0].id)
        assertEquals(1000.0, loansList[0].principal, 0.0)
    }

    @Test
    fun updateLoan() = runBlocking {
        val member = Member(name = "Test Member", phone = "1234567890")
        val memberId = memberDao.insert(member)

        val loan = Loan(memberId = memberId, principal = 1000.0, interestRate = 5.0, timePeriod = 12, isPaid = false)
        val loanId = loanDao.insert(loan)

        val updatedLoan = loan.copy(isPaid = true)
        loanDao.update(updatedLoan)

        val loansList = loanDao.getLoansByMember(memberId).value
        assertTrue(loansList[0].isPaid)
    }

    @Test
    fun deleteLoan() = runBlocking {
        val member = Member(name = "Test Member", phone = "1234567890")
        val memberId = memberDao.insert(member)

        val loan = Loan(memberId = memberId, principal = 1000.0, interestRate = 5.0, timePeriod = 12, isPaid = false)
        loanDao.insert(loan)

        val loansBefore = loanDao.getLoansByMember(memberId).value
        assertEquals(1, loansBefore.size)

        loanDao.delete(loansBefore[0])

        val loansAfter = loanDao.getLoansByMember(memberId).value
        assertEquals(0, loansAfter.size)
    }

    @Test
    fun getAllLoans() = runBlocking {
        val member1 = Member(name = "Member1", phone = "1")
        val member1Id = memberDao.insert(member1)
        val member2 = Member(name = "Member2", phone = "2")
        val member2Id = memberDao.insert(member2)

        val loan1 = Loan(memberId = member1Id, principal = 1000.0, interestRate = 5.0, timePeriod = 12, isPaid = false)
        val loan2 = Loan(memberId = member2Id, principal = 2000.0, interestRate = 5.0, timePeriod = 12, isPaid = true)
        loanDao.insert(loan1)
        loanDao.insert(loan2)

        val allLoans = loanDao.getAllLoans().value
        assertEquals(2, allLoans.size)
    }

    @Test
    fun getUnpaidLoanCount() = runBlocking {
        val member = Member(name = "Test Member", phone = "1234567890")
        val memberId = memberDao.insert(member)

        val loan1 = Loan(memberId = memberId, principal = 1000.0, interestRate = 5.0, timePeriod = 12, isPaid = false)
        val loan2 = Loan(memberId = memberId, principal = 2000.0, interestRate = 5.0, timePeriod = 12, isPaid = true)
        loanDao.insert(loan1)
        loanDao.insert(loan2)

        val unpaidCount = loanDao.getUnpaidLoanCount(memberId)
        assertEquals(1, unpaidCount)
    }

    @Test
    fun cascadeDeleteMemberDeletesLoans() = runBlocking {
        val member = Member(name = "Test Member", phone = "1234567890")
        val memberId = memberDao.insert(member)

        val loan = Loan(memberId = memberId, principal = 1000.0, interestRate = 5.0, timePeriod = 12, isPaid = false)
        loanDao.insert(loan)

        val loansBefore = loanDao.getLoansByMember(memberId).value
        assertEquals(1, loansBefore.size)

        memberDao.delete(member.copy(id = memberId))

        val loansAfter = loanDao.getLoansByMember(memberId).value
        assertEquals(0, loansAfter.size)
    }
}
