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
import com.example.mindjar.feature.journal.JournalScreen
import com.example.mindjar.feature.profile.ProfileScreen

private enum class AppDestination { DoctorList, DoctorDetails, EmotionSummary, Journal, Profile }

@Composable
fun AppNavGraph(onShare: () -> Unit = {}, onClose: () -> Unit = {}) {
    var destination by remember { mutableStateOf(AppDestination.DoctorList) }
    var selectedDoctor by remember { mutableStateOf<DoctorProfile?>(null) }

    BackHandler(enabled = destination != AppDestination.DoctorList) {
        destination = when (destination) {
            AppDestination.DoctorDetails -> AppDestination.DoctorList
            AppDestination.Journal, AppDestination.Profile, AppDestination.EmotionSummary -> AppDestination.DoctorList
            AppDestination.DoctorList -> AppDestination.DoctorList
        }
    }

    when (destination) {
        AppDestination.DoctorList -> DoctorListScreen(
            onDoctorSelected = { doctor -> selectedDoctor = doctor; destination = AppDestination.DoctorDetails },
            onHome = { destination = AppDestination.EmotionSummary },
            onJournal = { destination = AppDestination.Journal },
            onProfile = { destination = AppDestination.Profile }
        )
        AppDestination.DoctorDetails -> DoctorDetailScreen(doctor = selectedDoctor ?: sampleDoctors.first(), onBack = { destination = AppDestination.DoctorList })
        AppDestination.EmotionSummary -> EmotionSummaryScreen(onShare = onShare, onClose = onClose)
        AppDestination.Journal -> JournalScreen(
            onHome = { destination = AppDestination.EmotionSummary },
            onDoctor = { destination = AppDestination.DoctorList },
            onProfile = { destination = AppDestination.Profile }
        )
        AppDestination.Profile -> ProfileScreen(
            onHome = { destination = AppDestination.EmotionSummary },
            onJournal = { destination = AppDestination.Journal },
            onDoctor = { destination = AppDestination.DoctorList }
        )
    }
}
