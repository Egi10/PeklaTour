package id.co.egifcb.peklatour.peklatour.data.repository.tour

import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.DestinationDetail
import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.DestinationList
import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.Home
import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.mapping
import id.co.egifcb.peklatour.peklatour.data.source.remote.tour.TourRemoteDataSource
import id.co.egifcb.peklatour.peklatour.until.PeklaTourResult
import id.co.egifcb.peklatour.peklatour.until.asResult
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map

class TourRepositoryImpl(
    private val tourRemoteDataSource: TourRemoteDataSource,
    private val dispatcher: CoroutineDispatcher
) : TourRepository {
    override fun getHome(): Flow<PeklaTourResult<Home>> {
        return flow {
            val response = tourRemoteDataSource.getHome()
            if (response.status != null && !response.status.equals("success", ignoreCase = true)) {
                error("Gagal memuat data beranda")
            }
            emit(response.data)
        }.map {
            it.mapping()
        }.asResult().flowOn(dispatcher)
    }

    override fun getDestinationsByCategory(categoryId: String): Flow<PeklaTourResult<DestinationList>> {
        return flow {
            val response = tourRemoteDataSource.getDestinationsByCategory(categoryId = categoryId)
            if (response.status != null && !response.status.equals("success", ignoreCase = true)) {
                error("Gagal memuat daftar wisata")
            }
            emit(response)
        }.map {
            it.mapping()
        }.asResult().flowOn(dispatcher)
    }

    override fun getDestinationDetail(destinationId: String): Flow<PeklaTourResult<DestinationDetail?>> {
        return flow {
            val response = tourRemoteDataSource.getDestinationDetail(destinationId = destinationId)
            if (response.status != null && !response.status.equals("success", ignoreCase = true)) {
                error("Gagal memuat detail wisata")
            }
            emit(response.data)
        }.map {
            it.mapping()
        }.asResult().flowOn(dispatcher)
    }
}
