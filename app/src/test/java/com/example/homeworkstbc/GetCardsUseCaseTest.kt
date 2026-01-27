package com.example.homeworkstbc

import com.example.homeworkstbc.domain.common.Resource
import com.example.homeworkstbc.domain.model.GetCard
import com.example.homeworkstbc.domain.repository.CardsRepository
import com.example.homeworkstbc.domain.usecase.GetCardsUseCase
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@ExperimentalCoroutinesApi
class GetCardsUseCaseTest {
    private lateinit var cardsRepository: CardsRepository
    private lateinit var getCardsUseCase: GetCardsUseCase

    @Before
    fun setUp() {
        cardsRepository = mockk()
        getCardsUseCase = GetCardsUseCase(cardsRepository)
    }

    @Test
    fun `invoke SHOULD return success from repository`() = runTest {
        // Given
        val mockCards = listOf(
            GetCard(
                id = 1,
                title = "Amazing Villa",
                location = "Tbilisi",
                number = "123",
                photo = "https://example.com/photo1.jpg",
                price = 250,
                stars = 5
            )
        )
        val mockFlow = flowOf(Resource.Success(mockCards))

        coEvery { cardsRepository.getCards() } returns mockFlow

        // When
        val resultFlow = getCardsUseCase.invoke()
        val resultResource = resultFlow.first()

        // Then
        coVerify(exactly = 1) { cardsRepository.getCards() }

        assertTrue(resultResource is Resource.Success)

        assertEquals(mockCards, (resultResource as Resource.Success).data)
    }

    @Test
    fun `invoke SHOULD return error from repository`() = runTest {
        // Given
        val errorMessage = "Network Error"
        val mockFlow = flowOf(Resource.Error(errorMessage))

        coEvery { cardsRepository.getCards() } returns mockFlow

        // When
        val resultFlow = getCardsUseCase.invoke()
        val resultResource = resultFlow.first()

        // Then
        coVerify(exactly = 1) { cardsRepository.getCards() }
        assertTrue(resultResource is Resource.Error)
        assertEquals(errorMessage, (resultResource as Resource.Error).message)
    }
}