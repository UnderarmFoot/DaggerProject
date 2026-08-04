package com.example.core.data

import com.example.core.api.SecondServerDataSource
import javax.inject.Inject

class SecondServerDataSourceImpl @Inject constructor(
    private val secondApi: SecondApi
) : SecondServerDataSource {

    override fun loadSecond(): String {
        val request = secondApi.getSecond().request()
        return "Second server fake request: ${request.method} ${request.url}"
    }
}
