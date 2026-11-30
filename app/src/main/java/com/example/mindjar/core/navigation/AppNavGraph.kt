package com.example.mindjar.core.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.mindjar.features.doctor.presentation.DoctorDetailScreen
import com.example.mindjar.features.doctor.presentation.DoctorListScreen
import com.example.mindjar.features.doctor.presentation.sampleDoctors
import com.example.mindjar.features.emotion.domain.model.summarizeDay
import com.example.mindjar.features.emotion.presentation.EmotionSummaryScreen
import com.example.mindjar.features.home.presentation.HomeScreen
import com.example.mindjar.features.home.presentation.HomeViewModel
import com.example.mindjar.features.home.presentation.JournalScreen
import com.example.mindjar.features.home.presentation.ProfilePlaceholder
import com.example.mindjar.ui.components.MainBottomBar
import com.example.mindjar.ui.theme.JarBackground

private enum class MainTab { Home, Journal, Doctors, Profile }

@Composable
fun AppNavGraph(viewModel: HomeViewModel, onShareSummary: (String) -> Unit) {
    var tab by rememberSaveable { mutableStateOf(MainTab.Home) }
    var showSummary by rememberSaveable { mutableStateOf(false) }
    var selectedDoctorName by rememberSaveable { mutableStateOf<String?>(null) }
    var openBookingOnEntry by rememberSaveable { mutableStateOf(false) }
    val saveableState = rememberSaveableStateHolder()
    val selectedDoctor = sampleDoctors.find { it.name == selectedDoctorName }
    val dailySummary = summarizeDay(viewModel.records)

    fun closeDoctor() {
        selectedDoctorName = null
        openBookingOnEntry = false
    }

    BackHandler(enabled = showSummary || selectedDoctor != null || tab != MainTab.Home) {
        when {
            showSummary -> showSummary = false
            selectedDoctor != null -> closeDoctor()
            else -> tab = MainTab.Home
        }
    }

    when {
        showSummary -> EmotionSummaryScreen(
            summary = dailySummary,
            onShare = { onShareSummary(dailySummary.shareText()) },
            onClose = { showSummary = false }
        )
        selectedDoctor != null -> saveableState.SaveableStateProvider(selectedDoctor.name) {
            DoctorDetailScreen(
                doctor = selectedDoctor,
                openBookingOnEntry = openBookingOnEntry,
                onBookingOpened = { openBookingOnEntry = false },
                onBack = ::closeDoctor
            )
        }
        else -> Scaffold(
            containerColor = JarBackground,
            bottomBar = {
                MainBottomBar(
                    currentTab = tab.ordinal,
                    onSelect = { tab = MainTab.entries[it] }
                )
            }
        ) { padding ->
            Box(Modifier.fillMaxSize().padding(padding).consumeWindowInsets(padding)) {
                saveableState.SaveableStateProvider(tab.name) {
                    when (tab) {
                        MainTab.Home -> HomeScreen(
                            viewModel = viewModel,
                            todayCount = dailySummary.total,
                            onSummaryClick = { showSummary = true }
                        )
                        MainTab.Journal -> JournalScreen(viewModel)
                        MainTab.Doctors -> DoctorListScreen(
                            onDoctorSelected = { selectedDoctorName = it.name },
                            onBookDoctor = {
                                openBookingOnEntry = true
                                selectedDoctorName = it.name
                            }
                        )
                        MainTab.Profile -> ProfilePlaceholder()
                    }
                }
            }
        }
    }
}
