package udg.cuvalles.futuroyo

data class HabitItem(
    val id: Int,
    val title: String,
    val pillar: String,
    var isCompleted: Boolean = false
)