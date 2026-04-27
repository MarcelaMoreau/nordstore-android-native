package com.nordstore.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.nordstore.app.ui.NordStoreNavGraph
import com.nordstore.app.ui.theme.NordStoreTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NordStoreTheme {
                NordStoreNavGraph()
            }
        }
    }
}