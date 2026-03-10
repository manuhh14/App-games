package com.example.apigames.repositorio

import com.example.apigames.data.ApiGames
import com.example.apigames.model.GameList
import javax.inject.Inject

class GameRepository @Inject constructor(private val apiGames: ApiGames) {
    suspend fun getGames(): List<GameList>?{
        val response= apiGames.getGames()

        if (response.isSuccessful){
            return response.body()?.results
        }
        return null
    }
}