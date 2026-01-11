package com.example.homeworkstbc.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.homeworkstbc.data.remote.apiService.UserApiService
import com.example.homeworkstbc.data.remote.model.UsersDto

class UserPagingSource(
    private val apiService: UserApiService
) : PagingSource<Int, UsersDto.UserModelDto>() {
    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, UsersDto.UserModelDto> {
        return try {
            val currentPage = params.key ?: 1

            val response = apiService.getUsers(currentPage)

            if (!response.isSuccessful) {
                return LoadResult.Error(Exception("HTTP Error ${response.code()}"))
            }

            val responseBody = response.body()

            if (response.isSuccessful && responseBody != null) {
                val nextKey = if (currentPage < responseBody.totalPages) currentPage + 1 else null

                LoadResult.Page(
                    data = responseBody.data,
                    prevKey = if (currentPage == 1) null else currentPage - 1,
                    nextKey = nextKey
                )
            } else {
                LoadResult.Error(Exception("Failed to load data"))
            }
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, UsersDto.UserModelDto>): Int? {
        val anchorPosition = state.anchorPosition ?: return null
        val page = state.closestPageToPosition(anchorPosition) ?: return null

        return page.nextKey?.minus(1) ?: page.prevKey?.plus(1)
    }
}