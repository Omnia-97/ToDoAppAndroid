package com.example.todoappandroid.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.todoappandroid.database.daos.TodoDao
import com.example.todoappandroid.database.entities.Task

@Database(entities = [Task::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    companion object {
        private var appDatabase: AppDatabase? = null
        fun createDatabase(context: Context) {
            appDatabase =
                Room.databaseBuilder(context, AppDatabase::class.java, "todo.db").build()
        }

        fun getDatabase(): AppDatabase {
            return appDatabase!!
        }
    }

    abstract fun getTodoDao(): TodoDao
}