package id.co.egifcb.peklatour.peklatour.data.repository.favorite.model

data class FavoriteDestination(
    val id: String,
    val name: String,
    val categoryLabel: String,
    val shortEstimate: String,
    val shortLocation: String,
    val imageUrl: String?,
    val savedAt: Long,
)
