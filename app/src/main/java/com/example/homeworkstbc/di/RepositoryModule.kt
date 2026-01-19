package com.example.homeworkstbc.di

import com.example.homeworkstbc.data.repository.category.CategoryRepositoryImpl
import com.example.homeworkstbc.data.repository.datastore.DataStoreRepositoryImpl
import com.example.homeworkstbc.data.repository.log_in.LogInRepositoryImpl
import com.example.homeworkstbc.data.repository.product.ProductRepositoryImpl
import com.example.homeworkstbc.data.repository.register.RegisterRepositoryImpl
import com.example.homeworkstbc.domain.repository.CategoryRepository
import com.example.homeworkstbc.domain.repository.DataStoreRepository
import com.example.homeworkstbc.domain.repository.LogInRepository
import com.example.homeworkstbc.domain.repository.ProductRepository
import com.example.homeworkstbc.domain.repository.RegisterRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindLoginRepository(impl: LogInRepositoryImpl): LogInRepository

    @Binds
    @Singleton
    abstract fun bindRegisterRepository(impl: RegisterRepositoryImpl): RegisterRepository

    @Binds
    @Singleton
    abstract fun bindProductRepository(impl: ProductRepositoryImpl): ProductRepository

    @Binds
    @Singleton
    abstract fun bindCategoryRepository(impl: CategoryRepositoryImpl): CategoryRepository

    @Binds
    @Singleton
    abstract fun bindDataStoreRepository(impl: DataStoreRepositoryImpl): DataStoreRepository

}