package id.co.egifcb.peklatour.peklatour.data.repository.tour

import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.DestinationDetail
import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.DestinationList
import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.Home
import id.co.egifcb.peklatour.peklatour.until.PeklaTourResult
import kotlinx.coroutines.flow.Flow

interface TourRepository {
    fun getHome(): Flow<PeklaTourResult<Home>>
    fun getDestinationsByCategory(categoryId: String): Flow<PeklaTourResult<DestinationList>>
    fun getDestinationDetail(destinationId: String): Flow<PeklaTourResult<DestinationDetail?>>
}
