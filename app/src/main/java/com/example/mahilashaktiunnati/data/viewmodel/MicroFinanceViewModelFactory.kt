package com.example.mahilashaktiunnati.data.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.mahilashaktiunnati.data.LoanRepository
import com.example.mahilashaktiunnati.data.LoanPaymentRepository
import com.example.mahilashaktiunnati.data.MemberRepository
import com.example.mahilashaktiunnati.data.SavingsRepository

class MicroFinanceViewModelFactory(
    private val memberRepository: MemberRepository,
    private val savingsRepository: SavingsRepository,
    private val loanRepository: LoanRepository,
    private val loanPaymentRepository: LoanPaymentRepository? = null
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(MemberViewModel::class.java) -> {
                @Suppress("UNCHECKED_CAST")
                MemberViewModel(memberRepository) as T
            }
            modelClass.isAssignableFrom(SavingsViewModel::class.java) -> {
                @Suppress("UNCHECKED_CAST")
                SavingsViewModel(savingsRepository) as T
            }
            modelClass.isAssignableFrom(LoanViewModel::class.java) -> {
                @Suppress("UNCHECKED_CAST")
                LoanViewModel(loanRepository) as T
            }
            else -> throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
