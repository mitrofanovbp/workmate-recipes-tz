package com.workmate.recipes.presentation.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.workmate.recipes.domain.model.Recipe
import com.workmate.recipes.domain.usecase.GetPopularRecipes
import com.workmate.recipes.domain.usecase.SearchRecipes
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getPopular: GetPopularRecipes,
    private val search: SearchRecipes
) : ViewModel() {

    private val _query = MutableStateFlow("")
    private val _category = MutableStateFlow<String?>(null)

    val query = _query.asStateFlow()
    val category = _category.asStateFlow()

    val paging: StateFlow<PagingData<Recipe>> = combine(_query, _category) { q, cat -> q to cat }
        .flatMapLatest { (q, cat) -> if (q.isBlank()) getPopular(cat) else search(q, cat) }
        .cachedIn(viewModelScope)
        .stateIn(viewModelScope, SharingStarted.Lazily, PagingData.empty())

    fun setQuery(v: String) {
        _query.value = v
    }

    fun setCategory(v: String?) {
        _category.value = v
    }
}
