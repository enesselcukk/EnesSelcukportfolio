package com.example.enesportfolio.feature.portfolio.presentation.ui.component

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.hoverable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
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
import com.example.enesportfolio.feature.portfolio.presentation.generated.resources.squeezoo_1_intro
import com.example.enesportfolio.feature.portfolio.presentation.generated.resources.squeezoo_2_friends
import com.example.enesportfolio.feature.portfolio.presentation.generated.resources.squeezoo_3_collection
import com.example.enesportfolio.feature.portfolio.presentation.generated.resources.squeezoo_icon
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

private val CardShape = RoundedCornerShape(18.dp)
private val IconShape = RoundedCornerShape(10.dp)
private const val SCREENSHOT_ASPECT = 1920f / 864f
private const val SLIDE_MS = 3600
private const val TRANSITION_MS = 480
private const val KEN_BURNS_SCALE = 1.06f

private class GameGallery(
    val icon: DrawableResource,
    val screenshots: List<DrawableResource>,
)

private fun galleryFor(id: String): GameGallery? = when (id) {
    "squeezoo" -> GameGallery(
        icon = Res.drawable.squeezoo_icon,
        screenshots = listOf(
            Res.drawable.squeezoo_1_intro,
            Res.drawable.squeezoo_2_friends,
            Res.drawable.squeezoo_3_collection,
        ),
    )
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

/** Compact studio game card: an auto-playing screenshot reel on top, a short summary below. */
@Composable
internal fun FeaturedGameCard(
    game: FeaturedGame,
    onOpenLink: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val gallery = remember(game.id) { galleryFor(game.id) } ?: return
    val accent = Palette.Gold
    val interactionSource = remember { MutableInteractionSource() }
    val hovered by interactionSource.collectIsHoveredAsState()
    val borderColor by animateColorAsState(accent.copy(alpha = if (hovered) 0.55f else 0.22f))

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(CardShape)
            .background(accent.copy(alpha = 0.05f))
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
        ScreenshotReel(gallery = gallery, paused = hovered, accent = accent)
        Column(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Image(
                    painter = painterResource(gallery.icon),
                    contentDescription = null,
                    modifier = Modifier
                        .size(40.dp)
                        .clip(IconShape)
                        .border(1.dp, Color.White.copy(alpha = 0.18f), IconShape),
                )
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(1.dp)) {
                    Text(
                        text = game.title,
                        style = MaterialTheme.typography.titleMedium.copy(fontSize = 17.sp),
                        color = Palette.Ink,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = game.tagline,
                        style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp),
                        color = Palette.Muted,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
            if (game.status.isNotBlank()) StatusBadge(text = game.status, accent = accent)
            Text(
                text = game.description,
                style = MaterialTheme.typography.bodySmall.copy(fontSize = 13.sp, lineHeight = 19.sp),
                color = Palette.Ink.copy(alpha = 0.84f),
                minLines = 3,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
            )
            ChipRow(
                chips = game.tags,
                chipBackground = accent.copy(alpha = 0.12f),
                chipBorder = accent.copy(alpha = 0.28f),
                chipText = Palette.Ink,
            )
        }
    }
}

@Composable
private fun ScreenshotReel(
    gallery: GameGallery,
    paused: Boolean,
    accent: Color,
) {
    val count = gallery.screenshots.size
    var page by remember(gallery) { mutableIntStateOf(0) }
    val progress = remember(page) { Animatable(0f) }

    LaunchedEffect(page, paused) {
        if (paused || count <= 1) return@LaunchedEffect
        val remaining = ((1f - progress.value) * SLIDE_MS).toInt()
        progress.animateTo(1f, tween(remaining, easing = LinearEasing))
        page = (page + 1) % count
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(SCREENSHOT_ASPECT)
            .background(Color(0xFF121116)),
    ) {
        AnimatedContent(
            targetState = page,
            transitionSpec = {
                (slideInHorizontally(tween(TRANSITION_MS)) { it / 5 } + fadeIn(tween(TRANSITION_MS))) togetherWith
                    fadeOut(tween(TRANSITION_MS))
            },
            label = "gameScreenshotReel",
        ) { index ->
            // Slow Ken Burns zoom on the visible screenshot.
            val zoom = remember { Animatable(1f) }
            LaunchedEffect(Unit) {
                zoom.animateTo(KEN_BURNS_SCALE, tween(SLIDE_MS + TRANSITION_MS, easing = LinearEasing))
            }
            Image(
                painter = painterResource(gallery.screenshots[index]),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer {
                        scaleX = zoom.value
                        scaleY = zoom.value
                    },
            )
        }
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .height(36.dp)
                .background(Brush.verticalGradient(listOf(Color.Transparent, Color.Black.copy(alpha = 0.45f)))),
        )
        if (count > 1) {
            Row(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(5.dp),
            ) {
                repeat(count) { index ->
                    val fill = when {
                        index < page -> 1f
                        index == page -> progress.value
                        else -> 0f
                    }
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(3.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.28f))
                            .clickable(role = Role.Tab, onClick = { page = index }),
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxHeight()
                                .fillMaxWidth(fill)
                                .background(accent),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StatusBadge(text: String, accent: Color) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(accent.copy(alpha = 0.12f))
            .border(1.dp, accent.copy(alpha = 0.35f), RoundedCornerShape(50))
            .padding(horizontal = 10.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Box(
            modifier = Modifier
                .size(6.dp)
                .clip(CircleShape)
                .background(accent),
        )
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
            color = accent,
        )
    }
}
