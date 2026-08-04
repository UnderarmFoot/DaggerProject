package com.example.feature.home.di

import com.example.feature.home.domain.LoadHomeUseCase
import dagger.Component

@Component(
    dependencies = [
        HomeDependencies::class
    ],
    modules = [
        HomeModule::class
    ]
)
interface HomeComponent {

    fun loadHomeUseCase(): LoadHomeUseCase

    @Component.Factory
    interface Factory {
        fun create(
            dependencies: HomeDependencies
        ): HomeComponent
    }
}
