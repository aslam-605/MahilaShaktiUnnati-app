package com.example.mahilashaktiunnati.data.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mahilashaktiunnati.data.Member
import com.example.mahilashaktiunnati.data.MemberRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MemberViewModel(private val memberRepository: MemberRepository) : ViewModel() {

    val allMembers: StateFlow<List<Member>> = memberRepository.getAllMembers()
        .stateIn(viewModelScope, kotlinx.coroutines.flow.SharingStarted.Lazily, emptyList())

    private val _uiMessages = MutableSharedFlow<String>()
    val uiMessages = _uiMessages.asSharedFlow()

    fun addMember(name: String, phone: String, photoUri: String? = null) {
        viewModelScope.launch {
            if (name.isBlank() || phone.isBlank()) {
                _uiMessages.emit("Member name and phone are required.")
                return@launch
            }
            runCatching {
                val member = Member(name = name, phone = phone, photoUri = photoUri)
                memberRepository.insert(member)
            }.onFailure {
                _uiMessages.emit("Could not add member. Please try again.")
            }
        }
    }

    fun updateMember(member: Member) {
        viewModelScope.launch {
            runCatching {
                memberRepository.update(member)
            }.onFailure {
                _uiMessages.emit("Could not update member.")
            }
        }
    }

    fun deleteMember(member: Member) {
        viewModelScope.launch {
            runCatching {
                memberRepository.delete(member)
            }.onFailure {
                _uiMessages.emit("Could not delete member.")
            }
        }
    }

    suspend fun getMemberById(id: Long): Member? {
        return memberRepository.getMemberById(id)
    }
}

