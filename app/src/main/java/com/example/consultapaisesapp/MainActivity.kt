package com.example.consultapaisesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

//necesaria para el viewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import coil.request.ImageRequest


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

                   // HomeScreen(modifier = Modifier.padding(innerPadding))
                    AppNavigation(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}


@Composable
fun AppNavigation(
    modifier: Modifier = Modifier,
    // Creamos el ViewModel paraa poder compartirlo entre ambas pantallas
    viewModel: PaisesViewModel = viewModel()
) {

    val navController = rememberNavController()


    NavHost(
        navController = navController,
        startDestination = "lista_paises",
        modifier = modifier
    ) {
        // Pantalla principal con el botón y la lista
        composable (route = "lista_paises") {
            HomeScreen(
                viewModel = viewModel,
                onPaisClick = { pais ->
                    viewModel.seleccionarPais(pais)
                    navController.navigate("detalle_pais") // Navega a la ruta 2
                }
            )
        }

        // Pantalla de detalle del país seleccionado
        composable(route = "detalle_pais") {
            DetallePaisScreen(
                viewModel = viewModel,
                onVolver = {
                    navController.popBackStack()
                }
            )
        }
    }
}



@Composable
fun HomeScreen(
    //modifier : Modifier,
    //viewModel: PaisesViewModel = viewModel() // Se conecta al ViewModel
    viewModel: PaisesViewModel,
    onPaisClick: (com.example.consultapaisesapp.Models.Pais) -> Unit
) {

    val tokenTexto = stringResource(id = R.string.token_paises_service)

    //Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Button(onClick = {

                println(tokenTexto)
                viewModel.consultarPaises(tokenTexto)
            }) {
                Text("Consultar países")
            }

        /*
            LazyColumn {
                items(viewModel.listaPaises) { pais ->
                    //Text("País: ${pais.names?.common ?: "Sin nombre"}")
                    CardFilledExample("País: ${pais.names?.common ?: "Sin nombre"}","Hola")
                }
            }

         */

        LazyColumn {
            items(viewModel.listaPaises) { pais ->
                val requestImage = ImageRequest.Builder(LocalContext.current)
                    //.data("País: ${pais.names?.common ?: "Sin nombre"}")
                    .data("${pais.flag?.url_png ?: ""}")
                    .build()

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        // Al tocar el elemento, ejecutamos el clic hacia el detalle
                        .clickable { onPaisClick(pais) }
                        .padding(vertical = 12.dp)
                ) {

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically // Centra verticalmente texto
                    ) {
                        Text(
                            text = "País: ${pais.names?.common ?: "Sin nombre"}",
                            fontSize = 18.sp,
                            modifier = Modifier
                                .weight(1f)
                                .padding(end = 12.dp) // Espacio de separación entre el texto y la bandera
                        )
                        if (requestImage.data != "") {


                            AsyncImage(
                                model = requestImage,
                                //placeholder = painterResource(R.drawable.loading),
                                placeholder = painterResource(R.drawable.ic_launcher_foreground),
                                //error = painterResource(R.drawable.error),
                                error = painterResource(R.drawable.ic_launcher_background),
                                contentDescription = "Imagen de fondo",
                                //contentScale = ContentScale.Fit,
                                modifier =
                                    Modifier
                                        .width(80.dp),
                                        //.clip(RoundedCornerShape(50.dp)),
                                onLoading = { _ ->
                                    println("onLoading...")
                                },
                                onError = { _ ->
                                    println("onError...")
                                },
                                onSuccess = { _ ->
                                    println("onSuccess...")
                                },
                            )
                        }

                    }

                    /*
                    Text(
                        text = "País: ${pais.names?.common ?: "Sin nombre"}",
                        fontSize = 18.sp
                    )

                     */

                    //CardFilledExample("País: ${pais.names?.common ?: "Sin nombre"}","Hola")


                }
                HorizontalDivider()

            }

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



@Composable
fun DetallePaisScreen(
    viewModel: PaisesViewModel,
    onVolver: () -> Unit
) {

    val pais = viewModel.paisSeleccionado

    val requestImage = ImageRequest.Builder(LocalContext.current)
        //.data("País: ${pais.names?.common ?: "Sin nombre"}")
        .data(pais?.flag?.url_png ?: "")
        .build()


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),

        verticalArrangement = Arrangement.Center
    ) {
        Button(onClick = onVolver) {
            Text(text = "← Volver a la lista")
        }

        Spacer(modifier = Modifier.height(24.dp))



        if (requestImage.data != "") {


            AsyncImage(
                model = requestImage,
                //placeholder = painterResource(R.drawable.loading),
                placeholder = painterResource(R.drawable.ic_launcher_foreground),
                //error = painterResource(R.drawable.error),
                error = painterResource(R.drawable.ic_launcher_background),
                contentDescription = "Imagen de fondo",
                //contentScale = ContentScale.Fit,
                modifier =
                    Modifier
                        //.width(80.dp),
                        .fillMaxWidth(),
                //.clip(RoundedCornerShape(50.dp)),
                onLoading = { _ ->
                    println("onLoading...")
                },
                onError = { _ ->
                    println("onError...")
                },
                onSuccess = { _ ->
                    println("onSuccess...")
                },
            )
        }else{
            Text(text = "No hay bandera en el recurso")
        }
    }
}

