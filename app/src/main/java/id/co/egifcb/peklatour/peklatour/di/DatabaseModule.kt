package id.co.egifcb.peklatour.peklatour.di

import androidx.room.Room
import id.co.egifcb.peklatour.peklatour.data.source.local.database.PeklaTourDatabase
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val databaseModule = module {
    single {
        Room.databaseBuilder(
            androidContext(),
            PeklaTourDatabase::class.java,
            PeklaTourDatabase.DATABASE_NAME,
        ).build()
    }

    single {
        get<PeklaTourDatabase>().favoriteDao()
    }
}
