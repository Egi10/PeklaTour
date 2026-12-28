package id.co.egifcb.peklatour.peklatour.di

import kotlinx.coroutines.Dispatchers
import org.koin.core.qualifier.named
import org.koin.dsl.module

val dispatcherModule = module {
    single(named(Dispatcher.IO)) {
        Dispatchers.IO
    }
}

enum class Dispatcher {
    IO,
}
