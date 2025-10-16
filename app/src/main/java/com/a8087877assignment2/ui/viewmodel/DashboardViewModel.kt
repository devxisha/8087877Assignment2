package com.a8087877assignment2.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.a8087877assignment2.data.model.Entity
import com.a8087877assignment2.data.repository.AuthRepositoryInterface
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val authRepository: AuthRepositoryInterface
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()
    
    fun loadDashboard(keypass: String) {
        _uiState.value = _uiState.value.copy(
            isLoading = true,
            errorMessage = null
        )
        
        viewModelScope.launch {
            val result = authRepository.getDashboard(keypass)
            
            result.fold(
                onSuccess = { dashboardResponse ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        entities = dashboardResponse.entities,
                        entityTotal = dashboardResponse.entityTotal
                    )
                },
                onFailure = { exception ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = exception.message ?: "Failed to load dashboard"
                    )
                }
            )
        }
    }
    
    fun selectEntity(entity: Entity) {
        _uiState.value = _uiState.value.copy(selectedEntity = entity)
    }
    
    fun clearError() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }
}

data class DashboardUiState(
    val isLoading: Boolean = false,
    val entities: List<Entity> = emptyList(),
    val entityTotal: Int = 0,
    val selectedEntity: Entity? = null,
    val errorMessage: String? = null
)
