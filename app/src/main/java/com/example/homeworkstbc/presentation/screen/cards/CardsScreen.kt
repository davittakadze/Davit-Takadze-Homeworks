package com.example.homeworkstbc.presentation.screen.cards

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.homeworkstbc.R
import com.example.homeworkstbc.presentation.component.CardsPager
import com.example.homeworkstbc.presentation.theme.Typography
import com.example.homeworkstbc.presentation.theme.White

@Composable
fun CardsScreen(
    viewModel: CardsViewModel = hiltViewModel(),
) {
    val state: CardsState by viewModel.state.collectAsStateWithLifecycle()
    LaunchedEffect(Unit) {
        viewModel.onEvent(CardsEvent.GetCards)
    }

    CardsContent(
        state = state
    )
}

@Composable
private fun CardsContent(
    state: CardsState,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Text(
            modifier = Modifier
                .systemBarsPadding()
                .padding(top = 34.dp, start = 51.dp),
            text = stringResource(R.string.statistics),
            style = Typography.titleLarge,
            color = White
        )

        CardsPager(
            cards = state.cards
        )
    }
}



//@Preview
//@Composable
//private fun CardsScreenPreview() {
//    HomeworksTbcTheme {
//        CardsContent()
//    }
//}