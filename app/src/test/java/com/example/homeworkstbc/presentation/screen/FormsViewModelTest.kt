package com.example.homeworkstbc.presentation.screen

import app.cash.turbine.test
import com.example.homeworkstbc.presentation.screen.MainDispatcherRule
import com.example.homeworkstbc.domain.common.Resource
import com.example.homeworkstbc.domain.model.GetFormField
import com.example.homeworkstbc.domain.usecase.GetFormUseCase
import com.example.homeworkstbc.presentation.SnackBarController
import com.example.homeworkstbc.presentation.screen.form_field.FormsEvent
import com.example.homeworkstbc.presentation.screen.form_field.FormsViewModel
import com.example.homeworkstbc.presentation.screen.form_field.model.FieldType
import com.example.homeworkstbc.presentation.screen.form_field.model.FormFieldUI
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.test.runTest
import org.junit.Assert
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@ExperimentalCoroutinesApi
class FormsViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var getFormUseCase: GetFormUseCase

    private lateinit var viewModel: FormsViewModel

    @Before
    fun setUp() {
        getFormUseCase = mockk()
        viewModel = FormsViewModel(getFormUseCase)
    }

    @Test
    fun `onEvent GetForm - when usecase returns success - state is updated with form fields`() =
        runTest {
            // Given
            val mockDomainData = listOf(
                listOf(
                    GetFormField(
                        fieldId = 1,
                        hint = "Name",
                        fieldType = "INPUT",
                        keyboard = null,
                        required = true,
                        isActive = true,
                        icon = "",
                    )
                )
            )
            val successFlow = flow {
                emit(Resource.Success(mockDomainData))
            }
            coEvery { getFormUseCase.invoke() } returns successFlow

            viewModel.onEvent(FormsEvent.GetForm)

            // Then
            viewModel.state.test {
                val state = awaitItem()
                Assert.assertFalse(state.loader)
                Assert.assertEquals(1, state.formFields.size)
                Assert.assertEquals("Name", state.formFields.first().first().hint)
                cancelAndConsumeRemainingEvents()
            }
        }

    @Test
    fun `onEvent GetForm - when usecase returns error - snackbar event is sent`() = runTest {
        // Given
        val errorMessage = "Network Error"
        val errorFlow = flow { emit(Resource.Error(errorMessage)) }
        coEvery { getFormUseCase.invoke() } returns errorFlow

        // When
        viewModel.onEvent(FormsEvent.GetForm)

        // Then
        SnackBarController.events.test {
            val event = awaitItem()
            Assert.assertEquals(errorMessage, event.message)
            cancelAndConsumeRemainingEvents()
        }
        Assert.assertFalse(viewModel.state.value.loader)
    }

    @Test
    fun `onEvent OnValueChange - state is updated with new user answer`() = runTest {
        // Given
        val fieldId = 1
        val newValue = "Nikoloz"

        // When
        viewModel.onEvent(FormsEvent.OnValueChange(fieldId, newValue))

        // Then
        viewModel.state.test {
            val state = awaitItem()
            Assert.assertTrue(state.userAnswers.containsKey(fieldId))
            Assert.assertEquals(newValue, state.userAnswers[fieldId])
            cancelAndConsumeRemainingEvents()
        }
    }

    @Test
    fun `onEvent OnRegisterClick - when required fields are empty - snackbar shows error`() =
        runTest {
            // Given
            val mockPresentationData = listOf(
                listOf(
                    FormFieldUI(
                        fieldId = 1,
                        fieldType = FieldType.INPUT,
                        hint = "Email",
                        required = true,
                        icon = "",
                        keyboard = null,
                        isActive = true
                    )
                )
            )

            coEvery { getFormUseCase.invoke() } returns flow {
                emit(Resource.Success(emptyList()))
            }

            viewModel.onEvent(FormsEvent.GetForm)

            viewModel.updateState { it.copy(formFields = mockPresentationData) }

            // When
            viewModel.onEvent(FormsEvent.OnRegisterClick)

            // Then
            SnackBarController.events.test {
                val event = awaitItem()
                val expectedMessage = "Fill in these fields: Email"
                Assert.assertEquals(expectedMessage, event.message)
                cancelAndConsumeRemainingEvents()
            }
        }

    @Test
    fun `onEvent OnRegisterClick - when all fields are filled - snackbar shows success`() =
        runTest {
            // Given
            val mockPresentationData = listOf(
                listOf(
                    FormFieldUI(
                        fieldId = 1,
                        fieldType = FieldType.INPUT,
                        hint = "Email",
                        required = true,
                        icon = "",
                        keyboard = null,
                        isActive = true
                    )
                )
            )
            coEvery { getFormUseCase.invoke() } returns flow { emit(Resource.Success(emptyList())) }
            viewModel.onEvent(FormsEvent.GetForm)

            viewModel.updateState {
                it.copy(
                    formFields = mockPresentationData, userAnswers = mapOf(1 to "test@example.com")
                )
            }

            // When
            viewModel.onEvent(FormsEvent.OnRegisterClick)

            // Then
            SnackBarController.events.test {
                val event = awaitItem()
                val expectedMessage = "Successful!"
                Assert.assertEquals(expectedMessage, event.message)
                cancelAndConsumeRemainingEvents()
            }
        }
}