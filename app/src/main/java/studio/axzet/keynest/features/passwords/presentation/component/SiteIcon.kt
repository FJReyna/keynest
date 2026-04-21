package studio.axzet.keynest.features.passwords.presentation.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import kotlin.math.abs

@Composable
fun SiteIcon(site: String?, title: String, modifier: Modifier = Modifier) {
    var loadFailed by remember { mutableStateOf(false) }

    if (!loadFailed) {
        AsyncImage(
            model = "https://www.google.com/s2/favicons?domain=$site&sz=64",
            contentDescription = null,
            modifier = Modifier.size(32.dp),
            onError = { loadFailed = true },
            contentScale = ContentScale.Crop
        )
    } else {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(
                    getAvatarColor(title),
                    CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = title.firstOrNull()?.uppercase() ?: "?",
                style = MaterialTheme.typography.titleMedium,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun getAvatarColor(title: String): Color {
    val colors = listOf(
        Color(0xFF6200EE),
        Color(0xFF3700B3),
        Color(0xFF03DAC6),
        Color(0xFF018786),
        Color(0xFFFF6F00),
        Color(0xFFE65100),
        Color(0xFF2196F3),
        Color(0xFF0D47A1),
        Color(0xFF4CAF50),
        Color(0xFF1B5E20),
    )

    val index = abs(title.hashCode()) % colors.size
    return colors[index]
}