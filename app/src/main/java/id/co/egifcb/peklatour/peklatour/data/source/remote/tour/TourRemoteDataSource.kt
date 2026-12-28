package id.co.egifcb.peklatour.peklatour.data.source.remote.tour

import id.co.egifcb.peklatour.peklatour.data.source.remote.tour.response.DestinationDetailResponse
import id.co.egifcb.peklatour.peklatour.data.source.remote.tour.response.DestinationListResponse
import id.co.egifcb.peklatour.peklatour.data.source.remote.tour.response.HomeResponse

interface TourRemoteDataSource {
    suspend fun getHome(): HomeResponse
    suspend fun getDestinationsByCategory(categoryId: String): DestinationListResponse
    suspend fun getDestinationDetail(destinationId: String): DestinationDetailResponse
}
