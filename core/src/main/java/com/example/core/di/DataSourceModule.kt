package com.example.core.di

import com.example.core.api.FirstServerDataSource
import com.example.core.api.SecondServerDataSource
import com.example.core.data.FirstServerDataSourceImpl
import com.example.core.data.SecondServerDataSourceImpl
import dagger.Binds
import dagger.Module

@Module
interface DataSourceModule {

    @Binds
    fun bindFirstServerDataSource(
        impl: FirstServerDataSourceImpl
    ): FirstServerDataSource

    @Binds
    fun bindSecondServerDataSource(
        impl: SecondServerDataSourceImpl
    ): SecondServerDataSource
}
