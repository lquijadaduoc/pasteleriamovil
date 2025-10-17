package com.example.panaderia

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.panaderia.navigation.PanaderiaNavigation
import com.example.panaderia.ui.theme.PanaderiaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PanaderiaTheme {
                PanaderiaNavigation()
            }
        }
    }
}
