package com.example.mahilashaktiunnati.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "loans",
    indices = [Index(value = ["memberId"])],
    foreignKeys = [ForeignKey(
        entity = Member::class,
        parentColumns = ["id"],
        childColumns = ["memberId"],
        onDelete = ForeignKey.CASCADE
    )])
data class Loan(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val memberId: Long,
    val principal: Double,
    val interestRate: Double,
    val timePeriod: Int,
    val isPaid: Boolean
)
