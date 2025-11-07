package com.adam.superheroes.model1

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Hero(
    @StringRes val nameRes: Int,         // R.string.heroX
    @StringRes val descriptionRes: Int,  // R.string.descriptionX
    @DrawableRes val imageRes: Int         // R.drawable.heroX
)
