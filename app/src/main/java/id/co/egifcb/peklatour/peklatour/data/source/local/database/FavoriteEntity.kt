package id.co.egifcb.peklatour.peklatour.data.source.local.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite")
data class FavoriteEntity(
    @PrimaryKey
    val id: String,
    val name: String,
    val categoryLabel: String,
    val shortEstimate: String,
    val shortLocation: String,
    val imageUrl: String?,
    val savedAt: Long,
)
