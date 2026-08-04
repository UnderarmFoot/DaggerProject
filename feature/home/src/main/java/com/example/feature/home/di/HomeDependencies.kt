package com.example.feature.home.di

import com.example.core.api.FirstServerDataSource
import com.example.core.api.SecondServerDataSource

interface HomeDependencies {
    fun firstServerDataSource(): FirstServerDataSource

    fun secondServerDataSource(): SecondServerDataSource
}
