package com.teils.feature.orders.presentation.screens.orders

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.teils.common.orders.data.repository.exceptions.OrderAlreadyExistsException
import com.teils.common.orders.domain.repository.OrdersRepository
import com.teils.common.orders.utils.order.OrderModel
import com.teils.common.orders.utils.order.OrderType
import com.teils.core.vibration.presentation.ProdVibrator
import com.teils.core.vibration.presentation.ProdVibratorMode
import com.teils.feature.orders.utils.orderimport.OrderImportError
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
internal class OrdersScreenViewModel @Inject constructor(
    private val ordersRepository: OrdersRepository,
    private val vibrator: ProdVibrator,
) : ViewModel() {

    private var allOrders: List<OrderModel> = emptyList()

    private val _sortFromNewest = MutableStateFlow(true)
    val sortFromNewest: StateFlow<Boolean> = _sortFromNewest

    private val _selectedOrderTypeFilters = MutableStateFlow(OrderType.entries.toSet())
    val selectedOrderTypeFilters: StateFlow<Set<OrderType>> = _selectedOrderTypeFilters

    private val _showOrderImportError = MutableStateFlow(false)
    val showOrderImportError: StateFlow<Boolean> = _showOrderImportError

    private val _orderImportError = MutableStateFlow<OrderImportError?>(null)
    val orderImportError: StateFlow<OrderImportError?> = _orderImportError

    private val _orders = MutableStateFlow<List<OrderModel>?>(null)
    val orders: StateFlow<List<OrderModel>?> = _orders

    private val _showExportBottomSheet = MutableStateFlow(false)
    val showExportBottomSheet: StateFlow<Boolean> = _showExportBottomSheet

    private val _orderToExport = MutableStateFlow<OrderModel?>(null)
    val orderToExport: StateFlow<OrderModel?> = _orderToExport

    fun loadOrders() = viewModelScope.launch {
        allOrders = withContext(Dispatchers.IO) { ordersRepository.getOrdersList() }
        applyFiltersAndSort()
    }

    fun toggleSortMode() {
        _sortFromNewest.value = !_sortFromNewest.value
        applyFiltersAndSort()
    }

    fun toggleFilter(orderType: OrderType) {
        _selectedOrderTypeFilters.update { current ->
            if (orderType in current) current - orderType
            else current + orderType
        }
        applyFiltersAndSort()
    }

    fun exportOrder(order: OrderModel) {
        _orderToExport.value = order
        _showExportBottomSheet.value = true
    }

    fun hideExportBottomSheet() {
        _showExportBottomSheet.value = false
    }

    fun deleteOrder(orderId: Long) = viewModelScope.launch(Dispatchers.IO) {
        allOrders = allOrders.filter { it.id != orderId }
        applyFiltersAndSort()
        ordersRepository.deleteOrderById(orderId)
    }

    fun importOrder(uri: Uri) = viewModelScope.launch(Dispatchers.IO) {
        hideImportError()
        ordersRepository.importOrder(uri).fold(
            onSuccess = {
                vibrator.vibrate(ProdVibratorMode.DOUBLE_CLICK)
                loadOrders()
            },
            onFailure = {
                _orderImportError.value =
                    if (it is OrderAlreadyExistsException) OrderImportError.ALREADY_EXISTS
                    else OrderImportError.WRONG_FILE
                _showOrderImportError.value = true
            }
        )
    }

    fun hideImportError() {
        _showOrderImportError.value = false
    }

    private fun applyFiltersAndSort() {
        _orders.value = allOrders.filter { it.type in selectedOrderTypeFilters.value }
            .let { list ->
                if (sortFromNewest.value) list.sortedByDescending { it.createdAt }
                else list.sortedBy { it.createdAt }
            }
    }
}