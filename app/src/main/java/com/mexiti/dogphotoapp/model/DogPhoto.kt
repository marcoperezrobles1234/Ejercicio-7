package com.mexiti.dogphotoapp.model

import kotlinx.serialization.Serializable

@Serializable
data class DogPhoto(
    // Es mejor usar Long para tamaños en bytes para evitar desbordamientos
    val fileSizeBytes: Long,
    val url: String
)