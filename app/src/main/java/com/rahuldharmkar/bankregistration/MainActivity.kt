package com.rahuldharmkar.bankregistration

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.rahuldharmkar.bankregistration.presentation.screen.BankRegistrationRoute
import com.rahuldharmkar.bankregistration.ui.theme.BankregistrationTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            BankregistrationTheme {
                BankRegistrationRoute()
            }
        }
    }
}