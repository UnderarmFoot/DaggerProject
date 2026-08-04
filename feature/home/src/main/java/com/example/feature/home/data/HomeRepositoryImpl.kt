package com.example.feature.home.data

import com.example.core.api.FirstServerDataSource
import com.example.core.api.SecondServerDataSource
import com.example.feature.home.domain.HomeRepository
import com.example.feature.home.domain.HomeResult
import javax.inject.Inject

class HomeRepositoryImpl @Inject constructor(
    private val firstServerDataSource: FirstServerDataSource,
    private val secondServerDataSource: SecondServerDataSource
) : HomeRepository {

    override fun loadHome(): HomeResult {
        return HomeResult(
            firstServerMessage = firstServerDataSource.loadFirst(),
            secondServerMessage = secondServerDataSource.loadSecond()
        )
    }
}
