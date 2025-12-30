package com.example.homework28.presentation.screen.category

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homework28.domain.model.Category
import com.example.homework28.domain.usecase.GetCategoriesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

@OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
@HiltViewModel
class CategoryViewModel @Inject constructor(
    private val getCategoriesUseCase: GetCategoriesUseCase
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")

    private val _filteredCategoriesState = MutableStateFlow<List<Category>>(emptyList())
    val filteredCategoriesState: StateFlow<List<Category>> = _filteredCategoriesState.asStateFlow()

    init {
        observeSearchQuery()
    }

    private fun observeSearchQuery() {
        _searchQuery
            .debounce(500L)
            .flatMapLatest { query ->
                getCategoriesUseCase(query)
            }
            .onEach {
                _filteredCategoriesState.value = it
            }
            .launchIn(viewModelScope)
    }

    fun search(query: String) {
        _searchQuery.value = query
    }
}
