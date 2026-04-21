package studio.axzet.keynest.features.passwords.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import studio.axzet.keynest.R
import studio.axzet.keynest.features.passwords.domain.models.Password
import studio.axzet.keynest.features.passwords.presentation.component.EmptyPasswordsComponent
import studio.axzet.keynest.features.passwords.presentation.component.LoadingComponent
import studio.axzet.keynest.features.passwords.presentation.component.PasswordItemComponent
import studio.axzet.keynest.features.passwords.presentation.component.PasswordSearchBar
import studio.axzet.keynest.features.passwords.presentation.viewmodels.PasswordListViewModel
import studio.axzet.keynest.core.presentation.ui.theme.KeyNestTheme
import studio.axzet.keynest.features.passwords.presentation.component.FilterChips
import studio.axzet.keynest.features.passwords.presentation.component.FilterType
import java.time.LocalDateTime

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PasswordListScreen(
    modifier: Modifier = Modifier,
    viewModel: PasswordListViewModel = hiltViewModel(),
    onPasswordClick: (Password) -> Unit = {},
    onAddPasswordClick: () -> Unit = {},
    onSearchClick: () -> Unit = {}
) {

    var selectedFilter by remember { mutableStateOf(FilterType.ALL) }

    val uiState by viewModel.uiState.collectAsState()

    val filteredPasswords = remember(uiState.searchQuery, uiState.passwords) {
        if (uiState.searchQuery.isEmpty()) {
            uiState.passwords
        } else {
            uiState.passwords.filter { password ->
                password.title.contains(uiState.searchQuery, ignoreCase = true) ||
                        password.username.contains(uiState.searchQuery, ignoreCase = true) ||
                        password.website?.contains(uiState.searchQuery, ignoreCase = true) == true
            }
        }
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddPasswordClick,
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add password"
                )
            }
        }
    ) { paddingValues ->

        Box(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when {
                uiState.isLoading -> {
                    LoadingComponent(
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                filteredPasswords.isEmpty() && uiState.searchQuery.isNotEmpty() -> {
                    EmptySearchResultsComponent(
                        searchQuery = uiState.searchQuery,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                filteredPasswords.isEmpty() -> {
                    EmptyPasswordsComponent(
                        onAddPasswordClick = onAddPasswordClick,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        val favoritePasswords = filteredPasswords.filter { it.isFavorite }

                        item {
                            PasswordSearchBar(
                                query = uiState.searchQuery,
                                onQueryChange = { viewModel.searchPasswords(it) },
                                onCloseSearch = {
                                    viewModel.searchPasswords("")
                                },
                                modifier = Modifier.fillMaxWidth()
                            )
                        }

                        item {
                            FilterChips(
                                selectedFilter = selectedFilter,
                                onFilterChange = { selectedFilter = it }
                            )
                        }

                        if (favoritePasswords.isNotEmpty() && uiState.searchQuery.isEmpty()) {
                            item {
                                Text(
                                    text = stringResource(R.string.favorites),
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.padding(vertical = 8.dp)
                                )
                            }

                            items(favoritePasswords.size) { index ->
                                PasswordItemComponent(
                                    password = favoritePasswords[index],
                                    onClick = { onPasswordClick(favoritePasswords[index]) },
                                    onFavoriteClick = {  },
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }

                            item {
                                Text(
                                    text = stringResource(R.string.all_passwords),
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.padding(vertical = 8.dp, horizontal = 16.dp)
                                )
                            }
                        }

                        val regularPasswords = if (uiState.searchQuery.isEmpty()) {
                            filteredPasswords.filter { !it.isFavorite }
                        } else {
                            filteredPasswords
                        }

                        items(regularPasswords.size) { index ->
                            PasswordItemComponent(
                                password = regularPasswords[index],
                                onClick = { onPasswordClick(regularPasswords[index]) },
                                onFavoriteClick = { /* Handle favorite toggle */ },
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                        item {
                            Spacer(modifier = Modifier.height(80.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun EmptySearchResultsComponent(
    searchQuery: String,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.padding(32.dp)
    ) {
        Text(
            text = "🔍",
            style = MaterialTheme.typography.displayMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "No se encontraron resultados",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onSurface
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "No hay contraseñas que coincidan con \"$searchQuery\"",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PasswordListScreenPreview() {
    KeyNestTheme {
        PasswordListScreen()
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PasswordListScreenFullPreview() {
    KeyNestTheme {
        PasswordListScreen()
    }
}