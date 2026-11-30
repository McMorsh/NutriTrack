package io.github.mcmorsh.nutritrack.data.repository

import io.github.mcmorsh.nutritrack.data.local.SupplementDao
import io.github.mcmorsh.nutritrack.data.local.SupplementEntity
import kotlinx.coroutines.flow.Flow

class SupplementRepository(
    private val supplementDao: SupplementDao
) {
    fun observeAllSupplements(): Flow<List<SupplementEntity>> {
        return supplementDao.observeAll()
    }

    suspend fun insertSupplement(supplementEntity: SupplementEntity) {
        supplementDao.insert(supplementEntity)
    }

    suspend fun deleteSupplement(supplementEntity: SupplementEntity) {
        supplementDao.delete(supplementEntity)
    }

    suspend fun updateSupplement(supplementEntity: SupplementEntity) {
        supplementDao.update(supplementEntity)
    }
}