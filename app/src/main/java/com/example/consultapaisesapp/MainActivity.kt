package com.example.consultapaisesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.consultapaisesapp.Services.ApiRestContries
import com.example.consultapaisesapp.ui.theme.ConsultaPaisesAppTheme
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import retrofit2.HttpException
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ConsultaPaisesAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    /*
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )*/

                    HomeScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun HomeScreen(
    modifier: Modifier
){

    botonConsultar()

}


@Composable
fun botonConsultar(){
// Alcance de corrutina seguro para Jetpack Compose
    val scope = rememberCoroutineScope ()

    Button(
        onClick = {
            //scope.launch en lugar de runBlocking
            //async necesita un scope padre (launch) para poder ejecutarse sin trabar la pantalla
            scope.launch {
                val retrofit = Retrofit.Builder()
                    .baseUrl("https://api.restcountries.com/")
                    .addConverterFactory(GsonConverterFactory.create())
                    .build()

                val servicio = retrofit.create(ApiRestContries::class.java)

                // TOKEN
                val miToken = "Bearer rc_live_7d9615487649446bb6d224bbab8714a7"

                try {

                    //val respuesta = servicio.descargarGet(miToken)

                    // async inicia la descarga y devuelve un objeto 'Deferred' (una promesa de resultado)
                    val dataGet = async {
                        servicio.descargarGet(miToken)
                    }

                    // .await() espera a que async termine y obtiene la RespuestaPaises real
                    val respuesta = dataGet.await()

                    val listaPaises = respuesta.data.objects

                    listaPaises.forEach { pais ->
                        println("País: ${pais.names?.common} | Capital: ${pais.capitals?.firstOrNull()?.name}")
                    }
                    //println("EXITO::::: $lista")
                } catch (e: HttpException) {
                    println("ERROR::::: ${e.code()} ::::: ${e.localizedMessage}")
                } catch (e: Exception) {
                    // Atrapa otros errores (ej. sin internet)
                    println("ERROR GENERAL::::: ${e.localizedMessage}")
                }
            }
        }
    ) {
        Text(text = "Consultar países")
    }
}


/*

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ConsultaPaisesAppTheme {
        Greeting("Android")
    }
}*/

