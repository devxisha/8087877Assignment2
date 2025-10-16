package com.a8087877assignment2.di

import com.a8087877assignment2.config.AppConfig
import com.a8087877assignment2.data.api.ApiService
import com.a8087877assignment2.data.model.DashboardResponse
import com.a8087877assignment2.data.model.LoginRequest
import com.a8087877assignment2.data.model.LoginResponse
import com.a8087877assignment2.data.repository.AuthRepository
import com.a8087877assignment2.data.repository.AuthRepositoryInterface
import com.a8087877assignment2.data.repository.MockAuthRepository
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Qualifier
import javax.inject.Singleton

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class RealApi

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class MockApi

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    private const val BASE_URL = AppConfig.API_BASE_URL
    
    @Provides
    @Singleton
    fun provideGson(): Gson {
        return GsonBuilder()
            .setLenient()
            .create()
    }
    
    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
        
        return OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .connectTimeout(AppConfig.CONNECT_TIMEOUT_SECONDS, java.util.concurrent.TimeUnit.SECONDS)
            .readTimeout(AppConfig.READ_TIMEOUT_SECONDS, java.util.concurrent.TimeUnit.SECONDS)
            .writeTimeout(AppConfig.WRITE_TIMEOUT_SECONDS, java.util.concurrent.TimeUnit.SECONDS)
            .build()
    }
    
    @Provides
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient, gson: Gson): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()
    }
    
    @Provides
    @Singleton
    fun provideApiService(retrofit: Retrofit): ApiService {
        return retrofit.create(ApiService::class.java)
    }
    
    @Provides
    @Singleton
    @RealApi
    fun provideRealAuthRepository(apiService: ApiService): AuthRepository {
        return AuthRepository(apiService)
    }
    
    @Provides
    @Singleton
    @MockApi
    fun provideMockAuthRepository(): MockAuthRepository {
        return MockAuthRepository()
    }
    
    @Provides
    @Singleton
    fun provideAuthRepositoryInterface(
        @RealApi realRepository: AuthRepository,
        @MockApi mockRepository: MockAuthRepository
    ): AuthRepositoryInterface {
        return if (AppConfig.USE_MOCK_API) {
            mockRepository
        } else {
            realRepository
        }
    }
}
