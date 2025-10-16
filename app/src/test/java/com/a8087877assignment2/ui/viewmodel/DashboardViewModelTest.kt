package com.a8087877assignment2.ui.viewmodel

import com.a8087877assignment2.data.model.DashboardResponse
import com.a8087877assignment2.data.model.Entity
import com.a8087877assignment2.data.repository.AuthRepositoryInterface
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class DashboardViewModelTest {
    
    private lateinit var viewModel: DashboardViewModel
    private lateinit var mockRepository: AuthRepositoryInterface
    private val testDispatcher = StandardTestDispatcher()
    
    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        mockRepository = mockk()
        viewModel = DashboardViewModel(mockRepository)
    }
    
    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }
    
    @Test
    fun `loadDashboard with valid keypass should load entities`() = runTest {
        // Given
        val keypass = "test-keypass"
        val entities = listOf(
            Entity("prop1", "prop2", "description1"),
            Entity("prop3", "prop4", "description2")
        )
        val dashboardResponse = DashboardResponse(entities, 2)
        
        coEvery { mockRepository.getDashboard(keypass) } returns Result.success(dashboardResponse)
        
        // When
        viewModel.loadDashboard(keypass)
        testDispatcher.scheduler.advanceUntilIdle()
        
        // Then
        val uiState = viewModel.uiState.value
        assertFalse(uiState.isLoading)
        assertEquals(entities, uiState.entities)
        assertEquals(2, uiState.entityTotal)
        assertNull(uiState.errorMessage)
    }
    
    @Test
    fun `loadDashboard with network error should show error`() = runTest {
        // Given
        val keypass = "test-keypass"
        val errorMessage = "Network error"
        
        coEvery { mockRepository.getDashboard(keypass) } returns Result.failure(Exception(errorMessage))
        
        // When
        viewModel.loadDashboard(keypass)
        testDispatcher.scheduler.advanceUntilIdle()
        
        // Then
        val uiState = viewModel.uiState.value
        assertFalse(uiState.isLoading)
        assertTrue(uiState.entities.isEmpty())
        assertEquals(0, uiState.entityTotal)
        assertEquals(errorMessage, uiState.errorMessage)
    }
    
    @Test
    fun `selectEntity should set selected entity`() = runTest {
        // Given
        val entity = Entity("prop1", "prop2", "description")
        
        // When
        viewModel.selectEntity(entity)
        
        // Then
        val uiState = viewModel.uiState.value
        assertEquals(entity, uiState.selectedEntity)
    }
    
    @Test
    fun `clearError should clear error message`() = runTest {
        // Given
        val keypass = "test-keypass"
        
        coEvery { mockRepository.getDashboard(keypass) } returns Result.failure(Exception("Test error"))
        
        viewModel.loadDashboard(keypass)
        testDispatcher.scheduler.advanceUntilIdle()
        
        // When
        viewModel.clearError()
        
        // Then
        val uiState = viewModel.uiState.value
        assertNull(uiState.errorMessage)
    }
}
