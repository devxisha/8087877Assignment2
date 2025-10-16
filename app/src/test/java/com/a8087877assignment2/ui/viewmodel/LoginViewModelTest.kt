package com.a8087877assignment2.ui.viewmodel

import com.a8087877assignment2.data.model.LoginRequest
import com.a8087877assignment2.data.model.LoginResponse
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
class LoginViewModelTest {
    
    private lateinit var viewModel: LoginViewModel
    private lateinit var mockRepository: AuthRepositoryInterface
    private val testDispatcher = StandardTestDispatcher()
    
    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        mockRepository = mockk()
        viewModel = LoginViewModel(mockRepository)
    }
    
    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }
    
    @Test
    fun `login with valid credentials should succeed`() = runTest {
        // Given
        val username = "John"
        val password = "12345678"
        val location = "Footscray"
        val expectedResponse = LoginResponse("test-keypass")
        
        coEvery { mockRepository.loginFootscray(any()) } returns Result.success(expectedResponse)
        
        // When
        viewModel.login(username, password, location)
        testDispatcher.scheduler.advanceUntilIdle()
        
        // Then
        val uiState = viewModel.uiState.value
        assertTrue(uiState.isLoginSuccessful)
        assertEquals("test-keypass", uiState.keypass)
        assertFalse(uiState.isLoading)
        assertNull(uiState.errorMessage)
    }
    
    @Test
    fun `login with empty credentials should show error`() = runTest {
        // Given
        val username = ""
        val password = ""
        val location = "Footscray"
        
        // When
        viewModel.login(username, password, location)
        testDispatcher.scheduler.advanceUntilIdle()
        
        // Then
        val uiState = viewModel.uiState.value
        assertFalse(uiState.isLoginSuccessful)
        assertFalse(uiState.isLoading)
        assertEquals("Username and password cannot be empty", uiState.errorMessage)
    }
    
    @Test
    fun `login with invalid location should show error`() = runTest {
        // Given
        val username = "John"
        val password = "12345678"
        val location = "InvalidLocation"
        
        // When
        viewModel.login(username, password, location)
        testDispatcher.scheduler.advanceUntilIdle()
        
        // Then
        val uiState = viewModel.uiState.value
        assertFalse(uiState.isLoginSuccessful)
        assertFalse(uiState.isLoading)
        assertEquals("Invalid location. Please select Footscray, Sydney, or BR.", uiState.errorMessage)
    }
    
    @Test
    fun `login with network error should show error message`() = runTest {
        // Given
        val username = "John"
        val password = "12345678"
        val location = "Footscray"
        val errorMessage = "Network error"
        
        coEvery { mockRepository.loginFootscray(any()) } returns Result.failure(Exception(errorMessage))
        
        // When
        viewModel.login(username, password, location)
        testDispatcher.scheduler.advanceUntilIdle()
        
        // Then
        val uiState = viewModel.uiState.value
        assertFalse(uiState.isLoginSuccessful)
        assertFalse(uiState.isLoading)
        assertEquals(errorMessage, uiState.errorMessage)
    }
    
    @Test
    fun `clearError should clear error message`() = runTest {
        // Given
        val username = "John"
        val password = "12345678"
        val location = "Footscray"
        
        coEvery { mockRepository.loginFootscray(any()) } returns Result.failure(Exception("Test error"))
        
        viewModel.login(username, password, location)
        testDispatcher.scheduler.advanceUntilIdle()
        
        // When
        viewModel.clearError()
        
        // Then
        val uiState = viewModel.uiState.value
        assertNull(uiState.errorMessage)
    }
}
