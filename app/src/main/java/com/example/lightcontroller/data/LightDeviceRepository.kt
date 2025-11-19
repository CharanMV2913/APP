package com.example.lightcontroller.data

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class LightDeviceRepository {

    private val _devices = MutableStateFlow<List<LightDevice>>(
        // Start with a sample device for demonstration
        listOf(
            LightDevice(name = "Living Room", ipAddress = "192.168.1.101"),
            LightDevice(name = "Bedroom", ipAddress = "192.168.1.102", isOn = true)
        )
    )
    val devices: StateFlow<List<LightDevice>> = _devices.asStateFlow()

    fun updateDeviceState(deviceId: String, isOn: Boolean) {
        _devices.update { currentDevices ->
            currentDevices.map {
                if (it.id == deviceId) {
                    it.copy(isOn = isOn)
                } else {
                    it
                }
            }
        }
    }

    fun addDevice(name: String, ipAddress: String) {
        _devices.update { currentDevices ->
            currentDevices + LightDevice(name = name, ipAddress = ipAddress)
        }
    }
    
    fun getDevice(deviceId: String): LightDevice? {
        return _devices.value.find { it.id == deviceId }
    }
}
