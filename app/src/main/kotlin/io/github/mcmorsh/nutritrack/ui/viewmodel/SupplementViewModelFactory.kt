package io.github.mcmorsh.nutritrack.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import io.github.mcmorsh.nutritrack.data.repository.SupplementRepository

class SupplementViewModelFactory(
    private val repository: SupplementRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T{
        if (modelClass == SupplementViewModel::class.java){
            @Suppress("UNCHECKED_CAST")
            return SupplementViewModel(repository) as T
        }
        else
            throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}