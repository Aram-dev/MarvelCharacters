package com.example.marvelcharacters.data.model

import com.example.marvelcharacters.domain.model.MarvelCharacter

data class MarvelData(
    val offset: Int,
    val limit: Int,
    val total: Int,
    val results: List<MarvelCharacter>,
)
