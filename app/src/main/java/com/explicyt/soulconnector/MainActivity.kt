package com.explicyt.soulconnector

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.explicyt.soulconnector.ui.navigation.AppNavGraph
import com.explicyt.soulconnector.ui.theme.SoulConnectorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SoulConnectorTheme {
                AppNavGraph()
            }
        }
    }
}