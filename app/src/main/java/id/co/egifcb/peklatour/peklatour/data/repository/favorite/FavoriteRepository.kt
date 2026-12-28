package id.co.egifcb.peklatour.peklatour.data.repository.favorite

import id.co.egifcb.peklatour.peklatour.data.repository.favorite.model.FavoriteDestination
import kotlinx.coroutines.flow.Flow

interface FavoriteRepository {
    fun observeFavorites(): Flow<List<FavoriteDestination>>
    fun observeIsFavorite(id: String): Flow<Boolean>
    suspend fun addFavorite(destination: FavoriteDestination)
    suspend fun removeFavorite(id: String)
    suspend fun toggleFavorite(destination: FavoriteDestination, isCurrentlyFavorite: Boolean)
}
