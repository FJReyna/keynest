package studio.axzet.keynest.features.passwords.domain.usecases
import kotlinx.coroutines.flow.first
import studio.axzet.keynest.features.passwords.domain.models.Password
import studio.axzet.keynest.features.passwords.domain.repository.PasswordRepository
import java.time.LocalDateTime
import javax.inject.Inject

class InitializeDataUseCase @Inject constructor(
    private val repository: PasswordRepository
) {
    suspend operator fun invoke() {
        val existingPasswords: List<Password> = repository.getAllPasswords().first()

        if (existingPasswords.isEmpty()) {
            val samplePasswords = listOf(
                Password(
                    title = "Random website",
                    username = "user",
                    password = "password",
                    website = "randomwebsite.com",
                    notes = "This is a sample password",
                    isFavorite = false,
                    createdAt = LocalDateTime.now().minusDays(2)
                ),
                Password(
                    title = "Netflix",
                    username = "mail",
                    password = "MiPassword123!",
                    website = "netflix.com",
                    notes = "Cuenta principal de Netflix",
                    isFavorite = false,
                ),
                Password(
                    title = "Amazon",
                    username = "mail.domain",
                    password = "MiPassword123!",
                    website = "amazon.com",
                    notes = "Cuenta principal de Amazon",
                    isFavorite = true,
                    createdAt = LocalDateTime.now().minusDays(15)
                ),
                Password(
                    title = "Facebook",
                    username = "usuario123",
                    password = "MiPassword123!",
                    website = "facebook.com",
                    notes = "Cuenta principal de Facebook",
                    isFavorite = false,
                    createdAt = LocalDateTime.now().minusDays(10)
                ),
                Password(
                    title = "Gmail",
                    username = "mi.email@gmail.com",
                    password = "MiPassword123!",
                    website = "gmail.com",
                    notes = "Cuenta principal de correo",
                    isFavorite = true,
                    createdAt = LocalDateTime.now().minusDays(5)
                ),
                Password(
                    title = "GitHub",
                    username = "miusuario",
                    password = "GitHub2024!",
                    website = "github.com",
                    notes = "Repositorios de código",
                    isFavorite = false,
                    createdAt = LocalDateTime.now().minusDays(2)
                )
            )

            samplePasswords.forEach { password ->
                repository.insertPassword(password)
            }
        }
    }
}