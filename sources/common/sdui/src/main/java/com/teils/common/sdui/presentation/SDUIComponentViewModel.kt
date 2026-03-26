package com.teils.common.sdui.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.teils.common.sdui.domain.repository.SDUIRepository
import com.yandex.div.data.DivParsingEnvironment
import com.yandex.div.json.ParsingErrorLogger
import com.yandex.div2.DivData
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.util.Locale

@HiltViewModel(assistedFactory = SDUIComponentViewModel.Factory::class)
internal class SDUIComponentViewModel @AssistedInject constructor(
    @Assisted private val componentId: String,
    private val sduiRepository: SDUIRepository,
) : ViewModel() {

    @AssistedFactory
    interface Factory {
        fun create(componentId: String): SDUIComponentViewModel
    }

    companion object {
        private const val BASE_LAYOUT_TAG = "card"
    }

    private val _component = MutableStateFlow<DivData?>(null)
    val component: StateFlow<DivData?> = _component

    init {
        viewModelScope.launch {
            _component.value = withContext(Dispatchers.IO) {
                sduiRepository.loadComponentById(
                    id = componentId,
                    language = Locale.getDefault().language,
                ).getOrNull()?.asDivData()
            }
        }
    }

    private fun JSONObject.asDivData(): DivData? =
        optJSONObject(BASE_LAYOUT_TAG)?.let { cardJson ->
            DivData(DivParsingEnvironment(ParsingErrorLogger.LOG), cardJson)
        }
}
