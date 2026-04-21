package studio.axzet.keynest.features.passwords.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow
import studio.axzet.keynest.features.passwords.data.local.entities.PasswordEntity
import java.time.LocalDateTime

@Dao
interface PasswordDao {
    @Query("SELECT * FROM passwords ORDER BY updatedAt DESC")
    fun getAllPasswords(): Flow<List<PasswordEntity>>

    @Query("SELECT * FROM passwords WHERE isFavorite = 1 ORDER BY updatedAt DESC")
    fun getFavoritePasswords(): Flow<List<PasswordEntity>>

    @Query("SELECT * FROM passwords WHERE id = :id")
    suspend fun getPasswordById(id: Long): PasswordEntity?

    @Query("""
        SELECT * FROM passwords 
        WHERE title LIKE :query
        OR website LIKE :query
        OR username LIKE :query
        ORDER BY updatedAt DESC
    """)
    fun searchPasswords(query: String): Flow<List<PasswordEntity>>

    @Insert(onConflict = androidx.room.OnConflictStrategy.REPLACE)
    suspend fun insertPassword(password: PasswordEntity): Long

    @Update
    suspend fun updatePassword(password: PasswordEntity)

    @Delete
    suspend fun deletePassword(password: PasswordEntity)

    @Query("UPDATE passwords SET isFavorite = :isFavorite WHERE id = :id")
    suspend fun updateFavoriteStatus(id: Long, isFavorite: Boolean)

    @Query("UPDATE passwords SET lastUsedAt = :lastUsed WHERE id = :id")
    suspend fun updateLastUsed(id: Long, lastUsed: LocalDateTime)
}