package id.co.egifcb.peklatour.peklatour.ui.home.section

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.R
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopySurface
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyText
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme
import id.co.egifcb.peklatour.peklatour.core.designsystem.utils.canopyPressableScale
import id.co.egifcb.peklatour.peklatour.core.designsystem.utils.canopyScrimGradient
import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.HomeCategory
import id.co.egifcb.peklatour.peklatour.core.ui.DestinationImage
import id.co.egifcb.peklatour.peklatour.ui.home.component.HomeSectionHeader

@Composable
fun HomeCategorySection(
    categories: List<HomeCategory>,
    onCategoryClick: (HomeCategory) -> Unit,
    modifier: Modifier = Modifier,
) {
    val columns = 3
    val rows = remember(categories) { categories.chunked(columns) }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = CanopyTheme.spacing.pageMargin),
    ) {
        HomeSectionHeader(
            title = stringResource(id = R.string.home_categories_title),
            trailingText = stringResource(id = R.string.home_categories_count, categories.size),
            trailingColor = CanopyTheme.colors.onSurfaceVariant,
        )

        Spacer(modifier = Modifier.height(CanopyTheme.spacing.gutterMd))

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterMd),
        ) {
            rows.forEach { rowItems ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterMd),
                ) {
                    rowItems.forEach { category ->
                        CategoryTile(
                            category = category,
                            onClick = { onCategoryClick(category) },
                            modifier = Modifier.weight(1f),
                        )
                    }
                    repeat(columns - rowItems.size) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
private fun CategoryTile(
    category: HomeCategory,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val interactionSource = remember { MutableInteractionSource() }

    CanopySurface(
        onClick = onClick,
        modifier = modifier
            .aspectRatio(1f)
            .canopyPressableScale(interactionSource = interactionSource, pressedScale = 0.96f),
        shape = CanopyTheme.shapes.lg,
        color = CanopyTheme.colors.primaryContainer,
        border = BorderStroke(
            width = CanopyTheme.elevation.borderWidth,
            color = CanopyTheme.colors.outlineVariant.copy(alpha = 0.4f),
        ),
        interactionSource = interactionSource,
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            DestinationImage(
                imageUrl = category.imageUrl,
                contentDescription = category.name,
                modifier = Modifier
                    .fillMaxSize()
                    .canopyScrimGradient(startYFraction = 0.35f),
            )

            CanopyText(
                text = category.name.uppercase(),
                style = CanopyTheme.typography.labelMd,
                color = Color.White,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(CanopyTheme.spacing.gutterMd),
            )
        }
    }
}

@Preview(name = "HomeCategorySection", widthDp = 390)
@Composable
private fun HomeCategorySectionPreview() {
    CanopyTheme {
        HomeCategorySection(
            categories = listOf(
                HomeCategory("pulau", "Pulau", "wisata_alam", null),
                HomeCategory("gunung", "Gunung", "gunung", null),
                HomeCategory("air-terjun", "Air Terjun", "wisata_alam", null),
                HomeCategory("budaya", "Budaya", "budaya", null),
                HomeCategory("kuliner", "Kuliner", "kuliner", null),
                HomeCategory("danau", "Danau", "wisata_alam", null),
            ),
            onCategoryClick = {},
        )
    }
}
