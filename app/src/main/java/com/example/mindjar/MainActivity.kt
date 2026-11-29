package com.example.mindjar

import android.os.Bundle
import android.content.Intent
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.mindjar.core.navigation.AppNavGraph
import com.example.mindjar.ui.theme.MindJarTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MindJarTheme(darkTheme = false, dynamicColor = false) {
                AppNavGraph(
                    onShare = {
                        val shareIntent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_TEXT, "Tổng kết cảm xúc MindJar ngày 06/10")
                        }
                        startActivity(Intent.createChooser(shareIntent, "Chia sẻ tổng kết"))
                    },
                    onClose = { finish() }
                )
            }
        }
    }
}
