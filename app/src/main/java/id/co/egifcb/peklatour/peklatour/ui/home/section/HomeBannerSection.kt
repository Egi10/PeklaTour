package id.co.egifcb.peklatour.peklatour.ui.home.section

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopySurface
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyText
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme
import id.co.egifcb.peklatour.peklatour.core.designsystem.utils.canopyPressableScale
import id.co.egifcb.peklatour.peklatour.core.designsystem.utils.canopyScrimGradient
import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.HomeBanner
import id.co.egifcb.peklatour.peklatour.core.ui.DestinationImage

@Composable
fun HomeBannerSection(
    banners: List<HomeBanner>,
    onBannerClick: (HomeBanner) -> Unit,
    modifier: Modifier = Modifier,
) {
    val pagerState = rememberPagerState(pageCount = { banners.size })

    HorizontalPager(
        state = pagerState,
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = CanopyTheme.spacing.pageMargin),
        pageSpacing = CanopyTheme.spacing.gutterMd,
    ) { page ->
        val banner = banners[page]
        HomeBannerCard(
            banner = banner,
            currentPage = pagerState.currentPage,
            pageCount = banners.size,
            onClick = { onBannerClick(banner) },
        )
    }
}

@Composable
private fun HomeBannerCard(
    banner: HomeBanner,
    currentPage: Int,
    pageCount: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val interactionSource = remember { MutableInteractionSource() }

    CanopySurface(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(1.62f)
            .canopyPressableScale(interactionSource = interactionSource),
        shape = CanopyTheme.shapes.xl,
        color = CanopyTheme.colors.primaryContainer,
        border = BorderStroke(
            width = CanopyTheme.elevation.borderWidth,
            color = CanopyTheme.colors.outlineVariant.copy(alpha = 0.4f),
        ),
        interactionSource = interactionSource,
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            DestinationImage(
                imageUrl = banner.imageUrl,
                contentDescription = banner.title,
                modifier = Modifier
                    .fillMaxSize()
                    .canopyScrimGradient(startYFraction = 0.2f),
            )

            if (banner.badge.isNotBlank()) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(CanopyTheme.spacing.gutterLg)
                        .clip(CanopyTheme.shapes.full)
                        .background(CanopyTheme.colors.secondary)
                        .padding(
                            horizontal = CanopyTheme.spacing.gutterMd,
                            vertical = CanopyTheme.spacing.gutterXs,
                        ),
                ) {
                    CanopyText(
                        text = banner.badge,
                        style = CanopyTheme.typography.labelSm,
                        color = CanopyTheme.colors.onSecondary,
                        maxLines = 1,
                    )
                }
            }

            Row(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .fillMaxWidth()
                    .padding(CanopyTheme.spacing.gutterLg),
                horizontalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterMd),
                verticalAlignment = Alignment.Bottom,
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterXs),
                ) {
                    CanopyText(
                        text = banner.title,
                        style = CanopyTheme.typography.headlineMd,
                        color = Color.White,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                    if (banner.subtitle.isNotBlank()) {
                        CanopyText(
                            text = banner.subtitle,
                            style = CanopyTheme.typography.bodyMd,
                            color = Color.White.copy(alpha = 0.9f),
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }

                if (pageCount > 1) {
                    BannerPagerIndicator(
                        currentPage = currentPage,
                        pageCount = pageCount,
                    )
                }
            }
        }
    }
}

@Composable
private fun BannerPagerIndicator(
    currentPage: Int,
    pageCount: Int,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.padding(bottom = CanopyTheme.spacing.gutterXs),
        horizontalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterXs),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        repeat(pageCount) { index ->
            val isSelected = index == currentPage
            Box(
                modifier = Modifier
                    .height(6.dp)
                    .width(if (isSelected) 18.dp else 6.dp)
                    .clip(CanopyTheme.shapes.full)
                    .background(
                        if (isSelected) Color.White else Color.White.copy(alpha = 0.5f),
                    ),
            )
        }
    }
}

@Preview(name = "HomeBannerSection", widthDp = 390)
@Composable
private fun HomeBannerSectionPreview() {
    CanopyTheme {
        HomeBannerSection(
            banners = listOf(
                HomeBanner("jam-gadang", "Sorotan", "Jam Gadang Bukittinggi", "Ikon Wisata Ranah Minang", null, "jam-gadang"),
                HomeBanner("lembah-harau", "Populer", "Lembah Harau", "Pesona Tebing Granit & Air Terjun", null, "lembah-harau"),
                HomeBanner("danau-singkarak", "Favorit", "Danau Singkarak", "Danau Vulkanik Terluas di Sumbar", null, "danau-singkarak"),
            ),
            onBannerClick = {},
        )
    }
}
