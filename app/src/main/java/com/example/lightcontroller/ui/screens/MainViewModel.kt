package com.example.lightcontroller.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lightcontroller.data.LightDevice
import com.example.lightcontroller.data.LightDeviceRepository
import com.example.lightcontroller.data.remote.EspApiService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

// Represents the state of the UI
data class MainUiState(
    val devices: List<LightDevice> = emptyList(),
    val isLoading: Set<String> = emptySet(), // Contains IDs of devices being updated
    val error: String? = null
)

class MainViewModel : ViewModel() {

    private val repository = LightDeviceRepository()
    private val _isLoading = MutableStateFlow<Set<String>>(emptySet())
    private val _error = MutableStateFlow<String?>(null)

    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            combine(repository.devices, _isLoading, _error) { devices, loading, error ->
                MainUiState(
                    devices = devices,
                    isLoading = loading,
                    error = error
                )
            }.collect {
                _uiState.value = it
            }
        }
    }

    fun onToggleLight(device: LightDevice, isOn: Boolean) {
        viewModelScope.launch {
            // Add device to loading set
            _isLoading.value += device.id
            _error.value = null

            val result = if (isOn) {
                EspApiService.turnOn(device.ipAddress)
            } else {
                EspApiService.turnOff(device.ipAddress)
            }

            result.onSuccess {
                repository.updateDeviceState(device.id, isOn)
            }.onFailure {
                _error.value = "Failed to update '${device.name}': ${it.message}"
            }

            // Remove device from loading set
            _isLoading.value -= device.id
        }
    }
}
