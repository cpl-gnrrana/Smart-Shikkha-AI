package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.example.ai.GeminiEducationService
import com.example.ai.configureAppCheck
import com.example.data.SmartShikkhaRepository
import com.example.data.local.SmartShikkhaDatabase
import com.example.data.local.StudentPreferencesStore
import com.example.ui.SmartShikkhaApp
import com.example.ui.theme.SmartShikkhaTheme
import com.example.viewmodel.SmartShikkhaViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
FirebaseApp.initializeApp(this)‌
        // Configure Firebase App Check with launch intent before UI, ViewModels, or Firebase operations.
        configureAppCheck(this, intent)

        enableEdgeToEdge()

        val database = SmartShikkhaDatabase.getInstance(applicationContext)
        val prefsStore = StudentPreferencesStore(applicationContext)
        val repository = SmartShikkhaRepository(database.smartShikkhaDao(), prefsStore)
        val aiService = GeminiEducationService()
        val viewModel = ViewModelProvider(
            this,
            SmartShikkhaViewModel.Factory(repository, aiService)
        )[SmartShikkhaViewModel::class.java]

        setContent {
            SmartShikkhaTheme {
                SmartShikkhaApp(viewModel = viewModel)
            }
        }
    }
}
