package com.example.todoappandroid

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.todoappandroid.database.AppDatabase

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        AppDatabase.getDatabase()
    }
}