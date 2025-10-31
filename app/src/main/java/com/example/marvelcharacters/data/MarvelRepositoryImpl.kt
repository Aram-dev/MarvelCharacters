package com.example.marvelcharacters.data

import com.example.marvelcharacters.domain.MarvelRepository
import com.example.marvelcharacters.domain.model.MarvelCharacter

class MarvelRepositoryImpl(private val api: Api) : MarvelRepository {
    override suspend fun getMarvelCharacters(
        apiKey: String,
        hash: String,
        ts: String,
        offset: String,
        limit: String
    ): List<MarvelCharacter> =
        api.getMarvelCharacters(
            apiKey,
            hash,
            ts,
            offset,
            limit,
        ).data.results
}