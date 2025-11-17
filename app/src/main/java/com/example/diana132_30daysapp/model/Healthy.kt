package com.example.diana132_30daysapp.model


import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Healthy(
    @StringRes val nameRes: Int,
    @StringRes val descriptionRes: Int,
    @DrawableRes val imageRes: Int
)
