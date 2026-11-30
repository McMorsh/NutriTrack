package io.github.mcmorsh.nutritrack.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface SupplementDao {
    @Insert
    suspend fun insert(supplement: SupplementEntity): Long

    @Query("SELECT * FROM supplements ORDER BY name ASC")
    fun observeAll(): Flow<List<SupplementEntity>>

    @Update
    suspend fun update(supplement: SupplementEntity)

    @Delete
    suspend fun delete(supplement: SupplementEntity)
}
