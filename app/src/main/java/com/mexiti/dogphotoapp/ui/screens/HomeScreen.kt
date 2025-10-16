package com.mexiti.dogphotoapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.mexiti.dogphotoapp.R
import com.mexiti.dogphotoapp.viewmodel.DogUiState

@Composable
fun HomeScreen(
    dogUiState: DogUiState,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp)
) {
    when (dogUiState) {
        is DogUiState.Loading -> LoadingScreen(modifier = modifier.fillMaxSize())
        // MODIFICACIÓN: Llama a una nueva función para mostrar el texto JSON.
        is DogUiState.Success -> JsonDisplayScreen(dogUiState.jsonText, modifier = modifier.fillMaxSize().padding(contentPadding))
        is DogUiState.Error -> ErrorScreen(modifier = modifier.fillMaxSize())
    }
}

/**
 * Nuevo Composable para mostrar el texto JSON en una vista con scroll.
 */
@Composable
fun JsonDisplayScreen(jsonText: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.padding(16.dp)
    ) {
        // Usamos verticalScroll para poder desplazarnos si el texto es muy largo.
        Text(
            text = jsonText,
            modifier = Modifier.verticalScroll(rememberScrollState())
        )
    }
}

// Ya no necesitas DogPhotCard ni PhotosGridScreen, pero puedes dejarlos aquí.

@Composable
fun LoadingScreen(modifier: Modifier = Modifier) {
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        Image(
            painter = painterResource(id = R.drawable.loader),
            contentDescription = "Loading"
        )
    }
}

@Composable
fun ErrorScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.error_load),
            contentDescription = "Error Loading"
        )
        Text(text = stringResource(R.string.problem_with_connection))
    }
}