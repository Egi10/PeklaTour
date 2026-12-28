package id.co.egifcb.peklatour.peklatour.data.repository.tour.model

data class DestinationDetail(
    val id: String,
    val categoryId: String,
    val categoryLabel: String,
    val templateType: String,
    val name: String,
    val shortLocation: String,
    val regencyCity: String,
    val imageUrl: String?,
    val leftInfo: DetailInfoItem?,
    val rightInfo: DetailInfoItem?,
    val description: DetailTextSection?,
    val highlight: DetailHighlight?,
    val locationOrRoute: DetailLocationRoute?,
    val pointSections: List<DetailPointSection>,
)

data class DetailInfoItem(
    val label: String,
    val value: String,
    val icon: String?,
)

data class DetailTextSection(
    val title: String,
    val content: String,
)

data class DetailHighlight(
    val title: String,
    val value: String,
    val icon: String?,
)

data class DetailLocationRoute(
    val title: String,
    val content: String,
    val icon: String?,
)

data class DetailPointSection(
    val title: String,
    val icon: String?,
    val items: List<String>,
)
