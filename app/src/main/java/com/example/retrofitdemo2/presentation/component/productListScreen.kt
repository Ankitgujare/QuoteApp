package com.example.retrofitdemo2.presentation.component

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.retrofitdemo2.presentation.QuotesViewModel.QuotesViewModel

@Composable
fun productListscreen(
    quotesViewModel: QuotesViewModel
) {
    val quote  by quotesViewModel.quotes.collectAsState()
    val isLoading by quotesViewModel.Loading.collectAsState()
    
    Log.d("productListscreen", "Quotes size: ${quote.size}, isLoading: $isLoading")


    Box(modifier = Modifier
        .fillMaxSize(),
        contentAlignment = Alignment.Center
        ){

        when{

          isLoading->{
              CircularProgressIndicator()
          }

            quote.isEmpty()->{
                Text(text = "No Product Available")
            }


            else->{

                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(quote) { quote ->
                        QuoteCard(quote = quote)
                    }
                }
            }


        }


    }


}