package com.example.primeraapp.composables

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.primeraapp.R

/**
 * Composable que muestra una pantalla de perfil de usuario.
 *
 * Esta pantalla está dividida verticalmente en dos mitades:
 * - La mitad superior contiene una imagen de perfil circular.
 * - La mitad inferior muestra un mensaje de bienvenida con el nombre del usuario.
 *
 * El layout utiliza un `Column` para organizar las dos mitades y `Box` para centrar
 * el contenido dentro de cada mitad.
 */
@Composable
fun PantallaPerfil(){
    Column(
        modifier = Modifier.fillMaxSize().background(Color.White), // Ajustarse a la pantalla
        horizontalAlignment = Alignment.CenterHorizontally,

    ){
        // Mitad superior
        Box(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            contentAlignment = Alignment.Center
        ){
            // Contenido de la mitad superior
            Image(
                painter = painterResource(id = R.drawable.gato2),
                contentDescription = "Imagen de perfil",
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(250.dp).clip(CircleShape)
            )
        }

        // Mitad inferior
        Box(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            contentAlignment = Alignment.Center
        ){
            // Contenido de la mitad inferior
            Text(
                text = "Bienvenido, Tilin!",
                fontSize = 55.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Preview
@Composable
fun PantallaPerfilPreview(){
    PantallaPerfil()
}