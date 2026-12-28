package id.co.egifcb.peklatour.peklatour.ui.listtour.details

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.R
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyBadge
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyBadgeVariant
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyText
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyTopBar
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme
import id.co.egifcb.peklatour.peklatour.core.ui.DestinationImage
import id.co.egifcb.peklatour.peklatour.core.ui.EmptyState
import id.co.egifcb.peklatour.peklatour.core.ui.ErrorState
import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.DestinationDetail
import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.DetailHighlight
import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.DetailInfoItem
import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.DetailLocationRoute
import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.DetailPointSection
import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.DetailTextSection
import id.co.egifcb.peklatour.peklatour.ui.listtour.details.component.DetailBottomBar
import id.co.egifcb.peklatour.peklatour.ui.listtour.details.component.mapDetailTitleRes
import id.co.egifcb.peklatour.peklatour.ui.listtour.details.model.DetailsUiState
import id.co.egifcb.peklatour.peklatour.ui.listtour.details.section.DetailHighlightCard
import id.co.egifcb.peklatour.peklatour.ui.listtour.details.section.DetailInfoBoxCard
import id.co.egifcb.peklatour.peklatour.ui.listtour.details.section.DetailLoadingSection
import id.co.egifcb.peklatour.peklatour.ui.listtour.details.section.DetailLocationRouteSection
import id.co.egifcb.peklatour.peklatour.ui.listtour.details.section.DetailPointSectionCard

@Composable
fun DetailsScreen(
    uiState: DetailsUiState,
    onNavigateBack: () -> Unit,
    onRetry: () -> Unit,
    onFavoriteClick: (DestinationDetail) -> Unit,
    onShareClick: (DestinationDetail) -> Unit,
    modifier: Modifier = Modifier,
) {
    val successState = uiState as? DetailsUiState.Success
    val detailData = successState?.detail
    val isFavorite = successState?.isFavorite ?: false
    val topBarTitle = stringResource(id = mapDetailTitleRes(detailData?.templateType))

    Scaffold(
        modifier = modifier,
        backgroundColor = CanopyTheme.colors.background,
        contentColor = CanopyTheme.colors.onBackground,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            CanopyTopBar(
                title = topBarTitle,
                onNavigateBack = onNavigateBack,
                backContentDescription = stringResource(id = R.string.list_back_description),
                actions = {
                    val categoryLabel = detailData?.categoryLabel.orEmpty()
                    if (categoryLabel.isNotBlank()) {
                        CanopyBadge(
                            text = categoryLabel,
                            variant = CanopyBadgeVariant.Success,
                        )
                    }
                },
            )
        },
        bottomBar = {
            if (detailData != null) {
                DetailBottomBar(
                    isFavorite = isFavorite,
                    onFavoriteClick = { onFavoriteClick(detailData) },
                    onShareClick = { onShareClick(detailData) },
                )
            }
        },
    ) { innerPadding ->
        DetailsContent(
            uiState = uiState,
            onRetry = onRetry,
            modifier = Modifier.padding(innerPadding),
        )
    }
}

@Composable
private fun DetailsContent(
    uiState: DetailsUiState,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    when (uiState) {
        is DetailsUiState.Loading -> DetailLoadingSection(modifier = modifier)

        is DetailsUiState.Success -> DetailsBody(
            detail = uiState.detail,
            modifier = modifier,
        )

        is DetailsUiState.Empty -> EmptyState(
            title = stringResource(id = R.string.detail_empty_title),
            description = stringResource(id = R.string.detail_empty_description),
            actionText = stringResource(id = R.string.retry),
            onActionClick = onRetry,
            modifier = modifier,
        )

        is DetailsUiState.Error -> ErrorState(
            title = stringResource(id = R.string.detail_error_title),
            message = stringResource(id = R.string.detail_error_message),
            retryText = stringResource(id = R.string.retry),
            onRetry = onRetry,
            modifier = modifier,
        )
    }
}

@Composable
private fun DetailsBody(
    detail: DestinationDetail,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(
                horizontal = CanopyTheme.spacing.pageMargin,
                vertical = CanopyTheme.spacing.gutterLg,
            ),
        verticalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterLg),
    ) {
        DestinationImage(
            imageUrl = detail.imageUrl,
            contentDescription = detail.name,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(0.95f)
                .clip(CanopyTheme.shapes.xl),
        )

        Column(verticalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterXs)) {
            CanopyText(
                text = detail.name,
                style = CanopyTheme.typography.headlineLg,
                color = CanopyTheme.colors.onSurface,
            )
            if (detail.shortLocation.isNotBlank()) {
                CanopyText(
                    text = detail.shortLocation,
                    style = CanopyTheme.typography.labelMd,
                    color = CanopyTheme.colors.secondary,
                )
            }
        }

        if (detail.leftInfo != null || detail.rightInfo != null) {
            DetailInfoBoxCard(
                leftInfo = detail.leftInfo,
                rightInfo = detail.rightInfo,
            )
        }

        if (detail.description != null) {
            Column(verticalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterSm)) {
                if (detail.description.title.isNotBlank()) {
                    CanopyText(
                        text = detail.description.title,
                        style = CanopyTheme.typography.titleMd,
                        color = CanopyTheme.colors.onSurface,
                    )
                }
                CanopyText(
                    text = detail.description.content,
                    style = CanopyTheme.typography.bodyMd,
                    color = CanopyTheme.colors.onSurfaceVariant,
                )
            }
        }

        if (detail.highlight != null) {
            DetailHighlightCard(highlight = detail.highlight)
        }

        if (detail.locationOrRoute != null) {
            DetailLocationRouteSection(locationOrRoute = detail.locationOrRoute)
        }

        detail.pointSections.forEach { section ->
            DetailPointSectionCard(section = section)
        }

        CanopyText(
            text = stringResource(id = R.string.detail_disclaimer),
            style = CanopyTheme.typography.bodyMd,
            color = CanopyTheme.colors.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = CanopyTheme.spacing.gutterSm),
        )
    }
}

