package com.elegance.music.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountCircle
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.elegance.innertube.models.AlbumItem
import com.elegance.innertube.models.ArtistItem
import com.elegance.innertube.models.PlaylistItem
import com.elegance.innertube.models.SongItem
import com.elegance.innertube.models.YTItem
import com.elegance.innertube.pages.HomePage
import com.elegance.music.data.preferences.UserSession
import com.elegance.music.ui.components.CircularHeaderIconButton
import com.elegance.music.ui.components.HomeLoadingSkeleton
import com.elegance.music.ui.components.MonochromeArtwork
import com.elegance.music.ui.components.MonochromePillButton
import com.elegance.music.ui.components.SectionHeader
import com.elegance.music.ui.components.formatDuration
import com.elegance.music.ui.components.rememberBottomBarClearance
import com.elegance.music.ui.theme.LocalMonochrome
import com.elegance.music.ui.theme.LocalUiScale
import com.elegance.music.ui.viewmodels.HomeUiState

/**
 * Single flat vertical LazyColumn Home view for Elegance Air:
 * zero nested carousels, zero translucent layers, crisp 44dp square thumbnails.
 */
@Composable
fun HomeScreen(
    state: HomeUiState,
    session: UserSession,
    displayName: String = "",
    currentSongId: String?,
    onSelectChip: (HomePage.Chip) -> Unit,
    onRefresh: () -> Unit,
    onPlaySong: (SongItem) -> Unit,
    onPlayFavorites: ((List<SongItem>, Int) -> Unit)? = null,
    onOpenAlbum: (String) -> Unit,
    onOpenPlaylist: (String) -> Unit,
    onOpenArtist: (String) -> Unit,
    onOpenDownloads: () -> Unit = {},
    showQuickTip: Boolean = false,
    onDismissQuickTip: () -> Unit = {},
    onOpenAccount: () -> Unit,
    onOpenSettings: () -> Unit,
) {
    val mono = LocalMonochrome.current
    val bottomClearance = rememberBottomBarClearance()
    val scale = LocalUiScale.current.coerceIn(0.9f, 1.2f)
    val greetingName = displayName.trim().ifBlank { session.accountName.trim() }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(top = 8.dp, bottom = bottomClearance),
    ) {
        item(key = "air_header") {
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                    Text(
                        text = if (greetingName.isNotBlank()) "Elegance Air · $greetingName" else "Elegance Air",
                        style = MaterialTheme.typography.displaySmall,
                        color = mono.inkPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = if (session.isLoggedIn) "Alpha 1 · YouTube Linked" else "Alpha 1 · Lite",
                        style = MaterialTheme.typography.bodyMedium,
                        color = mono.inkSecondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    CircularHeaderIconButton(
                        icon = Icons.Rounded.Download,
                        contentDescription = "Offline Downloads",
                        onClick = onOpenDownloads,
                    )
                    CircularHeaderIconButton(
                        icon = Icons.Rounded.Refresh,
                        contentDescription = "Refresh",
                        onClick = onRefresh,
                    )
                    CircularHeaderIconButton(
                        icon = Icons.Rounded.AccountCircle,
                        contentDescription = if (session.isLoggedIn) "Account" else "Sign In",
                        highlighted = session.isLoggedIn,
                        onClick = onOpenAccount,
                    )
                    CircularHeaderIconButton(
                        icon = Icons.Rounded.Settings,
                        contentDescription = "Settings",
                        onClick = onOpenSettings,
                    )
                }
            }
            HorizontalDivider(thickness = 0.6.dp, color = mono.hairline)
        }

        if (state.chips.isNotEmpty()) {
            item(key = "air_chips") {
                Row(
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState())
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    state.chips.forEach { chip ->
                        val selected = state.selectedChipTitle == chip.title
                        MonochromePillButton(
                            text = chip.title,
                            filled = selected,
                            onClick = { onSelectChip(chip) },
                        )
                    }
                }
            }
        }

        if (state.isLoading && state.sections.isEmpty()) {
            item(key = "home_loading") {
                HomeLoadingSkeleton()
            }
        } else if (state.error != null && state.sections.isEmpty()) {
            val errorMsg = state.error
            item(key = "home_error") {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 28.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Text(
                        text = errorMsg,
                        style = MaterialTheme.typography.bodyMedium,
                        color = mono.inkSecondary,
                        maxLines = 3,
                        overflow = TextOverflow.Ellipsis,
                        textAlign = TextAlign.Center,
                    )
                    MonochromePillButton(text = "Retry", filled = true, onClick = onRefresh)
                }
            }
        } else {
            state.sections.forEachIndexed { sIdx, section ->
                item(key = "header_${sIdx}_${section.title}") {
                    SectionHeader(
                        title = section.title,
                        modifier = Modifier.padding(top = 8.dp),
                    )
                }
                itemsIndexed(
                    items = section.items,
                    key = { iIdx, item -> "row_${sIdx}_${iIdx}_${item.id}" },
                ) { _, item ->
                    AirHomeItemRow(
                        item = item,
                        isPlaying = item is SongItem && item.id == currentSongId,
                        scale = scale,
                        onClick = {
                            when (item) {
                                is SongItem -> onPlaySong(item)
                                is AlbumItem -> onOpenAlbum(item.browseId)
                                is PlaylistItem -> onOpenPlaylist(item.id)
                                is ArtistItem -> onOpenArtist(item.id)
                            }
                        },
                    )
                }
            }
        }
    }
}

@Composable
private fun AirHomeItemRow(
    item: YTItem,
    isPlaying: Boolean,
    scale: Float,
    onClick: () -> Unit,
) {
    val mono = LocalMonochrome.current
    val subtitle =
        when (item) {
            is SongItem -> {
                val artist = item.artists.joinToString(", ") { it.name }.ifBlank { "YouTube Music" }
                val dur = item.duration?.let { " · ${formatDuration(it * 1000L)}" }.orEmpty()
                "$artist$dur"
            }
            is AlbumItem -> item.artists?.joinToString(", ") { it.name }?.ifBlank { "Album" } ?: "Album"
            is PlaylistItem -> item.author?.name ?: "Playlist"
            is ArtistItem -> "Artist"
        }

    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onClick)
                    .padding(horizontal = 16.dp, vertical = 7.dp * scale),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            MonochromeArtwork(
                url = item.thumbnail,
                contentDescription = item.title,
                size = 44.dp * scale,
                cornerRadius = 3.dp,
            )
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = if (isPlaying) FontWeight.Bold else FontWeight.Medium,
                    color = mono.inkPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                if (subtitle.isNotBlank()) {
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodyMedium,
                        color = mono.inkSecondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
            if (item !is SongItem) {
                Icon(
                    imageVector = Icons.Rounded.ChevronRight,
                    contentDescription = null,
                    tint = mono.inkMuted,
                    modifier = Modifier.size(18.dp),
                )
            }
        }
        HorizontalDivider(
            thickness = 0.5.dp,
            color = mono.hairline,
            modifier = Modifier.padding(start = 72.dp),
        )
    }
}
