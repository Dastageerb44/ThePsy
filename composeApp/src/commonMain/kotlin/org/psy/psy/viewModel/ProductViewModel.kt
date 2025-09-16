package org.psy.psy.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import org.psy.psy.models.Product
import org.psy.psy.repository.ProductRepository

class ProductViewModel(private val repository: ProductRepository) : ViewModel() {
    
    var products by mutableStateOf<List<Product>>(emptyList())
        private set
    
    var isLoading by mutableStateOf(false)
        private set
    
    var errorMessage by mutableStateOf<String?>(null)
        private set
    
    init {
        loadProducts()
    }
    
    fun loadProducts() {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            
            repository.getAllProducts()
                .onSuccess { response ->
                    products = response.products
                    isLoading = false
                }
                .onFailure { error ->
                    errorMessage = error.message
                    isLoading = false
                }
        }
    }
    
    fun refreshProducts() {
        loadProducts()
    }
}