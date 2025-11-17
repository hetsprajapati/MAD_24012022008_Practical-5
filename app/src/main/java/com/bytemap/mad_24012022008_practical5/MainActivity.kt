package com.bytemap.mad_24012022008_practical5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.bytemap.mad_24012022008_practical5.ui.theme.Pactical5Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Pactical5Theme {
                AppNavigation(context = this)
            }
        }
    }
}