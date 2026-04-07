package com.example.luontopeli.data.remote.firebase

import java.util.UUID


class AuthManager {
    private val localUserId: String = UUID.randomUUID().toString()

    val currentUserId: String
        get() = localUserId

    val isSignedIn: Boolean
        get() = true

    suspend fun signInAnonymously(): Result<String> {
        return Result.success(localUserId)
    }

    fun signOut() {

    }
}
