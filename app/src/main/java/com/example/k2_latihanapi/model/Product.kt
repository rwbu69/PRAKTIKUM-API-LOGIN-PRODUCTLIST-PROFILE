package com.example.k2_latihanapi.model

data class Product (
    val id: Int,
    val name: String,
    val description: String?,
    val price : String,
    val image : String?
)

data class ProductResponse(
    val data : List<Product>
)