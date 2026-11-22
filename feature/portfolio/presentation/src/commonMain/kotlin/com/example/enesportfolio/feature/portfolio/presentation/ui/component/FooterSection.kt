package com.example.enesportfolio.feature.portfolio.presentation.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.hoverable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.enesportfolio.core.designsystem.theme.Palette
import com.example.enesportfolio.core.model.Links
import com.example.enesportfolio.core.model.PortfolioCopy

@Composable
internal fun FooterSection(
    copy: PortfolioCopy,
    onOpenLink: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {
        Text(
            text = copy.footerFocus,
            style = MaterialTheme.typography.bodyMedium,
            color = Palette.Muted,
        )
        Text(
            text = "© Copyright 2026. Made by enesselcukk",
            style = MaterialTheme.typography.labelSmall,
        )
        Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
            FooterLink("GitHub") { onOpenLink(Links.GitHub) }
            FooterLink("LinkedIn") { onOpenLink(Links.LinkedIn) }
        }
        // Yasal bağlantılar: daha küçük ve sakin, ince bir çizgiyle ayrılmış
        Box(
            Modifier
                .width(48.dp)
                .height(1.dp)
                .background(Palette.Line),
        )
        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            LegalLink(copy.footerKaroPrivacy) { onOpenLink(Links.KaroPrivacy) }
            Text(text = "·", style = MaterialTheme.typography.labelSmall, color = Palette.Muted)
            LegalLink("app-ads.txt") { onOpenLink(Links.AppAds) }
        }
    }
}

@Composable
private fun LegalLink(
    label: String,
    onClick: () -> Unit,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val hovered by interactionSource.collectIsHoveredAsState()
    Text(
        text = label,
        modifier = Modifier
            .hoverable(interactionSource)
            .clickable(onClick = onClick),
        style = MaterialTheme.typography.labelSmall.copy(fontSize = 12.5.sp, letterSpacing = 0.3.sp),
        color = if (hovered) Palette.Ink else Palette.Muted,
    )
}

@Composable
private fun FooterLink(
    label: String,
    onClick: () -> Unit,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val hovered by interactionSource.collectIsHoveredAsState()
    Text(
        text = label,
        modifier = Modifier
            .hoverable(interactionSource)
            .clickable(onClick = onClick),
        style = MaterialTheme.typography.bodySmall.copy(fontSize = 14.7.sp),
        color = if (hovered) Palette.Ink else Palette.Mint,
    )
}
