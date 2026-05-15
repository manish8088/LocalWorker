package com.example.localworker

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class LoginActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            var isKannada by remember {
                mutableStateOf(false)
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),

                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text =
                        if (isKannada)
                            "ಲೋಕಲ್ ವರ್ಕರ್ ಆಪ್"
                        else
                            "Local Worker App",

                    style = MaterialTheme.typography.headlineMedium
                )

                Spacer(modifier = Modifier.height(30.dp))

                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Text(
                        text =
                            if (isKannada)
                                "ಕನ್ನಡ"
                            else
                                "English"
                    )

                    Switch(
                        checked = isKannada,
                        onCheckedChange = {
                            isKannada = it
                        }
                    )
                }

                Spacer(modifier = Modifier.height(30.dp))

                Button(
                    onClick = {

                        val intent =
                            Intent(
                                this@LoginActivity,
                                UserActivity::class.java
                            )

                        intent.putExtra(
                            "isKannada",
                            isKannada
                        )

                        startActivity(intent)
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Text(
                        if (isKannada)
                            "ಬಳಕೆದಾರರಾಗಿ ಲಾಗಿನ್"
                        else
                            "Login as User"
                    )
                }

                Spacer(modifier = Modifier.height(15.dp))

                Button(
                    onClick = {

                        val intent =
                            Intent(
                                this@LoginActivity,
                                WorkerActivity::class.java
                            )

                        intent.putExtra(
                            "isKannada",
                            isKannada
                        )

                        startActivity(intent)
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Text(
                        if (isKannada)
                            "ಕಾರ್ಮಿಕರಾಗಿ ಲಾಗಿನ್"
                        else
                            "Login as Worker"
                    )
                }
            }
        }
    }
}