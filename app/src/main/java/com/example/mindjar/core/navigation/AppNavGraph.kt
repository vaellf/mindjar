package com.example.mindjar.core.navigation

import androidx.compose.runtime.Composable
import com.example.mindjar.feature.emotion.EmotionSummaryScreen

/** App entry screen. Additional destinations can be connected here as features are added. */
@Composable
fun AppNavGraph(
    onShare: () -> Unit = {},
    onClose: () -> Unit = {}
) {
    EmotionSummaryScreen(onShare = onShare, onClose = onClose)
}
