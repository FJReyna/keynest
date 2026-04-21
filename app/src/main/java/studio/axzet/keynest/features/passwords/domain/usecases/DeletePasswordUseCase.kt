package studio.axzet.keynest.features.passwords.domain.usecases

import studio.axzet.keynest.features.passwords.domain.models.Password
import studio.axzet.keynest.features.passwords.domain.repository.PasswordRepository
import javax.inject.Inject

class DeletePasswordUseCase @Inject constructor(
    val repository: PasswordRepository
) {
    suspend operator fun invoke(password: Password) = repository.deletePassword(password)
}