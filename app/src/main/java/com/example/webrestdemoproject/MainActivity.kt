package com.example.webrestdemoproject

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.webrestdemoproject.ui.screens.WorkspaceScreen
import com.example.webrestdemoproject.ui.theme.WebRestDemoProjectTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        
        setContent {
            WebRestDemoProjectTheme {
                WorkspaceScreen()
            }
        }
    }
}
