package com.example.camisasapp.repositories

import com.example.camisasapp.data.CamisasApi
import com.example.camisasapp.data.CamisaRequestDto
import javax.inject.Inject

class CamisasRepository @Inject constructor(private val api: CamisasApi) {
    suspend fun getAllCamisas() = api.getAll()
    suspend fun createCamisa(camisa: CamisaRequestDto) = api.create(camisa)
    suspend fun updateCamisa(id: Long, camisa: CamisaRequestDto) = api.update(id, camisa)
    suspend fun deleteCamisa(id: Long) = api.delete(id)
}
