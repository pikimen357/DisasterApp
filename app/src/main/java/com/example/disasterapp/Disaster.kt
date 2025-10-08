package com.example.disasterapp

import androidx.annotation.DrawableRes

data class Disaster(
    @DrawableRes val disasterIcon: Int = 0,
    val nameDisaster: String = "",
    val disasterType: String = ""
)