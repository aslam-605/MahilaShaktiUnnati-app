package com.example.mahilashaktiunnati.data

class MemberRepository(private val memberDao: MemberDao) {

    suspend fun insert(member: Member) = memberDao.insert(member)

    suspend fun update(member: Member) = memberDao.update(member)

    suspend fun delete(member: Member) = memberDao.delete(member)

    fun getAllMembers() = memberDao.getAllMembers()

    suspend fun getMemberById(id: Long) = memberDao.getMemberById(id)
}
