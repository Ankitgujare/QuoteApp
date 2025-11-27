package com.example.retrofitdemo2.presentation.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.retrofitdemo2.data.dto.Quote
import com.example.retrofitdemo2.data.dto.Quotes
import kotlin.text.Typography.quote

@Composable
fun QuoteCard(
     quote: Quote,
     modifier:Modifier=Modifier
) {

    //Card will be here
     Column(
          horizontalAlignment = Alignment.CenterHorizontally

     ) {

          //Author TextView
          Text(text = quote.author,
               modifier=Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
               fontSize = 22.sp,
               overflow = TextOverflow.Ellipsis,
               fontFamily =MaterialTheme.typography.titleLarge.fontFamily,
               fontWeight = FontWeight.Bold,
               maxLines = 1

          )



          //Quotes TextView
          Text(text = quote.quote,
               modifier=Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
               fontSize = 12.sp,
               overflow = TextOverflow.Ellipsis,
               fontFamily =MaterialTheme.typography.bodySmall.fontFamily,
               fontWeight = FontWeight.Bold,
               maxLines = 1

          )
     }
}





@Preview(showSystemUi = true)
@Composable
fun QuoteCardPreview() {


}