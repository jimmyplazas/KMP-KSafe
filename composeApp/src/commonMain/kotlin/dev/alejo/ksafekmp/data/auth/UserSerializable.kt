package dev.alejo.ksafekmp.data.auth

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserSerializable(
    @SerialName("email") val email: String,
    @SerialName("fullName") val fullName: String,
)
