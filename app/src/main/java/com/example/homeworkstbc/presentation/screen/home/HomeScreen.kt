package com.example.homeworkstbc.presentation.screen.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.homeworkstbc.presentation.screen.home.model.Category
import com.example.homeworkstbc.presentation.screen.home.model.Product
import com.example.homeworkstbc.presentation.theme.AppBg
import com.example.homeworkstbc.presentation.theme.CategoryBg
import com.example.homeworkstbc.presentation.theme.CategoryTextColor
import com.example.homeworkstbc.presentation.theme.Green

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel(),
) {
    val state: HomeState by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.onEvent(HomeEvent.FetchProducts)
        viewModel.onEvent(HomeEvent.FetchCategories)
    }

    HomeContent(state = state, onEvent = viewModel::onEvent)
}

@Composable
private fun HomeContent(
    state: HomeState,
    onEvent: (HomeEvent) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBg)
            .padding(30.dp)
    ) {
        Spacer(modifier = Modifier.height(20.dp))

        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            items(items = state.categories, key = { it.id }) { category ->
                CategoryItem(category, onClick = { onEvent(HomeEvent.OnCategoryClick(category)) })
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(10.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            items(items = state.filteredItems, key = { it.id }) { product ->
                ProductItem(product, onClick = { onEvent(HomeEvent.OnFavoriteClick(product)) })
            }
        }
    }
}

@Composable
private fun CategoryItem(category: Category, onClick: () -> Unit) {
    val categoryBackgroundColor = if (category.isSelected) Green else CategoryBg
    val categoryTextColor = if (category.isSelected) Color.White else CategoryTextColor

    Box(
        modifier = Modifier
            .background(categoryBackgroundColor, RoundedCornerShape(8.dp))
            .clickable(onClick = onClick)
            .padding(vertical =  8.dp, horizontal = 16.dp)
    ) {
        Text(
            text = category.category,
            color = categoryTextColor,
            fontSize = 16.sp,
            modifier = Modifier.align(Alignment.Center)
        )
    }

}

@Composable
private fun ProductItem(product: Product, onClick: () -> Unit) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(0.8f)
                .clip(RoundedCornerShape(24.dp))
                .background(Color(0xFFF3F3F3))
        ) {
            AsyncImage(
                model = product.image,
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            FavoriteButton(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(12.dp),
                isFavorite = product.isSelected,
                onClick = { onClick() }
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(text = product.title, color = Color.Gray, fontSize = 12.sp)
        Text(
            text = "$${product.price}",
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            color = Color.White
        )
    }
}

@Composable
private fun FavoriteButton(
    modifier: Modifier,
    isFavorite: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = modifier
            .size(36.dp)
            .shadow(elevation = 4.dp, shape = CircleShape)
            .background(color = Color.White, shape = CircleShape)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
            contentDescription = "Favorite",
            tint = Color.Red,
            modifier = Modifier.size(20.dp)
        )
    }
}


//@Composable
//@Preview(showBackground = true)
//fun HomeContentPreview() {
//    HomeworksTbcTheme {
//        HomeContent(
//            state = HomeState(),
//        )
//    }
//}