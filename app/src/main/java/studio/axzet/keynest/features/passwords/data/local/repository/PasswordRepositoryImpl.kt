package studio.axzet.keynest.features.passwords.data.local.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import studio.axzet.keynest.features.passwords.data.local.dao.PasswordDao
import studio.axzet.keynest.features.passwords.data.local.mappers.toEntity
import studio.axzet.keynest.features.passwords.data.local.mappers.toModel
import studio.axzet.keynest.features.passwords.domain.models.Password
import studio.axzet.keynest.features.passwords.domain.repository.PasswordRepository
import java.time.LocalDateTime
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PasswordRepositoryImpl @Inject constructor(
    private val passwordDao: PasswordDao
) : PasswordRepository {
    override fun getAllPasswords(): Flow<List<Password>> {
        return passwordDao.getAllPasswords().map { entities ->
            entities.map { it.toModel() }
        }
    }

    override fun getFavoritePasswords(): Flow<List<Password>> {
        return passwordDao.getFavoritePasswords().map { entities ->
            entities.map { it.toModel() }
        }
    }

    override fun searchPasswords(query: String): Flow<List<Password>> {
        return passwordDao.searchPasswords(query).map { entities ->
            entities.map { it.toModel() }
        }
    }

    override suspend fun getPasswordById(id: Long): Password? {
        return passwordDao.getPasswordById(id)?.toModel()
    }

    override suspend fun insertPassword(password: Password) {
        passwordDao.insertPassword(password.toEntity())
    }

    override suspend fun updatePassword(password: Password) {
        passwordDao.updatePassword(password.toEntity())
    }

    override suspend fun deletePassword(password: Password) {
        passwordDao.deletePassword(password.toEntity())
    }

    override suspend fun updateFavoriteStatus(id: Long, isFavorite: Boolean) {
        passwordDao.updateFavoriteStatus(id, isFavorite)
    }

    override suspend fun updateLastUsed(id: Long, lastUsed: LocalDateTime) {
        passwordDao.updateLastUsed(id, lastUsed)
    }

}