package com.a8087877assignment2.data.repository

import com.a8087877assignment2.data.model.DashboardResponse
import com.a8087877assignment2.data.model.LoginRequest
import com.a8087877assignment2.data.model.LoginResponse

interface AuthRepositoryInterface {
    suspend fun loginFootscray(loginRequest: LoginRequest): Result<LoginResponse>
    suspend fun loginSydney(loginRequest: LoginRequest): Result<LoginResponse>
    suspend fun loginBr(loginRequest: LoginRequest): Result<LoginResponse>
    suspend fun getDashboard(keypass: String): Result<DashboardResponse>
}

