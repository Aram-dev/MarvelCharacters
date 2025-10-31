package com.example.marvelcharacters

import android.os.Bundle
import android.util.Log.e
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.key.Key.Companion.F
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.marvelcharacters.data.Api
import com.example.marvelcharacters.data.MarvelRepositoryImpl
import com.example.marvelcharacters.domain.MarvelCharactersUseCase
import com.example.marvelcharacters.domain.MarvelRepository
import com.example.marvelcharacters.domain.impl.MarvelCharactersUseCaseImpl
import com.example.marvelcharacters.ui.theme.MarvelCharactersTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val repo: MarvelRepository = MarvelRepositoryImpl()
        val useCase: MarvelCharactersUseCase = MarvelCharactersUseCaseImpl(repo)
        val viewModel = MainViewModel(useCase)

        setContent {
            MarvelCharactersTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    MainScreen(
                        modifier = Modifier.padding(innerPadding),
                        viewModel
                    )
                }
            }
        }
    }
}

@Composable
fun MainScreen(modifier: Modifier = Modifier, viewModel: MainViewModel) {

    val items = viewModel.charactersState

    LazyColumn(
        modifier = modifier,
    ) {
        items(items.size) {
            Row {
                Column {
                    Text(text = items[it].name)
                    Text(text = items[it].description)
                }
            }
        }

    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MarvelCharactersTheme {

    }
}