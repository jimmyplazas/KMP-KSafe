package dev.alejo.ksafekmp.domain

import kotlinx.coroutines.flow.Flow

interface SessionStorage {
    fun observeAuthInfo(): Flow<AuthInfo?>
    suspend fun set(authInfo: AuthInfo?)
}