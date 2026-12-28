package id.co.egifcb.peklatour.peklatour.data.repository.favorite

import id.co.egifcb.peklatour.peklatour.data.repository.favorite.model.FavoriteDestination
import id.co.egifcb.peklatour.peklatour.data.repository.favorite.model.toDomain
import id.co.egifcb.peklatour.peklatour.data.repository.favorite.model.toEntity
import id.co.egifcb.peklatour.peklatour.data.source.local.database.FavoriteDao
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

class FavoriteRepositoryImpl(
    private val favoriteDao: FavoriteDao,
    private val ioDispatcher: CoroutineDispatcher,
) : FavoriteRepository {

    override fun observeFavorites(): Flow<List<FavoriteDestination>> {
        return favoriteDao.observeFavorites()
            .map { entities -> entities.map { it.toDomain() } }
            .flowOn(ioDispatcher)
    }

    override fun observeIsFavorite(id: String): Flow<Boolean> {
        return favoriteDao.observeIsFavorite(id)
            .flowOn(ioDispatcher)
    }

    override suspend fun addFavorite(destination: FavoriteDestination) {
        withContext(ioDispatcher) {
            favoriteDao.upsertFavorite(destination.toEntity())
        }
    }

    override suspend fun removeFavorite(id: String) {
        withContext(ioDispatcher) {
            favoriteDao.deleteFavorite(id)
        }
    }

    override suspend fun toggleFavorite(
        destination: FavoriteDestination,
        isCurrentlyFavorite: Boolean,
    ) {
        if (isCurrentlyFavorite) {
            removeFavorite(destination.id)
        } else {
            addFavorite(destination)
        }
    }
}
