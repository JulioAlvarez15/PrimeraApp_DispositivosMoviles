package com.example.primeraapp.composables

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun ContadorCafes(modifier: Modifier){
    var contador by remember {mutableStateOf(0)}

    Column(
        modifier = modifier.fillMaxWidth().height(300.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center

    ){
        Text(text = "Tilin, te has tomado $contador cafes", textAlign = TextAlign.Center)

        Button({contador++}){
            Text("Tomar Café")
        }
    }
}

@Preview
@Composable
fun ContadorCafesPreview(){
    ContadorCafes(modifier = Modifier)
}