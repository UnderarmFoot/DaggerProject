package com.example.core.data

import com.example.core.api.FirstServerDataSource
import javax.inject.Inject

class FirstServerDataSourceImpl @Inject constructor(
    private val firstApi: FirstApi
) : FirstServerDataSource {

    override fun loadFirst(): String {
        val request = firstApi.getFirst().request()
        return "First server fake request: ${request.method} ${request.url}"
    }
}
