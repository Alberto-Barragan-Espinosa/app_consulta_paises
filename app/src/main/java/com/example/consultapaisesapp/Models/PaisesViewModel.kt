package com.example.consultapaisesapp.Models

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.consultapaisesapp.R
import com.example.consultapaisesapp.Services.ApiRestContries
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class PaisesViewModel : ViewModel() {

    // El estado ahora vive aquí y sobrevive si giras el teléfono
    var listaPaises by mutableStateOf<List<Pais>>(emptyList())
        private set

    // Guarda el pais seleccionado para mostrarlo en la vista de detalle
    var paisSeleccionado by mutableStateOf<Pais?>(null)
        private set

    // Función que se llamara al presionar un ítem del LazyColumn
    fun seleccionarPais(pais: Pais) {
        paisSeleccionado = pais
    }



    fun consultarPaises(token : String) {


        val miToken = "Bearer $token"

        // viewModelScope reemplaza a rememberCoroutineScope
        viewModelScope.launch {
            val retrofit = Retrofit.Builder()
                .baseUrl("https://api.restcountries.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build()

            val servicio = retrofit.create(ApiRestContries::class.java)

            try {
                println(miToken)
                val respuesta = servicio.descargarGet(miToken)
                listaPaises = respuesta.data.objects
            } catch (e: Exception) {
                println("ERROR::::: ${e.localizedMessage}")
            }
        }
    }
}