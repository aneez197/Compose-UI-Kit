package com.composeuikit.core.data.repository

import com.composeuikit.core.data.SampleDataGenerator
import com.composeuikit.core.model.User
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Fake authentication repository for demo purposes.
 */
interface AuthRepository {
    val currentUser: Flow<User?>
    suspend fun login(email: String, password: String): Result<User>
    suspend fun register(name: String, email: String, password: String): Result<User>
    suspend fun verifyOtp(otp: String): Result<Unit>
    suspend fun resetPassword(email: String): Result<Unit>
    suspend fun logout()
}

@Singleton
class FakeAuthRepository @Inject constructor() : AuthRepository {

    private val _currentUser = MutableStateFlow<User?>(null)
    override val currentUser: Flow<User?> = _currentUser.asStateFlow()

    override suspend fun login(email: String, password: String): Result<User> {
        delay(1200)
        return if (email.isNotBlank() && password.length >= 6) {
            val user = SampleDataGenerator.currentUser.copy(email = email)
            _currentUser.value = user
            Result.success(user)
        } else {
            Result.failure(IllegalArgumentException("Invalid credentials"))
        }
    }

    override suspend fun register(name: String, email: String, password: String): Result<User> {
        delay(1500)
        return if (name.isNotBlank() && email.isNotBlank() && password.length >= 6) {
            val user = SampleDataGenerator.currentUser.copy(name = name, email = email)
            _currentUser.value = user
            Result.success(user)
        } else {
            Result.failure(IllegalArgumentException("Registration failed"))
        }
    }

    override suspend fun verifyOtp(otp: String): Result<Unit> {
        delay(800)
        return if (otp.length == 6) Result.success(Unit)
        else Result.failure(IllegalArgumentException("Invalid OTP"))
    }

    override suspend fun resetPassword(email: String): Result<Unit> {
        delay(1000)
        return if (email.isNotBlank()) Result.success(Unit)
        else Result.failure(IllegalArgumentException("Invalid email"))
    }

    override suspend fun logout() {
        _currentUser.value = null
    }
}
