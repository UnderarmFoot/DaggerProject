package com.example.core.di

import com.example.core.api.FirstServerDataSource
import com.example.core.api.SecondServerDataSource
import dagger.Component

@Component(
    modules = [
        NetworkModule::class,
        DataSourceModule::class
    ]
)
interface CoreComponent {

    fun firstServerDataSource(): FirstServerDataSource

    fun secondServerDataSource(): SecondServerDataSource

    @Component.Factory
    interface Factory {
        fun create(): CoreComponent
    }
}
