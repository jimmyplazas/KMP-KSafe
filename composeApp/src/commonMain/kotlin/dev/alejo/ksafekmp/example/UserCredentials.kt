package dev.alejo.ksafekmp.example

import kotlinx.serialization.Serializable

@Serializable
data class UserCredentials(
    val email: String = "",
    val password: String = ""
)
