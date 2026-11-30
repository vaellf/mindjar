package com.example.mindjar

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.example.mindjar.core.navigation.AppNavGraph
import com.example.mindjar.features.home.presentation.HomeViewModel
import com.example.mindjar.ui.theme.MindJarTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val homeViewModel = ViewModelProvider(this)[HomeViewModel::class.java]
        homeViewModel.initialize(applicationContext)
        setContent {
            MindJarTheme {
                AppNavGraph(
                    viewModel = homeViewModel,
                    onShareSummary = { text ->
                        val intent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_TEXT, text)
                        }
                        startActivity(Intent.createChooser(intent, "Chia sẻ tổng kết"))
                    }
                )
            }
        }
    }
}
