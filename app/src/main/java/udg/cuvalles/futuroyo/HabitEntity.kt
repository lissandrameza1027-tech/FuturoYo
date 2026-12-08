package udg.cuvalles.futuroyo

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "habits")
data class HabitEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val pillar: String,
    val isCompleted: Boolean = false
)