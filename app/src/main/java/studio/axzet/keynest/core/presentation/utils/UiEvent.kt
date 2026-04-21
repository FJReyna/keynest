package studio.axzet.keynest.core.presentation.utils

sealed class UiEvent {
    data class ShowSnackbar(val message: String) : UiEvent()
    data object NavigateUp : UiEvent()
    data class Navigate(val route: String) : UiEvent()
}