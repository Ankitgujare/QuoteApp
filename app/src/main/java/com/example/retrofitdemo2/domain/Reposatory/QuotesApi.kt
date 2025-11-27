package com.example.retrofitdemo2.domain.Reposatory

import com.example.retrofitdemo2.data.dto.Quotes
import retrofit2.Response
import retrofit2.http.GET

interface QuotesApi {

    @GET("/quotes")
    suspend fun getAllQuotes(): Response<Quotes>


}