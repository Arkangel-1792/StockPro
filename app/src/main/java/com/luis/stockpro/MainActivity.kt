package com.luis.stockpro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.luis.stockpro.navigation.AppNavigation
import com.luis.stockpro.ui.theme.StockProTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            StockProTheme {
                AppNavigation()
            }
        }
    }
}