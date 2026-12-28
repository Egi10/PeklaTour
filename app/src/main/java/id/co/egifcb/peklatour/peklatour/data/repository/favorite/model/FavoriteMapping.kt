package id.co.egifcb.peklatour.peklatour.data.repository.favorite.model

import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.DestinationDetail
import id.co.egifcb.peklatour.peklatour.data.source.local.database.FavoriteEntity

fun FavoriteEntity.toDomain(): FavoriteDestination {
    return FavoriteDestination(
        id = id,
        name = name,
        categoryLabel = categoryLabel,
        shortEstimate = shortEstimate,
        shortLocation = shortLocation,
        imageUrl = imageUrl,
        savedAt = savedAt,
    )
}

fun FavoriteDestination.toEntity(): FavoriteEntity {
    return FavoriteEntity(
        id = id,
        name = name,
        categoryLabel = categoryLabel,
        shortEstimate = shortEstimate,
        shortLocation = shortLocation,
        imageUrl = imageUrl,
        savedAt = savedAt,
    )
}

fun DestinationDetail.toFavoriteDestination(
    savedAt: Long = System.currentTimeMillis(),
): FavoriteDestination {
    return FavoriteDestination(
        id = id,
        name = name,
        categoryLabel = categoryLabel,
        shortEstimate = highlight?.value.orEmpty(),
        shortLocation = shortLocation,
        imageUrl = imageUrl,
        savedAt = savedAt,
    )
}
