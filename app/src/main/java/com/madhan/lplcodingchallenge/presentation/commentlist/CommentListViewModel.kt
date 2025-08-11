package com.madhan.lplcodingchallenge.presentation.commentlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.madhan.lplcodingchallenge.domain.model.Comment
import com.madhan.lplcodingchallenge.domain.usecase.GetCommentsUseCase
import com.madhan.lplcodingchallenge.presentation.common.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CommentListViewModel @Inject constructor(
    private val getCommentsUseCase: GetCommentsUseCase
) : ViewModel() {

    // Holds the current UI state
    private val _uiState = MutableStateFlow<UiState<List<Comment>>>(UiState.Loading)
    val uiState: StateFlow<UiState<List<Comment>>> = _uiState.asStateFlow()

    // Load comments when ViewModel starts
    init {
        fetchComments()
    }

    // Get comments and update UI state
    fun fetchComments() {
        viewModelScope.launch {
            getCommentsUseCase().collect { result ->
                result
                    .onSuccess { comments ->
                        _uiState.value = UiState.Success(comments)
                    }
                    .onFailure { throwable ->
                        _uiState.value = UiState.Error(
                            throwable.message ?: "An unknown error occurred"
                        )
                    }
            }
        }
    }
}
