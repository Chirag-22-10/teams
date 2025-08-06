package com.sujanix.teams.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface DaoDb {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEmployee(employee: EmployeeData)

    @Query("SELECT * FROM employee_data WHERE email = :email LIMIT 1")
    suspend fun getImage(email: String): EmployeeData?

    @Query("SELECT * FROM employee_data WHERE email = :email AND password = :password LIMIT 1")
    suspend fun getUser(email: String, password: String): EmployeeData?
}