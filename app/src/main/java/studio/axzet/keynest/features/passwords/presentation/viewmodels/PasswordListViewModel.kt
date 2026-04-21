package studio.axzet.keynest.features.passwords.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import studio.axzet.keynest.features.passwords.domain.models.Password
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.delay
import javax.inject.Inject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import studio.axzet.keynest.core.presentation.utils.UiEvent
import studio.axzet.keynest.features.passwords.domain.usecases.CopyToClipboardUseCase
import studio.axzet.keynest.features.passwords.domain.usecases.DeletePasswordUseCase
import studio.axzet.keynest.features.passwords.domain.usecases.GetAllPasswordsUseCase
import studio.axzet.keynest.features.passwords.domain.usecases.InitializeDataUseCase

data class PasswordListUiState(
    val passwords: List<Password> = emptyList(),
    val isLoading: Boolean = false,
    val searchQuery: String = "",
    val errorMessage: String?= null
)

@HiltViewModel
class PasswordListViewModel @Inject constructor(
    private val getAllPasswordsUseCase: GetAllPasswordsUseCase,
    private val deletePasswordUseCase: DeletePasswordUseCase,
    private val initializeDataUseCase: InitializeDataUseCase,
    private val copyToClipboardUseCase: CopyToClipboardUseCase
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    private val _isLoading = MutableStateFlow(false)
    private val _errorMessage = MutableStateFlow<String?>(null)

    val uiState: StateFlow<PasswordListUiState> = combine(
        _searchQuery,
        _isLoading,
        _errorMessage,
        getAllPasswordsUseCase()
    ) { searchQuery, isLoading, errorMessage, allPasswords ->

        val filteredPasswords = if (searchQuery.isEmpty()) {
            allPasswords
        } else {
            allPasswords.filter { password: Password ->
                password.title.contains(searchQuery, ignoreCase = true) ||
                        password.username.contains(searchQuery, ignoreCase = true) ||
                        password.website?.contains(searchQuery, ignoreCase = true) == true
            }
        }

        PasswordListUiState(
            passwords = filteredPasswords,
            isLoading = isLoading,
            searchQuery = searchQuery,
            errorMessage = errorMessage
        )

    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = PasswordListUiState()
    )

    private val _uiEvent = Channel<UiEvent>()
    val uiEvent: Flow<UiEvent> = _uiEvent.receiveAsFlow()

    init {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                initializeDataUseCase()
            } catch (e: Exception) {
                _errorMessage.value = e.message
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun searchPasswords(query: String) {
        _searchQuery.value = query
    }

    fun clearSearch() {
        _searchQuery.value = ""
    }

    fun deletePassword(password: Password) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                deletePassword(password)
                _errorMessage.value = null
            } catch (e: Exception) {
                _errorMessage.value = e.message
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun clearError() {
        _errorMessage.value = null
    }
}