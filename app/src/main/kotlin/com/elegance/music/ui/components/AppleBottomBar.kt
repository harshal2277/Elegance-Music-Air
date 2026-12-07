package com.elegance.music.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.LibraryMusic
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.elegance.music.ui.theme.LocalMonochrome
import com.elegance.music.ui.theme.LocalUiScale

object AppRoute {
    const val HOME = "home"
    const val SEARCH = "search"
    const val LIBRARY = "library"
    const val PLAYLISTS = "playlists"
    const val ACCOUNT = "login"
    const val SETTINGS = "settings"
}

/**
 * Flat opaque edge-to-edge Air bottom bar with squared tabs and active top rule
 * (zero floating capsules, zero alpha transparency, zero shadows).
 */
@Composable
fun AppleBottomBar(
    currentRoute: String,
    playlistsActive: Boolean = false,
    onSelectHome: () -> Unit,
    onSelectLibrary: () -> Unit,
    onOpenPlaylists: () -> Unit,
    onOpenSearch: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val mono = LocalMonochrome.current
    val scale = LocalUiScale.current.coerceIn(0.88f, 1.18f)

    Column(
        modifier = modifier.fillMaxWidth().background(mono.surface),
    ) {
        HorizontalDivider(thickness = 0.8.dp, color = mono.hairline)
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            AirTabItem(
                label = "Home",
                icon = Icons.Rounded.Home,
                selected = !playlistsActive && currentRoute == AppRoute.HOME,
                scale = scale,
                onClick = onSelectHome,
                modifier = Modifier.weight(1f),
            )
            AirTabItem(
                label = "Search",
                icon = Icons.Rounded.Search,
                selected = !playlistsActive && currentRoute == AppRoute.SEARCH,
                scale = scale,
                onClick = onOpenSearch,
                modifier = Modifier.weight(1f),
            )
            AirTabItem(
                label = "Library",
                icon = Icons.Rounded.LibraryMusic,
                selected = playlistsActive || currentRoute == AppRoute.LIBRARY || currentRoute == AppRoute.PLAYLISTS,
                scale = scale,
                onClick = onSelectLibrary,
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun AirTabItem(
    label: String,
    icon: ImageVector,
    selected: Boolean,
    scale: Float,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val mono = LocalMonochrome.current
    Column(
        modifier =
            modifier
                .clickable(onClick = onClick)
                .background(if (selected) mono.surfaceElevated else mono.surface),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .height(2.dp)
                    .background(if (selected) mono.inkPrimary else mono.surface),
        )
        Column(
            modifier = Modifier.padding(vertical = 7.dp * scale, horizontal = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = if (selected) mono.inkPrimary else mono.inkSecondary,
                modifier = Modifier.size(18.dp * scale),
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                color = if (selected) mono.inkPrimary else mono.inkSecondary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}
