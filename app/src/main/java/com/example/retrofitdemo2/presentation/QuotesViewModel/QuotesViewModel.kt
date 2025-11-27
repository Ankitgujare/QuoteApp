package com.example.retrofitdemo2.presentation.QuotesViewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.retrofitdemo2.data.ReposatoryImp.QuoteReposatoryImp
import com.example.retrofitdemo2.data.dto.Quote
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class QuotesViewModel @Inject constructor(
    val quoteReposatoryImp: QuoteReposatoryImp
) : ViewModel() {
    //Create States for Loading or Not
    private var _Loading = MutableStateFlow<Boolean>(false)
    //Read Only version of it
    val Loading: StateFlow<Boolean> = _Loading

    //state for the response from Api
    private var _quotes = MutableStateFlow<List<Quote>>(emptyList())
    val quotes: StateFlow<List<Quote>> = _quotes


    init {
        loadProducts()
    }

    fun loadProducts() {
        _Loading.value = true
        viewModelScope.launch {

            try {
                val quoteLists = quoteReposatoryImp.getQuotes()
                Log.d("QuotesViewModel", "Received quotes: ${quoteLists.size}")
                _quotes.value = quoteLists
            } catch (e: Exception) {
                Log.e("QuotesViewModel", "Error loading products", e)
                e.printStackTrace()
            } finally {
                _Loading.value = false
            }
        }

    }


}