package com.sujanix.teams.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [EmployeeData::class], version = 1, exportSchema = false)
abstract class DataBase : RoomDatabase() {
    abstract fun employeeDao(): DaoDb

    companion object {
        @Volatile
        private var INSTANCE: DataBase? = null

        fun getDatabase(context: Context): DataBase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    DataBase::class.java,
                    "employee_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}