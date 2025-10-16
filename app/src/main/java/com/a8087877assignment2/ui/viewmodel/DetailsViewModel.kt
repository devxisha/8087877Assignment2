package com.a8087877assignment2.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.a8087877assignment2.data.model.Entity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class DetailsViewModel @Inject constructor() : ViewModel() {
    
    private val _uiState = MutableStateFlow(DetailsUiState())
    val uiState: StateFlow<DetailsUiState> = _uiState.asStateFlow()
    
    fun setEntity(entity: Entity) {
        _uiState.value = _uiState.value.copy(entity = entity)
    }
}

data class DetailsUiState(
    val entity: Entity? = null
)

