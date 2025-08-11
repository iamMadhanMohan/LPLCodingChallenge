package com.madhan.lplcodingchallenge.presentation.commentlist

import app.cash.turbine.test
import com.madhan.lplcodingchallenge.domain.model.Comment
import com.madhan.lplcodingchallenge.domain.usecase.GetCommentsUseCase
import com.madhan.lplcodingchallenge.presentation.common.UiState
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class CommentListViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    private lateinit var getCommentsUseCase: GetCommentsUseCase
    private lateinit var viewModel: CommentListViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher) // Override Main dispatcher
        getCommentsUseCase = mockk()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain() // Reset Main dispatcher after tests
    }

    @Test
    fun `when use case returns comments, uiState should be Success`() = runTest {
        val fakeComments = listOf(
            Comment(1, 1, "madhan", "madhan@test.com", "First comment"),
            Comment(1, 2, "mohan", "mohan@test.com", "Second comment")
        )
        coEvery { getCommentsUseCase() } returns flow {
            emit(Result.success(fakeComments))
        }

        viewModel = CommentListViewModel(getCommentsUseCase)

        viewModel.uiState.test {
            assertEquals(UiState.Loading, awaitItem())
            val successState = awaitItem() as UiState.Success
            assertEquals(fakeComments, successState.data)
        }
    }

    @Test
    fun `when use case returns error, uiState should be Error`() = runTest {
        coEvery { getCommentsUseCase() } returns flow {
            emit(Result.failure(Exception("Network error")))
        }

        viewModel = CommentListViewModel(getCommentsUseCase)

        viewModel.uiState.test {
            assertEquals(UiState.Loading, awaitItem())
            val errorState = awaitItem() as UiState.Error
            assertEquals("Network error", errorState.message)
        }
    }
}
