package com.example.presentation.screen.form_field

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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core_ui.theme.Blue
import com.example.core_ui.theme.GetTheme
import com.example.core_ui.theme.Spacing.space12
import com.example.presentation.component.DynamicFormBuilder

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
        Spacer(modifier = Modifier.height(space12))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = stringResource(com.example.core_resource.R.string.e_auth),
                color = GetTheme.colors.textPrimary,
                style = GetTheme.typography.medium
            )

            Text(
                text = stringResource(com.example.core_resource.R.string.register),
                color = Blue,
                style = GetTheme.typography.large
            )

        }

        Spacer(modifier = Modifier.height(space12))

        DynamicFormBuilder(
            section = state.formFields,
            userAnswers = state.userAnswers,
            onValueChange = { fieldId, newValue ->
                onEvent.invoke(FormsEvent.OnValueChange(fieldId, newValue))
            },
            onSubmit = {
                onEvent.invoke(FormsEvent.OnRegisterClick)
            }
        )
    }
}

