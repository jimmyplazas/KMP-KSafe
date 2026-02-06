package dev.alejo.ksafekmp.data.mappers

import dev.alejo.core.data.dto.AuthInfoSerializable
import dev.alejo.ksafekmp.data.auth.UserSerializable
import dev.alejo.ksafekmp.domain.AuthInfo
import dev.alejo.ksafekmp.domain.User

fun AuthInfoSerializable.toDomain(): AuthInfo {
    return AuthInfo(
        accessToken = accessToken,
        refreshToken = refreshToken,
        user = user.toDomain()
    )
}

fun AuthInfo.toSerializable(): AuthInfoSerializable {
    return AuthInfoSerializable(
        accessToken = accessToken,
        refreshToken = refreshToken,
        user = user.toSerializable()
    )
}

fun UserSerializable.toDomain(): User {
    return User(
        email = email,
        fullName = fullName
    )
}

fun User.toSerializable(): UserSerializable {
    return UserSerializable(
        email = email,
        fullName = fullName
    )
}