package com.example.puredoc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.example.puredoc.navigation.NavGraph
import com.example.puredoc.ui.theme.PureDocTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PureDocTheme {
                val navController = rememberNavController()
                NavGraph(navController = navController)
            }
        }
    }
}
