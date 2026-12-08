package udg.cuvalles.futuroyo

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface CapsuleDao {

    @Query("SELECT * FROM capsules ORDER BY id DESC")
    suspend fun getAllCapsules(): List<CapsuleEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCapsule(capsule: CapsuleEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(capsules: List<CapsuleEntity>)
}