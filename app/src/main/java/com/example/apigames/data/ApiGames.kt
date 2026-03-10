package com.example.apigames.data

import com.example.apigames.model.GameModel
import com.example.apigames.util.Constants.Companion.ENDPOINT
import com.example.apigames.util.Constants.Companion.API_KEY
import retrofit2.Response
import retrofit2.http.GET

interface ApiGames {
    @GET(ENDPOINT + API_KEY)
    suspend fun getGames() : Response<GameModel>
}