package com.example.consultapaisesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import com.example.consultapaisesapp.Models.Pais
import com.example.consultapaisesapp.Services.ApiRestContries
import com.example.consultapaisesapp.ui.theme.ConsultaPaisesAppTheme
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import retrofit2.HttpException
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp

import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

//necesaria para el viewModel
import androidx.lifecycle.viewmodel.compose.viewModel


import com.example.consultapaisesapp.Models.PaisesViewModel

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
    modifier : Modifier,
    viewModel: PaisesViewModel = viewModel() // Se conecta al ViewModel
) {

    val tokenTexto = stringResource(id = R.string.token_paises_service)

    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
        Button(onClick = {

            println(tokenTexto)
            viewModel.consultarPaises(tokenTexto)
        }) {
            Text("Consultar países")
        }

        LazyColumn {
            items(viewModel.listaPaises) { pais ->
                //Text("País: ${pais.names?.common ?: "Sin nombre"}")
                CardFilledExample("País: ${pais.names?.common ?: "Sin nombre"}","Hola")
            }
        }

    }
}


/*
@Composable
fun HomeScreen(
    modifier: Modifier
){
    // TOKEN
    val tokenTexto = stringResource(id = R.string.token_paises_service)

    val scope = rememberCoroutineScope ()

    // Al actualizarse, Compose redibuja el LazyColumn automáticamente
    var listaPaises by remember { mutableStateOf<List<Pais>>(emptyList()) }

    //botonConsultar()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)

    ) {


        //INICIA BOTON CONSULTAR PAISES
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



                    val miToken = "Bearer $tokenTexto"

                    try {

                        //val respuesta = servicio.descargarGet(miToken)

                        // async inicia la descarga y devuelve un objeto 'Deferred' (una promesa de resultado)
                        val dataGet = async {
                            servicio.descargarGet(miToken)
                        }

                        // .await() espera a que async termine y obtiene la RespuestaPaises real
                        val respuesta = dataGet.await()

                        //val listaPaises = respuesta.data.objects
                        listaPaises = respuesta.data.objects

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

        //TERMINA BOTON CONSULTAR PAISES

        LazyColumn {
            items(items = listaPaises) { pais ->
                /*
                Text(
                    text = "País: ${pais.names?.common ?: "Sin nombre"}",
                    modifier = Modifier.padding(vertical = 8.dp)
                )*/
                //Text("País: ${pais.names?.common ?: "Sin nombre"}")
                CardFilledExample("País: ${pais.names?.common ?: "Sin nombre"}","Hola")
            }
        }
    }
}

*/


@Composable
fun CardFilledExample(title : String, subtitle: String){
    Card (
        colors = CardDefaults.cardColors(
            containerColor = Color(114,138,178)
        ),
        modifier = Modifier
            .width(300.dp)
            .height(300.dp)
    ) {
        Column()
        {
            Text(
                text = title,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .padding(
                        start = 10.dp,
                        top = 5.dp
                    )
            )

            Text(
                text = subtitle,
                fontSize = 16.sp,
                modifier = Modifier.padding(
                    start = 10.dp,
                    bottom = 5.dp
                )
            )
            /*

            Image(
                painter = painterResource(R.drawable.dragon),
                contentDescription = title,
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(),
                contentScale = ContentScale.Crop

            )*/

        }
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

