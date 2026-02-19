package com.example.primeraapp.composables

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.primeraapp.R

@Composable
fun PantallaInicio(){
    Column(
        modifier = Modifier.fillMaxSize().background(Color(0xFFFFE3B3)), // Ajustarse a la pantalla
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
        ){

        // Container blanco completo
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .shadow(elevation = 10.dp, shape = RoundedCornerShape(16.dp))
                .background(Color.White),

            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ){
            // Texto de crear un perfil
            Box(
                modifier = Modifier.weight(1f).fillMaxWidth().padding(16.dp),
                contentAlignment = Alignment.Center
            ){
                IconButton({}, modifier = Modifier.align(Alignment.CenterStart)){
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "")
                }

                Text(
                    text = "Create Profile",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            }

            // Botones de genero
            Row(
                modifier = Modifier.weight(1f).fillMaxWidth(0.8f),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ){
                Button({},
                    modifier = Modifier.weight(1f).height(45.dp),
                    colors = ButtonDefaults.buttonColors(Color(0xFFA0D468)),
                    shape = RoundedCornerShape(16.dp)
                ){
                    Icon(Icons.Filled.Favorite, contentDescription = "")
                    Text("  Boy", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                }

                Spacer(Modifier.width(30.dp))

                Button({},
                    modifier = Modifier.weight(1f).height(45.dp),
                    colors = ButtonDefaults.buttonColors(Color(0xFFEC87C0)),
                    shape = RoundedCornerShape(16.dp)
                ){
                    Icon(Icons.Filled.Favorite, contentDescription = "")
                    Text("  Girl", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                }
            }

            // Imagen
            Box(
                modifier = Modifier.weight(3f).fillMaxWidth(),
                contentAlignment = Alignment.Center
            ){
                Image(
                    painter = painterResource(id = R.drawable.gatosapp),
                    contentDescription = "Imagen de inicio",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.size(350.dp)
                )
            }

            // Edad
            Column(
                modifier = Modifier.weight(1.5f).fillMaxWidth(0.9f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ){
                Text(
                    text = "Your Age",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.height(20.dp))

                Text(
                    modifier = Modifier.fillMaxWidth(),
                    text = "3 4 5 6 7",
                    fontSize = 46.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            }

            // Guardar
            Box(
                modifier = Modifier.weight(1f).fillMaxWidth(),
                contentAlignment = Alignment.Center
            ){
                Button({},
                    modifier = Modifier.fillMaxWidth(0.8f).height(45.dp),
                    colors = ButtonDefaults.buttonColors(Color(0xFF4FC1E9)),
                    shape = RoundedCornerShape(16.dp)
                ){
                    Text("Save", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Preview
@Composable
fun PantallaInicioPreview(){
    PantallaInicio()
}
