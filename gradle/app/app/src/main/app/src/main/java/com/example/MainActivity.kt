package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.ui.screens.VipLoginScreen
import com.example.ui.theme.NexxuPanelTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NexxuPanelTheme {
                VipLoginScreen()
            }
        }
    }
}
