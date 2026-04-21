package studio.axzet.keynest.features.passwords.presentation.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun FilterChips(selectedFilter: FilterType, onFilterChange: (FilterType) -> Unit) {
    ScrollableTabRow(
        selectedTabIndex = selectedFilter.ordinal,
        edgePadding = 16.dp,
        indicator = { tabPositions -> },
        modifier = Modifier.fillMaxWidth()
    ) {
        FilterType.entries.forEach { filter ->
            FilterChip(
                modifier = Modifier.padding(8.dp),
                selected = selectedFilter == filter,
                onClick = { onFilterChange(filter) },
                label = { Text(text = filter.name) },
            )
        }
    }
}

enum class FilterType {
                      ALL,
    FAVORITES,
    LOGINS,
    CARDS,
}