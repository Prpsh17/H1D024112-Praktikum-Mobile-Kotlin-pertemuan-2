package com.pemmob.jualan.ui.viewmodel

import androidx.compose.runtime.MutableState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pemmob.jualan.data.model.Category
import com.pemmob.jualan.data.model.Product
import com.pemmob.jualan.network.ApiClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface ProductUiState{
    object Loading : ProductUiState

    data class Success(val categories: List<Category>, val products: List<Product>): ProductUiState

    data class Error(val message: String) : ProductUiState
}

class ProductViewModel: ViewModel(){
    private val _uiState = MutableStateFlow<ProductUiState>(ProductUiState.Loading)
    val uiState: StateFlow<ProductUiState> = _uiState.asStateFlow()

    init {
        fetchData()
    }
    private fun fetchData(){
        viewModelScope.launch {
            _uiState.value = ProductUiState.Loading
            try {
                val categoriesResponse = ApiClient.instance.getCategories()
                val productResponse = ApiClient.instance.getProducts()

                val mappedProducts = productResponse.map{product ->
                    val matchedCategory = categoriesResponse.find { it.id == product.category_id }
                    product.copy(category = matchedCategory)
                }
                _uiState.value = ProductUiState.Success(
                    categories = categoriesResponse,
                    products = mappedProducts
                )
            } catch (e: Exception){
                _uiState.value = ProductUiState.Error(
                    message = "Gagal memuat data : ${e.localizedMessage}"
                )
            }
        }
    }
}