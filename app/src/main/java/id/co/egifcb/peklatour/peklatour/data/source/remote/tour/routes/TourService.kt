package id.co.egifcb.peklatour.peklatour.data.source.remote.tour.routes

import id.co.egifcb.peklatour.peklatour.data.source.remote.tour.response.DestinationDetailResponse
import id.co.egifcb.peklatour.peklatour.data.source.remote.tour.response.DestinationListResponse
import id.co.egifcb.peklatour.peklatour.data.source.remote.tour.response.HomeResponse
import id.co.egifcb.peklatour.peklatour.data.source.remote.utils.ActionMode
import retrofit2.http.GET
import retrofit2.http.Query

interface TourService {
    @GET("exec")
    suspend fun getHome(
        @Query("action") action: String = ActionMode.HOME.value
    ): HomeResponse

    @GET("exec")
    suspend fun getDestinationsByCategory(
        @Query("kategori") categoryId: String,
        @Query("action") action: String = ActionMode.LIST.value
    ): DestinationListResponse

    @GET("exec")
    suspend fun getDestinationDetail(
        @Query("id") destinationId: String,
        @Query("action") action: String = ActionMode.DETAIL.value
    ): DestinationDetailResponse
}
