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
class MemberDaoTest {

    private lateinit var database: MicroFinanceDatabase
    private lateinit var memberDao: MemberDao

    @Before
    fun setup() {
        database = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            MicroFinanceDatabase::class.java
        ).allowMainThreadQueries().build()
        memberDao = database.memberDao()
    }

    @After
    fun teardown() {
        database.close()
    }

    @Test
    fun insertAndGetMember() = runBlocking {
        val member = Member(name = "Test Member", phone = "1234567890")
        val memberId = memberDao.insert(member)

        val retrievedMember = memberDao.getMemberById(memberId)
        assertNotNull(retrievedMember)
        assertEquals("Test Member", retrievedMember?.name)
        assertEquals("1234567890", retrievedMember?.phone)
    }

    @Test
    fun updateMember() = runBlocking {
        val member = Member(name = "Test Member", phone = "1234567890")
        val memberId = memberDao.insert(member)

        val updatedMember = member.copy(id = memberId, name = "Updated Name")
        memberDao.update(updatedMember)

        val retrievedMember = memberDao.getMemberById(memberId)
        assertEquals("Updated Name", retrievedMember?.name)
    }

    @Test
    fun deleteMember() = runBlocking {
        val member = Member(name = "Test Member", phone = "1234567890")
        val memberId = memberDao.insert(member)

        val retrievedBefore = memberDao.getMemberById(memberId)
        assertNotNull(retrievedBefore)

        memberDao.delete(member.copy(id = memberId))

        val retrievedAfter = memberDao.getMemberById(memberId)
        assertNull(retrievedAfter)
    }

    @Test
    fun getAllMembers() = runBlocking {
        val member1 = Member(name = "Member1", phone = "1")
        val member2 = Member(name = "Member2", phone = "2")
        memberDao.insert(member1)
        memberDao.insert(member2)

        val allMembers = memberDao.getAllMembers().value
        assertEquals(2, allMembers.size)
    }
}
