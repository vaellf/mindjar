package com.example.mindjar.core.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.mindjar.feature.doctor.DoctorDetailScreen
import com.example.mindjar.feature.doctor.DoctorListScreen
import com.example.mindjar.feature.doctor.DoctorProfile
import com.example.mindjar.feature.doctor.sampleDoctors
import com.example.mindjar.feature.emotion.EmotionSummaryScreen

private enum class AppDestination { DoctorList, DoctorDetails, EmotionSummary }

/** Routes between the emotion summary and the doctor discovery and booking screens. */
@Composable
fun AppNavGraph(
    onShare: () -> Unit = {},
    onClose: () -> Unit = {}
) {
    var destination by remember { mutableStateOf(AppDestination.DoctorList) }
    var selectedDoctor by remember { mutableStateOf<DoctorProfile?>(null) }

    BackHandler(enabled = destination == AppDestination.DoctorDetails) {
        destination = AppDestination.DoctorList
    }

    when (destination) {
        AppDestination.DoctorList -> DoctorListScreen(
            onDoctorSelected = { doctor ->
                selectedDoctor = doctor
                destination = AppDestination.DoctorDetails
            },
            onHome = { destination = AppDestination.EmotionSummary }
        )
        AppDestination.DoctorDetails -> DoctorDetailScreen(
            doctor = selectedDoctor ?: sampleDoctors.first(),
            onBack = { destination = AppDestination.DoctorList }
        )
        AppDestination.EmotionSummary -> EmotionSummaryScreen(
            onShare = onShare,
            onClose = onClose
        )
    }
}
