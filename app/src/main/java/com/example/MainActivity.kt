package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.components.FaithJourneyBottomNav
import com.example.ui.components.FaithJourneyTopBar
import com.example.ui.screens.AdminScreen
import com.example.ui.screens.AssistantScreen
import com.example.ui.screens.BudgetScreen
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.DestinationDetailScreen
import com.example.ui.screens.DiscoveryScreen
import com.example.ui.screens.FestivalsScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.PlannerScreen
import com.example.ui.screens.RoutesScreen
import com.example.ui.theme.FaithJourneyTheme
import com.example.ui.viewmodel.AppScreen
import com.example.ui.viewmodel.MainViewModel
import com.example.ui.viewmodel.MainViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val mainViewModel: MainViewModel = viewModel(
                factory = MainViewModelFactory(application)
            )

            FaithJourneyTheme {
                FaithJourneyApp(viewModel = mainViewModel)
            }
        }
    }
}

@Composable
fun FaithJourneyApp(viewModel: MainViewModel) {
    val currentScreen by viewModel.currentScreen.collectAsState()
    val selectedDestination by viewModel.selectedDestination.collectAsState()
    val userNotification by viewModel.userNotification.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    // Handle snackbar notification events
    LaunchedEffect(userNotification) {
        userNotification?.let { message ->
            snackbarHostState.showSnackbar(message)
            viewModel.clearNotification()
        }
    }

    // Handle Back button navigation
    BackHandler(enabled = (currentScreen != AppScreen.HOME)) {
        if (currentScreen == AppScreen.DESTINATION_DETAIL) {
            viewModel.navigateTo(AppScreen.DISCOVER)
        } else {
            viewModel.navigateTo(AppScreen.HOME)
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            FaithJourneyTopBar(
                currentScreen = currentScreen,
                onNavigate = { viewModel.navigateTo(it) },
                onBack = if (currentScreen != AppScreen.HOME) {
                    {
                        if (currentScreen == AppScreen.DESTINATION_DETAIL) {
                            viewModel.navigateTo(AppScreen.DISCOVER)
                        } else {
                            viewModel.navigateTo(AppScreen.HOME)
                        }
                    }
                } else null
            )
        },
        bottomBar = {
            FaithJourneyBottomNav(
                currentScreen = currentScreen,
                onNavigate = { viewModel.navigateTo(it) }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            AnimatedContent(
                targetState = currentScreen,
                transitionSpec = { fadeIn() togetherWith fadeOut() },
                label = "ScreenTransition"
            ) { screen ->
                when (screen) {
                    AppScreen.HOME -> HomeScreen(viewModel = viewModel)
                    AppScreen.DISCOVER -> DiscoveryScreen(viewModel = viewModel)
                    AppScreen.PLANNER -> PlannerScreen(viewModel = viewModel)
                    AppScreen.ASSISTANT -> AssistantScreen(viewModel = viewModel)
                    AppScreen.MY_JOURNEYS, AppScreen.PROFILE -> DashboardScreen(viewModel = viewModel)
                    AppScreen.DESTINATION_DETAIL -> {
                        if (selectedDestination != null) {
                            DestinationDetailScreen(
                                destination = selectedDestination!!,
                                viewModel = viewModel
                            )
                        } else {
                            DiscoveryScreen(viewModel = viewModel)
                        }
                    }
                    AppScreen.ROUTES -> RoutesScreen(viewModel = viewModel)
                    AppScreen.FESTIVALS -> FestivalsScreen(viewModel = viewModel)
                    AppScreen.BUDGET -> BudgetScreen(viewModel = viewModel)
                    AppScreen.ADMIN -> AdminScreen(viewModel = viewModel)
                }
            }
        }
    }
}
