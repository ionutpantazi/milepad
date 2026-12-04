package com.example.milepad

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth
import com.example.milepad.ui.theme.MilepadTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val auth = FirebaseApp.getApps(this).firstOrNull()?.let { FirebaseAuth.getInstance(it) }
        setContent {
            MilepadTheme {
                MilepadRoot(auth)
            }
        }
    }
}
