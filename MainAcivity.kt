package com.example.mylogin

import android.R
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mylogin.ui.theme.MyLoginTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyLoginTheme {
                PantallaLogin()
            }
        }
    }
}
@Composable
Fun AppNavegacion(){
    val navController = rememberNavController()
    NavHost(navController = navController, starDestination = 'Login'){
        composable("Login"){
            PantallaLogin(
                onLoginSucess = {
                    usuario -> navController.navigate(route = "bienvenida/$usuario")
                }
            )
        }
        composable(
            route = "bienvenida/$usuario"
            arguments = listOf(navArgument(name="usuario"){type=NavType.StringType})
        ){
            backStackEntry ->
            val usuario = backStackEntry.arguments?.getString(key = "usuario") ?:""
            PantallaBienvenida(
                nombre = usuario,
                onItemClick = {
                    mensaje ->
                    navController.navigate(routs = "detalle/$mensaje")
                },
                onLogout = {
                    navController.popBackStack(route = "Login",inclusive = false)
                }
            )
            composable(
                route = "bienvenida/{mensaje"
                        arguments = listOf(navArgument(name="mensaje"){type=NavType.StringType})
            ) { backStackEntry ->
                val mensaje = backStackEntry.arguments?.getString(key = "mensaje") ?: ""
                PantallaDetalle(
                    mensaje = mensaje,
                    onBack = {navController.popBackStack()}
                )
            }
        }
    }
}
@Composable
fun PantallaLogin(onLoginSuccess : (string)-> Unit ){
    var usuario by remember { mutableStateOf("")}
    var password by remember {mutableStateOf("")}
    var mensaje by remember {mutableStateOf("")}

//    var loggedIn by remember {mutableStateOf(false)}
//
//    if(loggedIn){
//        PantallaBienvenida(usuario)
//
//    }else {
//        }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text("Iniciar Sesión",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(12.dp))

        TextField(
            value = usuario,
            onValueChange = { usuario = it},
            label = {Text("Ingresa tu Usuario")},
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        TextField(
            value = password,
            onValueChange = { password = it},
            label = {Text("Ingresa tu Contraseña")},
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(25.dp))
        Button(
            onClick = {
                if (usuario == "will" && password == "1245"){
                    onLoginSuccess(usuario)
                }else{
                    mensaje ="Usuario o Contraseña Incorrecta"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {Text("Inicia Sesión")

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                mensaje, color = Color.Red
            )
        }
    }
}

@Composable
fun PantallaBienvenida(
    nombre : String
    onItemClick : (String) -> Unit,
    onLogout : () -> Unit
){

    val mensajes = listOf(
        "Mensaje 1 : Bienvenido a la app",
        "Mensaje 2 : Revisa notificaciones",
        "Mensaje 3 : Configura tu perfil",
        "Mensaje 4 : Cierre sesion al terminar"
    )

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text("Bienvenido $nombre",
            style = MaterialTheme.typography.headlineLarge
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text("Has iniciado Sesion Correctamente")

        Spacer(modifier = Modifier.height(24.dp))

        LazyColumn (
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ){
            items(mensajes){mensaje ->
//                Text(
//                    text = mensaje,
//                    style = MaterialTheme.typography.bodyMedium,
//                    modifier = Modifier
//                        .background(Color.Yellow)
//                        .padding(8.dp)
//                )

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    colors = CardDefaults.cardColors(
                        contentColor = Color.LightGray
                    ),
                    elevation = CardDefaults.cardElevation(4.dp)
                ){
                    Row(
                        modifier = Modifier
                            .padding(alt = 12.dp),
                            .fillMaxWidth(),
                        horizontalArragment = Arragment.Star,
                        verticalAligment = Aligment.CenterVertically
                    ){
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = "info",
                            tint = Color.Black
                        )
                    Text(
                        text = mensaje,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
                }

            }
        }
    }

}
@Composable
fun PantallaDetalle(
  mensaje : String,
  onBack : () -> Unit
){
    Column (
        modifier = Modifier.fillMaxSize().padding(all=24.dp),
        verticalArragment = Arragment.Top,
        horizontalAligment = Aligment.CenterHorizontally
    ){
            Text(
                text = mensaje,
                style = MaterialTheme.typography,bodyLarge
            )
    }
}
@Preview(showBackground = true)
@Composable
fun myPreview(){
    MyLoginTheme {
        Surface {
            //Cambia aqui por la funcion
            // Composable que necesites ver
            PantallaBienvenida("Will")
        }
    }
}