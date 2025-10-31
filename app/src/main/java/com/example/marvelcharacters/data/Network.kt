package com.example.marvelcharacters.data

import com.example.marvelcharacters.data.Constants.BASE_URL
import okhttp3.OkHttpClient
import retrofit2.Retrofit

fun getRetrofit(): Retrofit {
    return Retrofit.Builder().baseUrl(BASE_URL)
        .client(OkHttpClient.Builder().build())
        .build()
}
