package io.github.mcmorsh.nutritrack

import android.app.Application
import androidx.room.Room
import io.github.mcmorsh.nutritrack.data.local.NutriTrackDatabase
import io.github.mcmorsh.nutritrack.data.repository.SupplementRepository

class NutriTrackApplication : Application() {
    val database: NutriTrackDatabase by lazy {
        Room.databaseBuilder(
            applicationContext,
            NutriTrackDatabase::class.java,
            "nutritrack_database"
        ).build()
    }

    val supplementRepository: SupplementRepository by lazy{
        SupplementRepository(database.supplementDao())
    }
}