package com.example.homeworkstbc

import com.example.homeworkstbc.domain.common.Resource
import com.example.homeworkstbc.domain.model.GetCard
import com.example.homeworkstbc.domain.usecase.GetCardsUseCase
import com.example.homeworkstbc.presentation.screen.cards.CardsEvent
import com.example.homeworkstbc.presentation.screen.cards.CardsState
import com.example.homeworkstbc.presentation.screen.cards.CardsViewModel
import com.example.homeworkstbc.presentation.screen.cards.mapper.toPresentation
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@ExperimentalCoroutinesApi
class CardsViewModelTest {
    @get:Rule
    val coroutineRule = MainCoroutineRule()

    private val getCardsUseCase = mockk<GetCardsUseCase>()
    private lateinit var viewModel: CardsViewModel

    @Before
    fun setUp() {
        viewModel = CardsViewModel(getCardsUseCase)
    }

    @Test
    fun `when GetCards event is triggered, then it should return success state`() = runTest {
        // given
        val mockCards = listOf(
            GetCard(
                id = 1,
                title = "Amazing Villa",
                location = "Tbilisi",
                number = "123",
                photo = "https://picsum.photos/seed/tour10/800/1200",
                price = 250,
                stars = 5
            )
        )

        coEvery { getCardsUseCase.invoke() } returns flowOf(Resource.Success(mockCards))

        // when
        viewModel.onEvent(CardsEvent.GetCards)

        // then
        val expectedState = CardsState(
            cards = mockCards.map { it.toPresentation() },
            loader = false
        )
        assertEquals(expectedState.cards, viewModel.state.value.cards)
        assertEquals(false, viewModel.state.value.loader)
    }

    @Test
    fun `when GetCards event is triggered and returns error, then loader should be false`() =
        runTest {
            // given
            coEvery { getCardsUseCase.invoke() } returns flowOf(Resource.Error("Network Error"))

            // when
            viewModel.onEvent(CardsEvent.GetCards)

            // then
            assertEquals(false, viewModel.state.value.loader)
        }

    @Test
    fun `when GetCards returns error SHOULD complete without crashing`() = runTest {
        // given
        coEvery { getCardsUseCase.invoke() } returns flowOf(Resource.Error("Error Message"))

        // when
        viewModel.onEvent(CardsEvent.GetCards)
        advanceUntilIdle()

        // then
        assert(viewModel.state.value.cards.isEmpty())
    }
}