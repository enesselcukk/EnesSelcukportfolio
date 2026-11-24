package com.example.enesportfolio.feature.portfolio.presentation.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.enesportfolio.core.designsystem.component.OverlineText
import com.example.enesportfolio.core.designsystem.component.SectionTitle
import com.example.enesportfolio.core.model.FeaturedGame
import com.example.enesportfolio.core.model.PortfolioContent
import com.example.enesportfolio.core.model.ProjectItem
import com.example.enesportfolio.feature.portfolio.presentation.ui.PersonalProjectCard

@Composable
internal fun WorkSection(
    content: PortfolioContent,
    languageCode: String,
    onOpenLink: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        OverlineText(content.copy.prodOverline, languageCode = languageCode)
        SectionTitle(content.copy.prodTitle, modifier = Modifier.padding(top = 5.dp, bottom = 16.dp))
        ProjectGrid(projects = content.productionProjects, onOpenLink = onOpenLink)
        OverlineText(
            content.copy.persOverline,
            languageCode = languageCode,
            modifier = Modifier.padding(top = 32.dp),
        )
        SectionTitle(content.copy.persTitle, modifier = Modifier.padding(top = 5.dp, bottom = 16.dp))
        ProjectGrid(projects = content.personalProjects, onOpenLink = onOpenLink, columns = 2)
        if (content.featuredGames.isNotEmpty()) {
            // Kişisel > KMP / CMP'nin altında: Oyunlar · Kendi işim, stüdyo oyunları yan yana
            SectionTitle(content.copy.studioTitle, modifier = Modifier.padding(top = 32.dp, bottom = 16.dp))
            GameGrid(games = content.featuredGames, onOpenLink = onOpenLink)
        }
    }
}

@Composable
private fun GameGrid(
    games: List<FeaturedGame>,
    onOpenLink: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    BoxWithConstraints(modifier = modifier.fillMaxWidth()) {
        val stacked = maxWidth < PortfolioLayout.StackBreakpoint
        if (stacked) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                games.forEach { game -> FeaturedGameCard(game = game, onOpenLink = onOpenLink, compact = true) }
            }
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                games.chunked(2).forEach { row ->
                    // IntrinsicSize kullanılmıyor: kart içindeki BoxWithConstraints intrinsic ölçümü desteklemez
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        row.forEach { game ->
                            FeaturedGameCard(
                                game = game,
                                onOpenLink = onOpenLink,
                                compact = true,
                                modifier = Modifier.weight(1f),
                            )
                        }
                        if (row.size == 1) Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
private fun ProjectGrid(
    projects: List<ProjectItem>,
    onOpenLink: (String) -> Unit,
    columns: Int = 3,
    modifier: Modifier = Modifier,
) {
    BoxWithConstraints(modifier = modifier.fillMaxWidth()) {
        val stacked = maxWidth < PortfolioLayout.StackBreakpoint
        val columnCount = if (stacked) 1 else columns
        val rows = projects.chunked(columnCount)
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            rows.forEach { rowProjects ->
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    rowProjects.forEach { project ->
                        PersonalProjectCard(
                            project = project,
                            onClick = { if (project.url.isNotBlank()) onOpenLink(project.url) },
                            modifier = Modifier.weight(1f),
                        )
                    }
                    repeat(columnCount - rowProjects.size) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}
