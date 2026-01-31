package com.example.telescopecontrol.api

import com.example.telescopecontrol.model.AdjustRequest
import com.example.telescopecontrol.model.ApiResponse
import com.example.telescopecontrol.model.SettingsResponse
import com.example.telescopecontrol.model.StatusResponse
import com.example.telescopecontrol.model.TrackImmediatelyRequest
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import java.util.concurrent.TimeUnit

interface TelescopeApiService {

    @GET("/api/status")
    suspend fun getStatus(): Response<StatusResponse>

    @POST("/api/goto/{object}")
    suspend fun gotoTarget(@retrofit2.http.Path("object") target: String): Response<ApiResponse>

    @POST("/api/track/start")
    suspend fun startTracking(): Response<ApiResponse>

    @POST("/api/track/stop")
    suspend fun stopTracking(): Response<ApiResponse>

    @POST("/api/stop")
    suspend fun stopMovement(): Response<ApiResponse>

    @GET("/api/health")
    suspend fun healthCheck(): Response<ApiResponse>

    @POST("/api/adjust/az")
    suspend fun adjustAzimuth(@Body request: AdjustRequest): Response<ApiResponse>

    @POST("/api/adjust/alt")
    suspend fun adjustAltitude(@Body request: AdjustRequest): Response<ApiResponse>

    @POST("/api/sync")
    suspend fun syncToPolaris(): Response<ApiResponse>

    @GET("/api/settings")
    suspend fun getSettings(): Response<SettingsResponse>

    @POST("/api/settings/track-immediately")
    suspend fun setTrackImmediately(@Body request: TrackImmediatelyRequest): Response<ApiResponse>

    @POST("/api/load")
    suspend fun loadPosition(): Response<ApiResponse>

    @POST("/api/save")
    suspend fun savePosition(): Response<ApiResponse>

    companion object {
        private const val BASE_URL = "http://192.168.1.121:5000"

        fun create(): TelescopeApiService {
            val loggingInterceptor = HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            }

            val client = OkHttpClient.Builder()
                .addInterceptor(loggingInterceptor)
                .connectTimeout(10, TimeUnit.SECONDS)
                .readTimeout(30, TimeUnit.SECONDS)
                .writeTimeout(30, TimeUnit.SECONDS)
                .build()

            return Retrofit.Builder()
                .baseUrl(BASE_URL)
                .client(client)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(TelescopeApiService::class.java)
        }
    }
}
