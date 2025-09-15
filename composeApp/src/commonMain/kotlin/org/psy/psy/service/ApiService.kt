package org.psy.psy.service

import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.plugins.logging.*
import io.ktor.client.request.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json
import org.psy.psy.models.Product
import org.psy.psy.models.ProductsResponse

class ApiService(private val client: HttpClient) {

    suspend fun getAllProducts(): ProductsResponse {
        return try {
            client.get("https://dummyjson.com/products").body()
        } catch (e: Exception) {
            println("Error fetching products: ${e.message}")

            ProductsResponse(
                products = emptyList(),
                total = 0,
                skip = 0,
                limit = 0
            )
        }
    }

    suspend fun getProductById(id: Int): Product? {
        return try {
            client.get("https://dummyjson.com/products/$id").body()
        } catch (e: Exception) {
            println("Error fetching product $id: ${e.message}")
            null
        }
    }

    fun close() {
        client.close()
    }
}