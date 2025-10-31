package com.example.marvelcharacters.domain

import com.example.marvelcharacters.domain.model.MarvelCharacter

interface MarvelRepository {
    suspend fun getMarvelCharacters(
        apiKey: String,
        hash: String,
        ts: String,
        offset: String,
        limit: String
    ): List<MarvelCharacter>
}