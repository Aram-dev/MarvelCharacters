package com.example.marvelcharacters.domain.impl

import com.example.marvelcharacters.data.Constants.API_KEY
import com.example.marvelcharacters.data.Constants.HASH
import com.example.marvelcharacters.data.Constants.LIMIT
import com.example.marvelcharacters.data.Constants.OFFSET
import com.example.marvelcharacters.data.Constants.TIMESTAMP
import com.example.marvelcharacters.domain.MarvelCharactersUseCase
import com.example.marvelcharacters.domain.MarvelRepository
import com.example.marvelcharacters.domain.model.MarvelCharacter

class MarvelCharactersUseCaseImpl(
    val repo: MarvelRepository
): MarvelCharactersUseCase {
    override suspend fun getMarvelCharacters(): List<MarvelCharacter> = repo.getMarvelCharacters(
        apiKey = API_KEY,
        hash = HASH,
        ts = TIMESTAMP,
        offset = OFFSET,
        limit = LIMIT
    )
}