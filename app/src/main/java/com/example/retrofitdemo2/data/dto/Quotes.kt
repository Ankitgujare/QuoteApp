package com.example.retrofitdemo2.data.dto

data class Quotes(
    val limit: Int,
    val quotes: List<Quote>,
    val skip: Int,
    val total: Int
)