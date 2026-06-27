package com.example.labo6.remote

import com.example.labo6.model.MealResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    //Definimos el endpoint de la api
    @GET("search.php")
    suspend fun getMeals(@Query("s") searchQuery: String = ""): MealResponse
}