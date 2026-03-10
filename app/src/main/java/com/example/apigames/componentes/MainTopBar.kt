package com.example.apigames.componentes

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainTopBar(titulo: String,
               showBackButton: Boolean= false,
                onclickBackButton: () -> Unit
               ){
    TopAppBar(
        title = { Text(text = titulo,
                    color = Color.White,
                    fontWeight = FontWeight.ExtraBold) },
        colors = TopAppBarDefaults.mediumTopAppBarColors(
            containerColor =  Color(0xFF262628)
        )
    )
}