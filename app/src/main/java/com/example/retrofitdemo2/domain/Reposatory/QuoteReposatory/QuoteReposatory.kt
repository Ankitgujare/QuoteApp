package com.example.retrofitdemo2.domain.Reposatory.QuoteReposatory

import com.example.retrofitdemo2.data.dto.Quote
import com.example.retrofitdemo2.data.dto.Quotes

interface QuoteReposatory {

    suspend fun getQuotes():List<Quote>
}