package udg.cuvalles.futuroyo

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "capsules")
data class CapsuleEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val subtitle: String,
    val content: String,
    val isOpened: Boolean
)