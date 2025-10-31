package com.example.alkfejlzh

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.alkfejlzh.local.AppDatabase
import com.example.alkfejlzh.ui.navigation.NavGraph
import com.example.alkfejlzh.ui.theme.AlkFejlZHTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val appDatabase = AppDatabase.getDatabase(applicationContext)
        setContent {
            AlkFejlZHTheme {
                NavGraph(appDatabase = appDatabase)
            }
        }
    }
}