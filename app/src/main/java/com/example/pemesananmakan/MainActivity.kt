package com.example.pemesananmakan

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pemesananmakan.ui.theme.PemesananMakanTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            PemesananMakanTheme {
                val vm: OrderViewModel = viewModel()
                RestoranAppRoot(vm = vm)
            }
        }
    }
}