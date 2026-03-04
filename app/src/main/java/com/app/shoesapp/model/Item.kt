package com.app.shoesapp.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Item(
    val nombre: String,
    val urlImagen: String,
    val precio: Double
) : Parcelable
