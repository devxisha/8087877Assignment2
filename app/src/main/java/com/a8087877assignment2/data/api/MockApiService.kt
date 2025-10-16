package com.a8087877assignment2.data.api

import com.a8087877assignment2.data.model.DashboardResponse
import com.a8087877assignment2.data.model.Entity
import com.a8087877assignment2.data.model.LoginRequest
import com.a8087877assignment2.data.model.LoginResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

/**
 * Mock API Service for testing when the real API is not available
 * This provides sample data that matches the expected API response format
 */
interface MockApiService {
    
    @POST("footscray/auth")
    suspend fun loginFootscray(@Body loginRequest: LoginRequest): Response<LoginResponse>
    
    @POST("sydney/auth")
    suspend fun loginSydney(@Body loginRequest: LoginRequest): Response<LoginResponse>
    
    @POST("br/auth")
    suspend fun loginBr(@Body loginRequest: LoginRequest): Response<LoginResponse>
    
    @GET("dashboard/{keypass}")
    suspend fun getDashboard(@Path("keypass") keypass: String): Response<DashboardResponse>
}

