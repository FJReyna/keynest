package studio.axzet.keynest.features.passwords.domain.repository

import kotlinx.coroutines.flow.Flow
import studio.axzet.keynest.features.passwords.domain.models.Password
import java.time.LocalDateTime

interface PasswordRepository {
    fun getAllPasswords(): Flow<List<Password>>
    fun getFavoritePasswords(): Flow<List<Password>>
    fun searchPasswords(query: String): Flow<List<Password>>
    suspend fun getPasswordById(id: Long): Password?
    suspend fun insertPassword(password: Password)
    suspend fun updatePassword(password: Password)
    suspend fun deletePassword(password: Password)
    suspend fun updateFavoriteStatus(id: Long, isFavorite: Boolean)
    suspend fun updateLastUsed(id: Long, lastUsed: LocalDateTime)
}