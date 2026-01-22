package com.example.homebudgetapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "Expenses")
data class Expenses(
    @PrimaryKey(autoGenerate = true) val id: Int= 0,
    val name: String,
    val amount: Double
)
