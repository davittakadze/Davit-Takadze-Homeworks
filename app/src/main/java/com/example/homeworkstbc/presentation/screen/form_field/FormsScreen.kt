package com.example.homeworkstbc.presentation.screen.form_field

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.homeworkstbc.presentation.component.DynamicFormBuilder
import com.example.homeworkstbc.presentation.theme.Blue
import com.example.homeworkstbc.presentation.theme.GetTheme

@Composable
fun FormsScreen(
    viewModel: FormsViewModel = hiltViewModel(),
) {
    val state = viewModel.state.collectAsStateWithLifecycle()
    LaunchedEffect(Unit) {
        viewModel.onEvent(FormsEvent.GetForm)
    }

    FormsContent(
        state = state.value,
        onEvent = viewModel::onEvent
    )
}

@Composable
private fun FormsContent(
    state: FormsState,
    onEvent: (FormsEvent) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(GetTheme.colors.background)
    ) {
        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "E AUTH,",
                color = GetTheme.colors.textPrimary,
                style = GetTheme.typography.medium
            )

            Text(
                text = "Register",
                color = Blue,
                style = GetTheme.typography.large
            )

        }

        Spacer(modifier = Modifier.height(12.dp))

        DynamicFormBuilder(
            section = state.formFields,
            userAnswers = state.userAnswers,
            errorFields = state.errorFields,
            onValueChange = { fieldId, newValue ->
                onEvent.invoke(FormsEvent.OnValueChange(fieldId, newValue))
            },
            onSubmit = {
                onEvent.invoke(FormsEvent.OnRegisterClick)
            }
        )
    }
}

