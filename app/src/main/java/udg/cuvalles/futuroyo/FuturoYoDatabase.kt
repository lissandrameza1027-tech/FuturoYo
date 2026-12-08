package udg.cuvalles.futuroyo

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [HabitEntity::class, CapsuleEntity::class], version = 1, exportSchema = false)
abstract class FuturoYoDatabase : RoomDatabase() {

    abstract fun habitDao(): HabitDao
    abstract fun capsuleDao(): CapsuleDao

    companion object {
        @Volatile
        private var INSTANCE: FuturoYoDatabase? = null

        fun getDatabase(context: Context): FuturoYoDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    FuturoYoDatabase::class.java,
                    "futuro_yo_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}