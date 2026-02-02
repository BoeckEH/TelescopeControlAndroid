package com.example.telescopecontrol.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.telescopecontrol.api.TelescopeApiService
import com.example.telescopecontrol.model.AdjustRequest
import com.example.telescopecontrol.model.TelescopeStatus
import com.example.telescopecontrol.model.TrackImmediatelyRequest
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class TelescopeViewModel : ViewModel() {

    private val apiService = TelescopeApiService.create()

    private val _status = MutableStateFlow(TelescopeStatus())
    val status: StateFlow<TelescopeStatus> = _status.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _trackImmediately = MutableStateFlow(false)
    val trackImmediately: StateFlow<Boolean> = _trackImmediately.asStateFlow()

    private val _nightVisionEnabled = MutableStateFlow(false)
    val nightVisionEnabled: StateFlow<Boolean> = _nightVisionEnabled.asStateFlow()

    private var statusPollingJob: Job? = null
    private var saveCounter = 0
    private var positionLoaded = false

    init {
        loadPosition()
        startStatusPolling()
        fetchSettings()
    }

    private fun startStatusPolling() {
        statusPollingJob?.cancel()
        statusPollingJob = viewModelScope.launch {
            while (true) {
                fetchStatus()
                delay(1000) // Poll every second
            }
        }
    }

    private suspend fun fetchStatus() {
        try {
            val response = apiService.getStatus()
            if (response.isSuccessful) {
                response.body()?.data?.let { data ->
                    val isMoving = data.moving ?: false
                    val isTracking = data.tracking ?: false

                    _status.value = TelescopeStatus(
                        azimuth = data.az_deg ?: 0.0,
                        altitude = data.alt_deg ?: 0.0,
                        targetAz = data.target_az_deg ?: 0.0,
                        targetAlt = data.target_al_deg ?: 0.0,
                        azError = data.az_error ?: 0.0,
                        altError = data.alt_error ?: 0.0,
                        azRate = data.az_rate ?: 0.0,
                        altRate = data.alt_rate ?: 0.0,
                        isTracking = isTracking,
                        isMoving = isMoving,
                        currentTarget = data.target_name ?: "None",
                        isConnected = true
                    )

                    // Save position periodically while moving or tracking (every 5 seconds)
                    if (isMoving || isTracking) {
                        saveCounter++
                        if (saveCounter >= 5) {
                            saveCounter = 0
                            savePosition()
                        }
                    }
                }
            } else {
                _status.value = _status.value.copy(isConnected = false)
            }
        } catch (e: Exception) {
            _status.value = _status.value.copy(isConnected = false)
        }
    }

    private fun loadPosition() {
        viewModelScope.launch {
            try {
                val response = apiService.loadPosition()
                positionLoaded = response.isSuccessful
            } catch (e: Exception) {
                // Silently fail - will need to sync to Polaris
            }
        }
    }

    private fun savePosition() {
        viewModelScope.launch {
            try {
                apiService.savePosition()
            } catch (e: Exception) {
                // Silently fail
            }
        }
    }

    fun gotoTarget(targetName: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            try {
                val response = apiService.gotoTarget(targetName)
                if (response.isSuccessful) {
                    _status.value = _status.value.copy(currentTarget = targetName)
                } else {
                    _errorMessage.value = "Failed to slew to $targetName"
                }
            } catch (e: Exception) {
                _errorMessage.value = "Error: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun startTracking() {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            try {
                val response = apiService.startTracking()
                if (response.isSuccessful) {
                    _status.value = _status.value.copy(isTracking = true)
                } else {
                    _errorMessage.value = "Failed to start tracking"
                }
            } catch (e: Exception) {
                _errorMessage.value = "Error: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun stopTracking() {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            try {
                val response = apiService.stopTracking()
                if (response.isSuccessful) {
                    _status.value = _status.value.copy(isTracking = false)
                } else {
                    _errorMessage.value = "Failed to stop tracking"
                }
            } catch (e: Exception) {
                _errorMessage.value = "Error: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun stopMovement() {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            try {
                val response = apiService.stopMovement()
                if (!response.isSuccessful) {
                    _errorMessage.value = "Failed to stop movement"
                }
            } catch (e: Exception) {
                _errorMessage.value = "Error: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun adjustAzimuth(direction: Int) {
        viewModelScope.launch {
            _errorMessage.value = null
            try {
                val response = apiService.adjustAzimuth(AdjustRequest(direction))
                if (!response.isSuccessful) {
                    _errorMessage.value = "Failed to adjust azimuth"
                }
            } catch (e: Exception) {
                _errorMessage.value = "Error: ${e.message}"
            }
        }
    }

    fun adjustAltitude(direction: Int) {
        viewModelScope.launch {
            _errorMessage.value = null
            try {
                val response = apiService.adjustAltitude(AdjustRequest(direction))
                if (!response.isSuccessful) {
                    _errorMessage.value = "Failed to adjust altitude"
                }
            } catch (e: Exception) {
                _errorMessage.value = "Error: ${e.message}"
            }
        }
    }

    fun syncToPolaris() {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            try {
                val response = apiService.syncToPolaris()
                if (!response.isSuccessful) {
                    _errorMessage.value = "Failed to sync to Polaris"
                }
            } catch (e: Exception) {
                _errorMessage.value = "Error: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    private fun fetchSettings() {
        viewModelScope.launch {
            try {
                val response = apiService.getSettings()
                if (response.isSuccessful) {
                    response.body()?.let { settings ->
                        _trackImmediately.value = settings.track_immediately ?: false
                    }
                }
            } catch (e: Exception) {
                // Silently fail - settings will use default
            }
        }
    }

    fun setTrackImmediately(enabled: Boolean) {
        viewModelScope.launch {
            _errorMessage.value = null
            try {
                val response = apiService.setTrackImmediately(TrackImmediatelyRequest(enabled))
                if (response.isSuccessful) {
                    _trackImmediately.value = enabled
                } else {
                    _errorMessage.value = "Failed to update setting"
                }
            } catch (e: Exception) {
                _errorMessage.value = "Error: ${e.message}"
            }
        }
    }

    fun setNightVisionEnabled(enabled: Boolean) {
        _nightVisionEnabled.value = enabled
    }

    fun clearError() {
        _errorMessage.value = null
    }

    override fun onCleared() {
        super.onCleared()
        statusPollingJob?.cancel()
    }
}
