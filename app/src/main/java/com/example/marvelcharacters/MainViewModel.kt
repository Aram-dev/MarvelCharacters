package com.example.marvelcharacters

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.marvelcharacters.domain.MarvelCharactersUseCase
import com.example.marvelcharacters.domain.model.MarvelCharacter
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainViewModel(private val useCase: MarvelCharactersUseCase) : ViewModel() {

    val charactersState by mutableStateOf(listOf<MarvelCharacter>())

    init {
        viewModelScope.launch(Dispatchers.IO) {
            useCase.getMarvelCharacters()
        }
    }
}