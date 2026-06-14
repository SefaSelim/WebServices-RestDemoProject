package com.example.webrestdemoproject.api

import com.example.webrestdemoproject.data.ApiResponse
import com.example.webrestdemoproject.data.Lead
import com.example.webrestdemoproject.data.Task
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {
    @GET("v1/leads")
    suspend fun getLeads(
        @Query("status") status: String? = null,
        @Query("sort") sort: String? = "createdAt",
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 10
    ): Response<ApiResponse<List<Lead>>>

    @POST("v1/tasks")
    suspend fun createTask(@Body task: Task): Response<ApiResponse<Task>>

    @PUT("v1/tasks/{id}")
    suspend fun replaceTask(
        @Path("id") id: String,
        @Body task: Task
    ): Response<ApiResponse<Task>>

    @PATCH("v1/tasks/{id}")
    suspend fun updateTaskStatus(
        @Path("id") id: String,
        @Body updates: Map<String, String>
    ): Response<ApiResponse<Task>>

    @DELETE("v1/leads/{id}")
    suspend fun deleteLead(@Path("id") id: String): Response<Unit>
}
