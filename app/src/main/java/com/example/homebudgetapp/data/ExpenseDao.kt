package com.example.homebudgetapp.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow


@Dao
interface ExpenseDao {
    @Query("SELECT * FROM Expenses ORDER BY id DESC")
    fun getAllExpenses(): Flow<List<Expenses>>
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(expense: Expenses)
    @Delete
    suspend fun delete(expense: Expenses)
    @Update
    suspend fun update(expense: Expenses)

}