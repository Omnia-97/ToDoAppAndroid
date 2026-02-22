package com.example.todoappandroid

import android.app.Application
import com.example.todoappandroid.database.AppDatabase

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        AppDatabase.createDatabase(this)
    }
}