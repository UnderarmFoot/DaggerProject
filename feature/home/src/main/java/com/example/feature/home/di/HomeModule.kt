package com.example.feature.home.di

import com.example.feature.home.data.HomeRepositoryImpl
import com.example.feature.home.domain.HomeRepository
import dagger.Binds
import dagger.Module

@Module
interface HomeModule {

    @Binds
    fun bindHomeRepository(
        impl: HomeRepositoryImpl
    ): HomeRepository
}
