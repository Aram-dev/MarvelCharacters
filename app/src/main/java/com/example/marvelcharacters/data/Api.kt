package com.example.marvelcharacters.data

import com.example.marvelcharacters.data.model.MarvelResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface Api {

    @GET("https://gateway.marvel.com/v1/public/characters")
    suspend fun getMarvelCharacters(
        @Path("apiKey") apiKey: String,
        @Path("hash") hash: String,
        @Path("ts") ts: String,
        @Path("offset") offset: String,
        @Path("limit") limit: String,
    ): MarvelResponse
}