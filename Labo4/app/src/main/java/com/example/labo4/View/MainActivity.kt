package com.example.labo4.View

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.labo4.Navigation.AppNavigation
import com.example.labo4.ui.theme.Labo4MVVMTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Labo4MVVMTheme {
                AppNavigation()
            }
        }
    }
}
