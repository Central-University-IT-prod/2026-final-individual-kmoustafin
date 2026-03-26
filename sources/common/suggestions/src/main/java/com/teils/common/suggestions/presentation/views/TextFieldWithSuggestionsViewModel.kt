package com.teils.common.suggestions.presentation.views

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.teils.common.suggestions.domain.repository.SuggestionsRepository
import com.teils.common.suggestions.utils.suggestion.SuggestionsType
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.stateIn

@OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
@HiltViewModel(assistedFactory = TextFieldWithSuggestionsViewModel.Factory::class)
internal class TextFieldWithSuggestionsViewModel @AssistedInject constructor(
    @Assisted private val suggestionsType: SuggestionsType,
    private val suggestionsRepository: SuggestionsRepository
) : ViewModel() {

    @AssistedFactory
    interface Factory {
        fun create(suggestionsType: SuggestionsType): TextFieldWithSuggestionsViewModel
    }

    private var query = MutableStateFlow("")

    val suggestions: StateFlow<List<String>> = query
        .debounce(300)
        .flatMapLatest {
            flow {
                suggestionsRepository.suggest(query.value, suggestionsType)
                    .onSuccess { emit(it) }
            }
        }
        .stateIn(
            viewModelScope,
            SharingStarted.Lazily,
            emptyList(),
        )

    fun updateQuery(query: String) {
        this.query.value = query
    }

    fun clearSuggestions() {
        query.value = ""
    }
}