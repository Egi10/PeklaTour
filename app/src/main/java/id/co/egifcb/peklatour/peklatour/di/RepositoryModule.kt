package id.co.egifcb.peklatour.peklatour.di

import id.co.egifcb.peklatour.peklatour.data.repository.favorite.FavoriteRepository
import id.co.egifcb.peklatour.peklatour.data.repository.favorite.FavoriteRepositoryImpl
import id.co.egifcb.peklatour.peklatour.data.repository.tour.TourRepository
import id.co.egifcb.peklatour.peklatour.data.repository.tour.TourRepositoryImpl
import org.koin.core.qualifier.named
import org.koin.dsl.module

val repositoryModule = module {
    factory<TourRepository> {
        TourRepositoryImpl(get(), get(named(Dispatcher.IO)))
    }

    factory<FavoriteRepository> {
        FavoriteRepositoryImpl(get(), get(named(Dispatcher.IO)))
    }
}
