package com.example.stockkeeper

import android.app.Application
import androidx.lifecycle.*
import kotlinx.coroutines.launch

class StockViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = AppDatabase.getDatabase(application).productDao()

    private val _filterActive = MutableLiveData(false)

    val productList: LiveData<List<Product>> = _filterActive.switchMap { isActive ->
        if (isActive) dao.getDiscontinued() else dao.getAll()
    }

    val currentPriority = MutableLiveData(Prioridad.LOW)
    val clearInputEvent = MutableLiveData<Boolean>()
    private var currentName = ""

    fun onNameChanged(text: String) {
        currentName = text
    }

    fun togglePriority() {
        currentPriority.value = currentPriority.value?.next()
    }

    fun saveProduct() {
        if (currentName.isBlank()) return

        val newProduct = Product(
            nombre = currentName, prioridad = currentPriority.value ?: Prioridad.LOW
        )

        viewModelScope.launch {
            dao.insert(newProduct)
        }

        currentPriority.value = Prioridad.LOW
        clearInputEvent.value = true
    }

    fun requestDelete(product: Product, onConfirmRequired: (Product) -> Unit) {
        if (product.estado == EstadoProducto.IN_STOCK) {
            viewModelScope.launch {
                val updated = product.copy(
                    estado = EstadoProducto.DISCONTINUED, fecha = System.currentTimeMillis()
                )
                dao.update(updated)
            }
        } else {
            onConfirmRequired(product)
        }
    }

    private var lastDeleted: Product? = null

    fun confirmDelete(product: Product) {
        lastDeleted = product
        viewModelScope.launch {
            dao.delete(product)
        }
    }

    fun undoLastDelete() {
        lastDeleted?.let {
            viewModelScope.launch {
                dao.insert(it)
            }
        }
    }

    fun toggleFilter() {
        _filterActive.value = !(_filterActive.value ?: false)
    }

    fun isFilterActive() = _filterActive.value ?: false
}