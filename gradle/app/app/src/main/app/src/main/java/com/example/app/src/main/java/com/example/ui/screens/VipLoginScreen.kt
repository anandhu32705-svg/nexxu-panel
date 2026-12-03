package com.example.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun VipLoginScreen() {
    var activationKey by remember { mutableStateOf("") }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFF090514)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "NEXXU PANEL",
                color = Color(0xFF00F5FF),
                fontSize = 30.sp
            )

            Spacer(modifier = Modifier.height(28.dp))

            OutlinedTextField(
                value = activationKey,
                onValueChange = { activationKey = it },
                label = { Text("Enter VIP Key") }
            )

            Spacer(modifier = Modifier.height(18.dp))

            Button(onClick = { }) {
                Text("LOGIN")
            }
        }
    }
}VipLoginScreen.kt
