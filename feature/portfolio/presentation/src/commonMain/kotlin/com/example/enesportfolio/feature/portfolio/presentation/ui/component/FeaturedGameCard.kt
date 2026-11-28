package com.example.enesportfolio.feature.portfolio.presentation.ui.component

import androidx.compose.animation.Crossfade
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.hoverable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.enesportfolio.core.designsystem.component.ChipRow
import com.example.enesportfolio.core.designsystem.theme.Palette
import com.example.enesportfolio.core.model.FeaturedGame
import com.example.enesportfolio.feature.portfolio.presentation.generated.resources.Res
import com.example.enesportfolio.feature.portfolio.presentation.generated.resources.blobeat_1_intro
import com.example.enesportfolio.feature.portfolio.presentation.generated.resources.blobeat_2_festival
import com.example.enesportfolio.feature.portfolio.presentation.generated.resources.blobeat_3_chickens
import com.example.enesportfolio.feature.portfolio.presentation.generated.resources.blobeat_4_horror
import com.example.enesportfolio.feature.portfolio.presentation.generated.resources.blobeat_5_arcade
import com.example.enesportfolio.feature.portfolio.presentation.generated.resources.blobeat_icon
import com.example.enesportfolio.feature.portfolio.presentation.generated.resources.karo_1_intro
import com.example.enesportfolio.feature.portfolio.presentation.generated.resources.karo_2_gameplay
import com.example.enesportfolio.feature.portfolio.presentation.generated.resources.karo_3_themes
import com.example.enesportfolio.feature.portfolio.presentation.generated.resources.karo_icon
import kotlinx.coroutines.delay
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

private val CardShape = RoundedCornerShape(22.dp)
private val ShotShape = RoundedCornerShape(14.dp)
private val ThumbShape = RoundedCornerShape(8.dp)
private val IconShape = RoundedCornerShape(14.dp)
private const val SCREENSHOT_ASPECT = 1920f / 864f
private const val AUTO_ADVANCE_MS = 3200L
private const val CROSSFADE_MS = 520

private class GameGallery(
    val icon: DrawableResource,
    val screenshots: List<DrawableResource>,
)

private fun galleryFor(id: String): GameGallery? = when (id) {
    "blobeat" -> GameGallery(
        icon = Res.drawable.blobeat_icon,
        screenshots = listOf(
            Res.drawable.blobeat_1_intro,
            Res.drawable.blobeat_2_festival,
            Res.drawable.blobeat_3_chickens,
            Res.drawable.blobeat_4_horror,
            Res.drawable.blobeat_5_arcade,
        ),
    )
    "karo" -> GameGallery(
        icon = Res.drawable.karo_icon,
        screenshots = listOf(
            Res.drawable.karo_1_intro,
            Res.drawable.karo_2_gameplay,
            Res.drawable.karo_3_themes,
        ),
    )
    else -> null
}

