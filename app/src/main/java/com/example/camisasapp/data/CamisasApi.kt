package com.example.camisasapp.data


import retrofit2.Response
import retrofit2.http.*

interface CamisasApi {
    companion object {
        // ¡MUY IMPORTANTE! Usa la URL de tu API en Render
        const val BASE_URL = "https://josemariaa3t3.onrender.com/"
    }

    @GET("api/camisas")
    suspend fun getAll(): List<CamisaResponseDto>

    @POST("api/camisas")
    suspend fun create(@Body camisa: CamisaRequestDto): CamisaResponseDto

    @PUT("api/camisas/{id}")
    suspend fun update(@Path("id") id: Long, @Body camisa: CamisaRequestDto): CamisaResponseDto

    @DELETE("api/camisas/{id}")
    suspend fun delete(@Path("id") id: Long): Response<Unit> // Usamos Response<Unit> para verificar el código 204 No Content
}