private val previewMountainDetail = DestinationDetail(
    id = "gunung-singgalang",
    categoryId = "gunung",
    categoryLabel = "Gunung",
    templateType = "gunung",
    name = "Gunung Singgalang",
    shortLocation = "Agam & Tanah Datar, Sumbar",
    regencyCity = "Agam & Tanah Datar",
    imageUrl = null,
    leftInfo = DetailInfoItem("Ketinggian", "2.877 mdpl", "elevation"),
    rightInfo = DetailInfoItem("Kesulitan", "Menengah", null),
    description = DetailTextSection(
        title = "Tentang Jalur",
        content = "Gunung berapi tidak aktif setinggi 2.877 mdpl di Agam dan Tanah Datar yang terkenal dengan hutan lumut lebat dan Telaga Dewi di puncaknya.",
    ),
    highlight = DetailHighlight("Estimasi Durasi Trek", "6 – 8 Jam Naik", "hiking"),
    locationOrRoute = DetailLocationRoute(
        title = "Pos & Jalur Pendakian",
        content = "Pos Pandai Sikek → Pemancar → Hutan Lumut → Telaga Dewi → Puncak",
        icon = "route",
    ),
    pointSections = listOf(
        DetailPointSection(
            title = "Perlengkapan Wajib",
            icon = "check_circle",
            items = listOf(
                "Sepatu trekking anti-slip",
                "Jaket tahan angin & hujan",
                "Headlamp & P3K",
            ),
        ),
        DetailPointSection(
            title = "Catatan Keselamatan",
            icon = "warning",
            items = listOf(
                "Wajib lapor di Pos Registrasi",
                "Hindari mendaki saat badai hujan",
            ),
        ),
    ),
)

private val previewIslandDetail = DestinationDetail(
    id = "pulau-pamutusan",
    categoryId = "pulau",
    categoryLabel = "Pulau",
    templateType = "wisata_alam",
    name = "Pulau Pamutusan",
    shortLocation = "Padang, Sumbar",
    regencyCity = "Kota Padang",
    imageUrl = null,
    leftInfo = DetailInfoItem("Jam Buka", "07.00 – 17.00", "schedule"),
    rightInfo = DetailInfoItem("Waktu Terbaik", "Mei – Sep", null),
    description = DetailTextSection(
        title = "Informasi Tempat",
        content = "Pulau tropis cantik di perairan Bungus, Padang dengan pasir putih, air laut jernih, dan bukit hijau untuk menikmati panorama teluk dari ketinggian.",
    ),
    highlight = DetailHighlight("Estimasi Kunjungan", "1 Hari Penuh", "timer"),
    locationOrRoute = DetailLocationRoute(
        title = "Rute Perjalanan",
        content = "Kota Padang → Dermaga Bungus → Naik Kapal ke Pulau Pamutusan",
        icon = "route",
    ),
    pointSections = listOf(
        DetailPointSection(
            title = "Fasilitas Tersedia",
            icon = "check_circle",
            items = listOf(
                "Cottage & area camping",
                "Penyewaan alat snorkeling",
                "Bukit pandang panorama",
            ),
        ),
        DetailPointSection(
            title = "Tips Berkunjung",
            icon = "info",
            items = listOf(
                "Gunakan sunblock & kacamata hitam",
                "Berangkat pagi agar ombak masih tenang",
            ),
        ),
    ),
)

@Preview(name = "DetailsScreen Gunung", widthDp = 390, heightDp = 1280)
@Composable
private fun DetailsScreenMountainPreview() {
    CanopyTheme {
        DetailsScreen(
            uiState = DetailsUiState.Success(detail = previewMountainDetail),
            onNavigateBack = {},
            onRetry = {},
            onFavoriteClick = {},
            onShareClick = {},
        )
    }
}

@Preview(name = "DetailsScreen Wisata Alam", widthDp = 390, heightDp = 1280)
@Composable
private fun DetailsScreenIslandPreview() {
    CanopyTheme {
        DetailsScreen(
            uiState = DetailsUiState.Success(detail = previewIslandDetail),
            onNavigateBack = {},
            onRetry = {},
            onFavoriteClick = {},
            onShareClick = {},
        )
    }
}
