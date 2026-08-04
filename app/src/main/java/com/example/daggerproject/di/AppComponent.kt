package com.example.daggerproject.di

import com.example.core.di.CoreComponent
import com.example.feature.home.di.HomeDependencies
import dagger.Component

@Component(
    dependencies = [
        CoreComponent::class
    ]
)
interface AppComponent : HomeDependencies {

    @Component.Factory
    interface Factory {
        fun create(
            coreComponent: CoreComponent
        ): AppComponent
    }
}
