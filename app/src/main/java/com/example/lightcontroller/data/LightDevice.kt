package com.example.lightcontroller.data

import java.util.UUID

data class LightDevice(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val ipAddress: String,
    val isOn: Boolean = false
)
