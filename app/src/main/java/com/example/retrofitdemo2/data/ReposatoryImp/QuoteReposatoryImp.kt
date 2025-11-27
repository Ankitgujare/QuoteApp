package com.example.retrofitdemo2.data.ReposatoryImp

import android.util.Log
import com.example.retrofitdemo2.data.dto.Quote
import com.example.retrofitdemo2.domain.Reposatory.QuoteReposatory.QuoteReposatory
import com.example.retrofitdemo2.domain.Reposatory.QuotesApi
import javax.inject.Inject

class QuoteReposatoryImp @Inject constructor(
    val api: QuotesApi
) : QuoteReposatory {
    override suspend fun getQuotes(): List<Quote> {
        return try {
            val response = api.getAllQuotes()
            Log.d("QuoteReposatoryImp", "Response successful: ${response.isSuccessful}")
            Log.d("QuoteReposatoryImp", "Response body: ${response.body()}")
            Log.d("QuoteReposatoryImp", "Response error: ${response.errorBody()?.string()}")
            response.body()?.quotes ?: emptyList()
        } catch (e: Exception) {
            Log.e("QuoteReposatoryImp", "Error fetching quotes", e)
            emptyList()
        }
    }
}