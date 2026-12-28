package id.co.egifcb.peklatour.peklatour.di

import id.co.egifcb.peklatour.peklatour.data.source.remote.tour.TourRemoteDataSource
import id.co.egifcb.peklatour.peklatour.data.source.remote.tour.TourRemoteDataSourceImpl
import org.koin.dsl.module

val dataSourceModule = module {
    single<TourRemoteDataSource> {
        TourRemoteDataSourceImpl(get())
    }
}
