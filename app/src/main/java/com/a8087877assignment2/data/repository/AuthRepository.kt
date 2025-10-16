package com.a8087877assignment2.data.repository

import com.a8087877assignment2.data.api.ApiService
import com.a8087877assignment2.data.model.DashboardResponse
import com.a8087877assignment2.data.model.LoginRequest
import com.a8087877assignment2.data.model.LoginResponse
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepository @Inject constructor(
    private val apiService: ApiService
) : AuthRepositoryInterface {
    
    override suspend fun loginFootscray(loginRequest: LoginRequest): Result<LoginResponse> {
        return try {
            val response = apiService.loginFootscray(loginRequest)
            if (response.isSuccessful) {
                response.body()?.let { 
                    Result.success(it)
                } ?: Result.failure(Exception("Empty response body"))
            } else {
                Result.failure(Exception("Login failed: ${response.code()} - ${response.message()}"))
            }
        } catch (e: java.net.SocketTimeoutException) {
            Result.failure(Exception("Connection timeout. Please check your internet connection and try again."))
        } catch (e: java.net.UnknownHostException) {
            Result.failure(Exception("Cannot connect to server. Please check your internet connection."))
        } catch (e: java.net.ConnectException) {
            Result.failure(Exception("Connection failed. Server may be unavailable."))
        } catch (e: Exception) {
            Result.failure(Exception("Network error: ${e.message}"))
        }
    }
    
    override suspend fun loginSydney(loginRequest: LoginRequest): Result<LoginResponse> {
        return try {
            val response = apiService.loginSydney(loginRequest)
            if (response.isSuccessful) {
                response.body()?.let { 
                    Result.success(it)
                } ?: Result.failure(Exception("Empty response body"))
            } else {
                Result.failure(Exception("Login failed: ${response.code()} - ${response.message()}"))
            }
        } catch (e: java.net.SocketTimeoutException) {
            Result.failure(Exception("Connection timeout. Please check your internet connection and try again."))
        } catch (e: java.net.UnknownHostException) {
            Result.failure(Exception("Cannot connect to server. Please check your internet connection."))
        } catch (e: java.net.ConnectException) {
            Result.failure(Exception("Connection failed. Server may be unavailable."))
        } catch (e: Exception) {
            Result.failure(Exception("Network error: ${e.message}"))
        }
    }
    
    override suspend fun loginBr(loginRequest: LoginRequest): Result<LoginResponse> {
        return try {
            val response = apiService.loginBr(loginRequest)
            if (response.isSuccessful) {
                response.body()?.let { 
                    Result.success(it)
                } ?: Result.failure(Exception("Empty response body"))
            } else {
                Result.failure(Exception("Login failed: ${response.code()} - ${response.message()}"))
            }
        } catch (e: java.net.SocketTimeoutException) {
            Result.failure(Exception("Connection timeout. Please check your internet connection and try again."))
        } catch (e: java.net.UnknownHostException) {
            Result.failure(Exception("Cannot connect to server. Please check your internet connection."))
        } catch (e: java.net.ConnectException) {
            Result.failure(Exception("Connection failed. Server may be unavailable."))
        } catch (e: Exception) {
            Result.failure(Exception("Network error: ${e.message}"))
        }
    }
    
    override suspend fun getDashboard(keypass: String): Result<DashboardResponse> {
        return try {
            val response = apiService.getDashboard(keypass)
            if (response.isSuccessful) {
                response.body()?.let { 
                    Result.success(it)
                } ?: Result.failure(Exception("Empty response body"))
            } else {
                Result.failure(Exception("Failed to fetch dashboard: ${response.code()} - ${response.message()}"))
            }
        } catch (e: java.net.SocketTimeoutException) {
            Result.failure(Exception("Connection timeout. Please check your internet connection and try again."))
        } catch (e: java.net.UnknownHostException) {
            Result.failure(Exception("Cannot connect to server. Please check your internet connection."))
        } catch (e: java.net.ConnectException) {
            Result.failure(Exception("Connection failed. Server may be unavailable."))
        } catch (e: Exception) {
            Result.failure(Exception("Network error: ${e.message}"))
        }
    }
}
