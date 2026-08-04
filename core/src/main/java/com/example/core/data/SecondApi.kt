package com.example.core.data

import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.http.GET

interface SecondApi {
    @GET("second")
    fun getSecond(): Call<ResponseBody>
}