@Composable
internal fun FeaturedGameCard(
    game: FeaturedGame,
    onOpenLink: (String) -> Unit,
    modifier: Modifier = Modifier,
    compact: Boolean = false,
) {
    val gallery = remember(game.id) { galleryFor(game.id) } ?: return
    val accent = Palette.Gold
    val interactionSource = remember { MutableInteractionSource() }
    val hovered by interactionSource.collectIsHoveredAsState()
    val borderColor by animateColorAsState(accent.copy(alpha = if (hovered) 0.5f else 0.28f))
    var page by remember(game.id) { mutableIntStateOf(0) }

    LaunchedEffect(hovered, gallery.screenshots.size) {
        if (hovered || gallery.screenshots.size <= 1) return@LaunchedEffect
        while (true) {
            delay(AUTO_ADVANCE_MS)
            page = (page + 1) % gallery.screenshots.size
        }
    }

    BoxWithConstraints(
        modifier = modifier
            .fillMaxWidth()
            .clip(CardShape)
            .background(accent.copy(alpha = 0.07f))
            .border(1.dp, borderColor, CardShape)
            .hoverable(interactionSource)
            .then(
                if (game.url.isNotBlank()) {
                    Modifier.clickable(role = Role.Button, onClick = { onOpenLink(game.url) })
                } else {
                    Modifier
                },
            ),
    ) {
        val stacked = compact || maxWidth < PortfolioLayout.StackBreakpoint
        if (stacked) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp),
            ) {
                ScreenshotGallery(gallery = gallery, page = page, onSelect = { page = it })
                GameDetails(game = game, gallery = gallery, accent = accent)
            }
        } else {
            Row(
                modifier = Modifier.padding(20.dp),
                horizontalArrangement = Arrangement.spacedBy(28.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                ScreenshotGallery(
                    gallery = gallery,
                    page = page,
                    onSelect = { page = it },
                    modifier = Modifier.weight(1.45f),
                )
                GameDetails(
                    game = game,
                    gallery = gallery,
                    accent = accent,
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}

@Composable
private fun ScreenshotGallery(
    gallery: GameGallery,
    page: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(SCREENSHOT_ASPECT)
                .clip(ShotShape)
                .background(Color(0xFF121116))
                .border(1.dp, Color.White.copy(alpha = 0.14f), ShotShape),
        ) {
            Crossfade(
                targetState = page,
                animationSpec = tween(CROSSFADE_MS),
                label = "featuredGameScreenshot",
            ) { index ->
                Image(
                    painter = painterResource(gallery.screenshots[index]),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop,
                )
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            gallery.screenshots.forEachIndexed { index, shot ->
                val selected = index == page
                Image(
                    painter = painterResource(shot),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .weight(1f)
                        .aspectRatio(SCREENSHOT_ASPECT)
                        .clip(ThumbShape)
                        .border(
                            width = if (selected) 2.dp else 1.dp,
                            color = if (selected) Palette.Gold else Color.White.copy(alpha = 0.14f),
                            shape = ThumbShape,
                        )
                        .clickable(role = Role.Tab, onClick = { onSelect(index) }),
                )
            }
        }
    }
}

@Composable
private fun GameDetails(
    game: FeaturedGame,
    gallery: GameGallery,
    accent: Color,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(14.dp)) {
            Image(
                painter = painterResource(gallery.icon),
                contentDescription = null,
                modifier = Modifier
                    .size(58.dp)
                    .clip(IconShape)
                    .border(1.dp, Color.White.copy(alpha = 0.2f), IconShape),
            )
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = game.title,
                    style = MaterialTheme.typography.headlineMedium.copy(fontSize = if (game.title.length > 10) 24.sp else 30.sp),
                    color = Palette.Ink,
                )
                Text(
                    text = game.tagline,
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 13.sp),
                    color = Palette.Muted,
                )
            }
        }
        if (game.status.isNotBlank()) StatusBadge(text = game.status, accent = accent)
        Text(
            text = game.description,
            style = MaterialTheme.typography.bodyMedium,
            color = Palette.Ink.copy(alpha = 0.9f),
        )
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            game.highlights.forEach { highlight ->
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Box(
                        modifier = Modifier
                            .padding(top = 8.dp)
                            .size(6.dp)
                            .clip(CircleShape)
                            .background(accent),
                    )
                    Text(
                        text = highlight,
                        style = MaterialTheme.typography.bodySmall.copy(fontSize = 14.sp),
                        color = Palette.Ink.copy(alpha = 0.82f),
                    )
                }
            }
        }
        ChipRow(
            chips = game.tags,
            chipBackground = accent.copy(alpha = 0.14f),
            chipBorder = accent.copy(alpha = 0.32f),
            chipText = Palette.Ink,
        )
    }
}

@Composable
private fun StatusBadge(text: String, accent: Color) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(accent.copy(alpha = 0.14f))
            .border(1.dp, accent.copy(alpha = 0.4f), RoundedCornerShape(50))
            .padding(horizontal = 12.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(accent),
        )
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp),
            color = accent,
        )
    }
}
