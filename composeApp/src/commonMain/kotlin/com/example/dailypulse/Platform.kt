package com.example.dailypulse

import androidx.compose.ui.graphics.drawscope.Stroke

expect class Platform {
    val osName: String
    val osVersion: String
    val deviceModel:String
    val density: Int

    fun logSystemInfo()
    // commonMain
    fun getPlatform(): Platform


}

