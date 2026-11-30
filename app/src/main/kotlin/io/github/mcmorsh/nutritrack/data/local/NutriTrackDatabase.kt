package  io.github.mcmorsh.nutritrack.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [SupplementEntity::class],
    version = 1,
    exportSchema = false
)
abstract class NutriTrackDatabase : RoomDatabase() {
    abstract fun supplementDao(): SupplementDao
}
