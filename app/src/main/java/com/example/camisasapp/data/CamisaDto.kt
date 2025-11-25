package com.example.camisasapp.data

// Modelo para recibir datos del servidor
data class CamisaResponseDto(
    val id: Long,
    val modelo: String,
    val talla: String,val marca: String,
    val precio: Double,
    val stock: Int,
    val imagen: String
)

// Modelo para enviar datos al crear o actualizar
data class CamisaRequestDto(
    val modelo: String,
    val talla: String,
    val marca: String,
    val precio: Double,
    val stock: Int,
    val imagen: String
)
