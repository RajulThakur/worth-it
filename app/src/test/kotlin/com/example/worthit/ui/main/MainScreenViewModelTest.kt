package com.example.worthit.ui.main

import com.example.worthit.data.DataRepository
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.flow.toList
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
  fun uiState_initiallyLoading() = runTest {
    val viewModel = MainScreenViewModel(FakeDataRepository(flow { }))
    assertEquals(MainScreenUiState.Loading, viewModel.uiState.first())
  }

  @Test
  fun uiState_onDataLoaded_emitsSuccess() = runTest {
    val expected = listOf("Sample")
    val viewModel = MainScreenViewModel(FakeDataRepository(flow { emit(expected) }))

    val states = viewModel.uiState.take(2).toList()

    assertEquals(MainScreenUiState.Loading, states[0])
    assertEquals(MainScreenUiState.Success(expected), states[1])
  }

  @Test
  fun uiState_onRepositoryError_emitsError() = runTest {
    val failure = IllegalStateException("Boom")
    val viewModel = MainScreenViewModel(FakeDataRepository(flow { throw failure }))

    val states = viewModel.uiState.take(2).toList()

    assertEquals(MainScreenUiState.Loading, states[0])
    assertTrue(states[1] is MainScreenUiState.Error)
    assertEquals("Boom", (states[1] as MainScreenUiState.Error).throwable.message)
  }
}

private class FakeDataRepository(
  override val data: Flow<List<String>>,
) : DataRepository
