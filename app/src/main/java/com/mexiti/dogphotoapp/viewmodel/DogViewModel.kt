package com.mexiti.dogphotoapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mexiti.dogphotoapp.model.DogPhoto
import com.mexiti.dogphotoapp.network.DogApi
import kotlinx.coroutines.launch
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.io.IOException

sealed interface DogUiState {
    // MODIFICACIÓN: Ahora 'Success' contendrá un String con el JSON.
    data class Success(val jsonText: String) : DogUiState
    object Error : DogUiState
    object Loading : DogUiState
}

class DogViewModel : ViewModel() {
    var dogUiState: DogUiState by mutableStateOf(DogUiState.Loading)
        private set

    init {
        getTenDogPhotosAsJson() // Cambiamos el nombre para mayor claridad
    }

    private fun getTenDogPhotosAsJson() {
        viewModelScope.launch {
            dogUiState = try {
                val validPhotos = mutableListOf<DogPhoto>()

                while (validPhotos.size < 10) {
                    val photo = DogApi.retrofitService.getPhoto()
                    if (isImageUrl(photo.url)) {
                        validPhotos.add(photo)
                    }
                }

                // MODIFICACIÓN: Convierte la lista de objetos a un String con formato JSON.
                // Usamos Json { prettyPrint = true } para que el texto se vea ordenado y con saltos de línea.
                val jsonString = Json { prettyPrint = true }.encodeToString(validPhotos)

                DogUiState.Success(jsonString)

            } catch (e: IOException) {
                DogUiState.Error
            }
        }
    }

    private fun isImageUrl(url: String): Boolean {
        return url.endsWith(".jpg", ignoreCase = true) ||
                url.endsWith(".jpeg", ignoreCase = true) ||
                url.endsWith(".png", ignoreCase = true) ||
                url.endsWith(".gif", ignoreCase = true)
    }
}