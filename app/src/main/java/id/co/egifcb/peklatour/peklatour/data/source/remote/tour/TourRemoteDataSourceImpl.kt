package id.co.egifcb.peklatour.peklatour.data.source.remote.tour

import id.co.egifcb.peklatour.peklatour.data.source.remote.tour.response.DestinationDetailResponse
import id.co.egifcb.peklatour.peklatour.data.source.remote.tour.response.DestinationListResponse
import id.co.egifcb.peklatour.peklatour.data.source.remote.tour.response.HomeResponse
import id.co.egifcb.peklatour.peklatour.data.source.remote.tour.routes.TourService

class TourRemoteDataSourceImpl(
    private val tourService: TourService
) : TourRemoteDataSource {
    override suspend fun getHome(): HomeResponse {
        return tourService.getHome()
    }

    override suspend fun getDestinationsByCategory(categoryId: String): DestinationListResponse {
        return tourService.getDestinationsByCategory(categoryId = categoryId)
    }

    override suspend fun getDestinationDetail(destinationId: String): DestinationDetailResponse {
        return tourService.getDestinationDetail(destinationId = destinationId)
    }
}
