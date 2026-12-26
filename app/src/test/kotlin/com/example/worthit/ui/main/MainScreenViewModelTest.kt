package com.example.worthit.ui.main

import com.example.worthit.data.DataRepository
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class MainScreenViewModelTest {

  private val testDispatcher = UnconfinedTestDispatcher()

  @Before
  fun setUp() {
    Dispatchers.setMain(testDispatcher)
  }

  @After
  fun tearDown() {
    Dispatchers.resetMain()
  }

  @Test
  fun uiState_initiallyLoading() = runTest(testDispatcher) {
    val viewModel = MainScreenViewModel(FakeDataRepository(flow { }))
    assertEquals(MainScreenUiState.Loading, viewModel.uiState.first())
  }

  @Test
  fun uiState_onDataLoaded_emitsSuccess() = runTest(testDispatcher) {
    val upstream = MutableSharedFlow<List<String>>()
    val viewModel = MainScreenViewModel(FakeDataRepository(upstream))
    assertEquals(MainScreenUiState.Loading, viewModel.uiState.value)

    val collectJob = backgroundScope.launch(testDispatcher) { viewModel.uiState.collect {} }
    val expected = listOf("Sample")
    upstream.emit(expected)

    assertEquals(MainScreenUiState.Success(expected), viewModel.uiState.value)
    collectJob.cancel()
  }

  @Test
  fun uiState_onRepositoryError_emitsError() = runTest(testDispatcher) {
    val viewModel = MainScreenViewModel(FakeDataRepository(flow { throw IllegalStateException("Boom") }))

    val collectJob = backgroundScope.launch(testDispatcher) { viewModel.uiState.collect {} }

    val state = viewModel.uiState.value
    assertTrue(state is MainScreenUiState.Error)
    assertEquals("Boom", (state as MainScreenUiState.Error).throwable.message)
    collectJob.cancel()
  }
}

private class FakeDataRepository(
  override val data: Flow<List<String>>,
) : DataRepository
