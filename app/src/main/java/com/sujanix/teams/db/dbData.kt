package com.sujanix.teams.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "employee_data")
data class EmployeeData(

    val email : String,
    @PrimaryKey
    val empId : String,
    val photoPath : String,
    val password : String

)
