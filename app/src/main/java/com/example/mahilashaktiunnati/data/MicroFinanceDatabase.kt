package com.example.mahilashaktiunnati.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Member::class, Savings::class, Loan::class, LoanPayment::class], version = 2, exportSchema = false)
abstract class MicroFinanceDatabase : RoomDatabase() {
    abstract fun memberDao(): MemberDao
    abstract fun savingsDao(): SavingsDao
    abstract fun loanDao(): LoanDao
    abstract fun loanPaymentDao(): LoanPaymentDao

    companion object {
        @Volatile
        private var INSTANCE: MicroFinanceDatabase? = null

        fun getDatabase(context: Context): MicroFinanceDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    MicroFinanceDatabase::class.java,
                    "micro_finance_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
