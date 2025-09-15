package org.psy.psy.repository

import org.psy.psy.models.Product
import org.psy.psy.models.ProductsResponse
import org.psy.psy.service.ApiService

class ProductRepository(private val apiService: ApiService) {
    
    suspend fun getAllProducts(): Result<ProductsResponse> {
        return try {
            val response = apiService.getAllProducts()
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun getProductById(id: Int): Result<Product?> {
        return try {
            val product = apiService.getProductById(id)
            Result.success(product)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    fun close() {
        apiService.close()
    }
}