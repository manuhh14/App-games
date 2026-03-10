package com.example.apigames.activitys

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.apigames.componentes.CardGame
import com.example.apigames.componentes.MainTopBar
import com.example.apigames.viewModel.GamesViewModel

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun HomeActivity(viewModel: GamesViewModel) {

    Scaffold(
        topBar = {
            MainTopBar(titulo = "API Games") { }
        }
    ) {
        ContenidoHomeActivity(viewModel)
    }
}

@Composable
fun ContenidoHomeActivity(viewModel: GamesViewModel){
    val games by viewModel.games.collectAsState()

    LazyColumn(modifier = Modifier.background(Color(0x458E9EAA))) {
        items(games){item ->
            /*a qui colocare la imagen del videojuego
            * Card*/
            CardGame(item) { }
            Text(text = item.id.toString())
            Text(text = item.name)
        }
    }
}