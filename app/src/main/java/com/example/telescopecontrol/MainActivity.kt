package com.example.telescopecontrol

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.telescopecontrol.ui.components.ControlPanel
import com.example.telescopecontrol.ui.components.ObjectGrid
import com.example.telescopecontrol.ui.components.StatusDisplay
import com.example.telescopecontrol.ui.theme.TelescopeControlTheme
import com.example.telescopecontrol.viewmodel.TelescopeViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TelescopeControlApp()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelescopeControlApp(
    viewModel: TelescopeViewModel = viewModel()
) {
    val status by viewModel.status.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val trackImmediately by viewModel.trackImmediately.collectAsState()
    val nightVisionEnabled by viewModel.nightVisionEnabled.collectAsState()

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(errorMessage) {
        errorMessage?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearError()
        }
    }

    TelescopeControlTheme(darkTheme = true, nightVisionEnabled = nightVisionEnabled) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = {
                            Text(
                                text = "Telescope Control",
                                fontWeight = FontWeight.Bold
                            )
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            titleContentColor = MaterialTheme.colorScheme.onPrimary
                        )
                    )
                },
                snackbarHost = {
                    SnackbarHost(hostState = snackbarHostState) { data ->
                        Snackbar(
                            snackbarData = data,
                            containerColor = MaterialTheme.colorScheme.error,
                            contentColor = MaterialTheme.colorScheme.onError
                        )
                    }
                },
                containerColor = MaterialTheme.colorScheme.background
            ) { paddingValues ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                        .padding(16.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    StatusDisplay(status = status)

                    ControlPanel(
                        isTracking = status.isTracking,
                        isLoading = isLoading,
                        trackImmediately = trackImmediately,
                        nightVisionEnabled = nightVisionEnabled,
                        onStartTracking = { viewModel.startTracking() },
                        onStopTracking = { viewModel.stopTracking() },
                        onStop = { viewModel.stopMovement() },
                        onAdjustAz = { direction -> viewModel.adjustAzimuth(direction) },
                        onAdjustAlt = { direction -> viewModel.adjustAltitude(direction) },
                        onSyncPolaris = { viewModel.syncToPolaris() },
                        onTrackImmediatelyChanged = { enabled -> viewModel.setTrackImmediately(enabled) },
                        onNightVisionChanged = { enabled -> viewModel.setNightVisionEnabled(enabled) }
                    )

                    ObjectGrid(
                        currentTarget = status.currentTarget,
                        isLoading = isLoading,
                        onObjectSelected = { target -> viewModel.gotoTarget(target) }
                    )

                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}
