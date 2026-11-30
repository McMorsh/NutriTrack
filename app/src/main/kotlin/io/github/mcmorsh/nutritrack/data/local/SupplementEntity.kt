package io.github.mcmorsh.nutritrack.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "supplements")
data class SupplementEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val name: String,
    val category: String,
    val amount: Double,
    val unit: String
)
