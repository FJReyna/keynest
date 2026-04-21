package studio.axzet.keynest.features.passwords.domain.usecases

import studio.axzet.keynest.features.passwords.domain.repository.PasswordRepository
import javax.inject.Inject

class GetAllPasswordsUseCase @Inject constructor(
    private val repository: PasswordRepository
) {
    operator fun invoke() = repository.getAllPasswords()
}