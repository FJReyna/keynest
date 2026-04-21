package studio.axzet.keynest.features.passwords.domain.models

import java.time.LocalDateTime

data class Password(
    val id: Long = 0,
    val title: String,
    val username: String,
    val password: String,
    val website: String? = null,
    val notes: String? = null,
    val categoryId: Long? = null,
    val isFavorite: Boolean = false,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now(),
    val lastUsedAt: LocalDateTime? = null
)