package com.example.localworker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

class WorkerActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val isKannada =
            intent.getBooleanExtra(
                "isKannada",
                false
            )

        setContent {

            WorkerRegistrationScreen(isKannada)
        }
    }
}