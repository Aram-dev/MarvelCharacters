package com.example.marvelcharacters.domain

import com.example.marvelcharacters.domain.model.MarvelCharacter

interface MarvelCharactersUseCase {
    suspend fun getMarvelCharacters(): List<MarvelCharacter>
}