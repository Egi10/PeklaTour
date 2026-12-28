package id.co.egifcb.peklatour.peklatour.data.repository.tour.model

data class DestinationList(
    val total: Int,
    val items: List<Destination>,
)

data class Destination(
    val id: String,
    val categoryId: String,
    val categoryLabel: String,
    val templateType: String,
    val name: String,
    val shortLocation: String,
    val regencyCity: String,
    val imageUrl: String?,
    val shortEstimate: String,
    val leftInfoLabel: String,
    val leftInfoValue: String,
    val rightInfoLabel: String,
    val rightInfoValue: String,
    val descriptionTitle: String,
    val description: String,
    val highlightTitle: String,
    val highlightValue: String,
    val locationTitle: String,
    val locationContent: String,
    val point1Title: String,
    val point1Items: List<String>,
    val point2Title: String,
    val point2Items: List<String>,
    val isPopular: Boolean,
)
