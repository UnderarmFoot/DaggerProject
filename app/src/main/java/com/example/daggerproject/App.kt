package com.example.daggerproject

import android.app.Application
import com.example.core.di.CoreComponent
import com.example.core.di.DaggerCoreComponent
import com.example.daggerproject.di.AppComponent
import com.example.daggerproject.di.DaggerAppComponent
import com.example.feature.home.di.DaggerHomeComponent
import com.example.feature.home.di.HomeComponent

class App : Application() {

    lateinit var coreComponent: CoreComponent
        private set

    lateinit var appComponent: AppComponent
        private set

    lateinit var homeComponent: HomeComponent
        private set

    override fun onCreate() {
        super.onCreate()

        coreComponent = DaggerCoreComponent.factory().create()
        appComponent = DaggerAppComponent.factory().create(coreComponent)
        homeComponent = DaggerHomeComponent.factory().create(appComponent)
    }
}
