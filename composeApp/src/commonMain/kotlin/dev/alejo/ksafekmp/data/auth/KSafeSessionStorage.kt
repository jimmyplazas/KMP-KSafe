package dev.alejo.ksafekmp.data.auth

import dev.alejo.core.data.dto.AuthInfoSerializable
import dev.alejo.ksafekmp.data.mappers.toDomain
import dev.alejo.ksafekmp.data.mappers.toSerializable
import dev.alejo.ksafekmp.domain.AuthInfo
import dev.alejo.ksafekmp.domain.SessionStorage
import eu.anifantakis.lib.ksafe.KSafe
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class KSafeSessionStorage(
    private val kSafe: KSafe
) : SessionStorage {

    override fun observeAuthInfo(): Flow<AuthInfo?> {
        return kSafe
            .getFlow<AuthInfoSerializable?>(SecureKeys.AUTH_INFO_KEY, null)
            .map { it?.toDomain() }
    }

    override suspend fun set(authInfo: AuthInfo?) {
        if (authInfo == null) {
            kSafe.delete(SecureKeys.AUTH_INFO_KEY)
        } else {
            kSafe.put(SecureKeys.AUTH_INFO_KEY, authInfo.toSerializable())
        }
    }
}