package id.co.egifcb.peklatour.peklatour.data.source.local.database

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [FavoriteEntity::class],
    version = 1,
    exportSchema = false,
)
abstract class PeklaTourDatabase : RoomDatabase() {

    abstract fun favoriteDao(): FavoriteDao

    companion object {
        const val DATABASE_NAME = "pekla_tour.db"
    }
}
