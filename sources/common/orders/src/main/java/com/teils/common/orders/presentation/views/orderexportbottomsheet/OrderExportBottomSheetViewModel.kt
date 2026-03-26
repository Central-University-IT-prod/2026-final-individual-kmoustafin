package com.teils.common.orders.presentation.views.orderexportbottomsheet

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.teils.common.orders.domain.repository.OrdersRepository
import com.teils.common.orders.utils.export.OrderExportFileType
import com.teils.common.orders.utils.export.OrderExportStatus
import com.teils.common.orders.utils.order.OrderModel
import com.teils.core.vibration.presentation.ProdVibrator
import com.teils.core.vibration.presentation.ProdVibratorMode
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
internal class OrderExportBottomSheetViewModel @Inject constructor(
    private val ordersRepository: OrdersRepository,
    private val vibrator: ProdVibrator,
) : ViewModel() {

    private val _orderExportStatus =
        MutableStateFlow<OrderExportStatus>(OrderExportStatus.NotCompleted)
    val orderExportStatus: StateFlow<OrderExportStatus> = _orderExportStatus

    fun downloadOrderFile(order: OrderModel, fileType: OrderExportFileType) {
        viewModelScope.launch {
            _orderExportStatus.value = withContext(Dispatchers.IO) {
                ordersRepository.exportOrder(order, fileType).fold(
                    onSuccess = {
                        vibrator.vibrate(ProdVibratorMode.DOUBLE_CLICK)
                        OrderExportStatus.Success
                    },
                    onFailure = {
                        vibrator.vibrate(ProdVibratorMode.MEDIUM_VIBRATION)
                        OrderExportStatus.Error
                    }
                )
            }
        }
    }

    fun resetExportStatus() {
        _orderExportStatus.value = OrderExportStatus.NotCompleted
    }
}