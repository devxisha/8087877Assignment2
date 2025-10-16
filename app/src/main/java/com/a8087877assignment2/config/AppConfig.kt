package com.a8087877assignment2.config

object AppConfig {
    // Set to true to use mock data, false to use real API
    const val USE_MOCK_API = true
    
    // API Configuration
    const val API_BASE_URL = "https://nit3213api.onrender.com/"
    const val CONNECT_TIMEOUT_SECONDS = 30L
    const val READ_TIMEOUT_SECONDS = 30L
    const val WRITE_TIMEOUT_SECONDS = 30L
}

