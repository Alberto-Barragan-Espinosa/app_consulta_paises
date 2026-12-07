package com.example.consultapaisesapp.Services

import com.example.consultapaisesapp.Models.RespuestaPaises
import retrofit2.http.GET
import retrofit2.http.Header

interface ApiRestContries {
    //https://api.restcountries.com/countries/v5?limit=100&pretty=1
    //https://api.restcountries.com/countries/v5

    @GET("countries/v5?limit=100&pretty=1")
    suspend fun descargarGet(
        @Header("Authorization") token: String
    ): RespuestaPaises

}