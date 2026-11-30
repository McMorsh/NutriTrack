package io.github.mcmorsh.nutritrack.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.github.mcmorsh.nutritrack.data.local.SupplementEntity
import io.github.mcmorsh.nutritrack.data.model.Supplement
import io.github.mcmorsh.nutritrack.data.repository.SupplementRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlin.collections.emptyList

class SupplementViewModel(
    private val repository: SupplementRepository
) : ViewModel() {
    val supplements : StateFlow<List<SupplementEntity>> = repository.observeAllSupplements().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun addSupplement(supplement: Supplement){
        android.util.Log.d("NutriTrack", "1. Вызвана addSupplement()")
        viewModelScope.launch {
            val entity = SupplementEntity(
                name = supplement.name,
                category = supplement.category,
                amount = supplement.amount,
                unit = supplement.unit
            )
            android.util.Log.d("NutriTrack", "2. Подготовлена запись: $entity")
            repository.insertSupplement(entity)
            android.util.Log.d("NutriTrack", "3. Запись успешно сохранена")
        }
    }

    fun deleteSupplement(supplementEntity: SupplementEntity){
        viewModelScope.launch {
            repository.deleteSupplement(supplementEntity)
        }
    }

    fun updateSupplement(supplementEntity: SupplementEntity){
        viewModelScope.launch {
            repository.updateSupplement(supplementEntity)
        }
    }
}