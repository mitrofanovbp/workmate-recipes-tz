package com.workmate.recipes.presentation.screens.details

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.workmate.recipes.domain.model.Recipe
import com.workmate.recipes.domain.usecase.ObserveRecipeDetails
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class DetailsViewModel @Inject constructor(
    observe: ObserveRecipeDetails,
    savedStateHandle: SavedStateHandle
) : ViewModel() {
    private val id: Long = checkNotNull(savedStateHandle["id"])
    val recipe: StateFlow<Recipe?> =
        observe(id).stateIn(viewModelScope, SharingStarted.Lazily, null)
}
