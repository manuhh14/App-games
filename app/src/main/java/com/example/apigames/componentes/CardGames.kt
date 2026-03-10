package com.example.apigames.componentes

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.apigames.model.GameList

@Composable
fun CardGame(game: GameList, onClick: ()-> Unit){
    Card(
        shape = RoundedCornerShape(5.dp),
        modifier = Modifier.padding(10.dp)
            .shadow(40.dp).clickable{ onClick() }
    ) {
        MainImagen(imagenUrl = game.background_image)
    }
}

@Composable
fun MainImagen(imagenUrl: String){
    AsyncImage(
        model = imagenUrl,
        contentDescription = "Imagen del videojuego",
        contentScale = ContentScale.Crop,
        modifier = Modifier.fillMaxWidth().height(250.dp)
    )
}