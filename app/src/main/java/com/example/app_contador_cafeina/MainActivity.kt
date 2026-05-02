package com.example.app_contador_cafeina

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            App_Contador_Cafe()
        }
    }
}

@Composable
fun App_Contador_Cafe() {
    var tazas by remember { mutableStateOf(0) }

    fun añadir() { tazas++ }
    fun reinicio() { tazas = 0 }

    App_Contador_Cafe_Pantalla(
        tazas = tazas,
        añadir_taza = ::añadir,
        Reinicio = ::reinicio
    )
}


@Composable
fun App_Contador_Cafe_Pantalla(
    tazas: Int,
    añadir_taza: () -> Unit,
    Reinicio: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Tazas de café: $tazas",
            fontSize = 32.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(
                   onClick = añadir_taza,
                   enabled = tazas<10
            ) {
                Text("Añadir taza")
            }
            Button(onClick = Reinicio) {
                Text(" Reiniciar")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        if (tazas >= 10) {

            Text(
                text = "¡Demasiada cafeína!",
                color = Color.Red,
                fontSize = 20.sp
            )
        }
    }
}