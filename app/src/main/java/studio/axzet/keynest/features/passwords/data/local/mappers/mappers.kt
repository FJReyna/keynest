package studio.axzet.keynest.features.passwords.data.local.mappers

import studio.axzet.keynest.features.passwords.data.local.entities.PasswordEntity
import studio.axzet.keynest.features.passwords.domain.models.Password

fun PasswordEntity.toModel(): Password {
    return Password(
        id = id,
        title = title,
        username = username,
        password = password,
        website = website,
        notes = notes,
        categoryId = categoryId,
        isFavorite = isFavorite,
        createdAt = createdAt,
        updatedAt = updatedAt,
        lastUsedAt = lastUsedAt
    )
}

fun Password.toEntity(): PasswordEntity {
    return PasswordEntity(
        id = id,
        title = title,
        username = username,
        password = password,
        website = website,
        notes = notes,
        categoryId = categoryId,
        isFavorite = isFavorite,
        createdAt = createdAt,
        updatedAt = updatedAt,
        lastUsedAt = lastUsedAt
    )
}