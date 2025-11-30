package com.example.homeworkstbc.data.auth

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.homeworkstbc.data.auth.apiService.UserApiService
import com.example.homeworkstbc.data.auth.model.UsersDto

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

            val usersList = response.body() ?: throw NullPointerException("Response body is null")

            val nextKey = if (currentPage < usersList.totalPages) currentPage + 1 else null

            LoadResult.Page(
                data = usersList.data,
                prevKey = if (currentPage == 1) null else currentPage - 1,
                nextKey = nextKey
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, UsersDto.UserModelDto>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }
}