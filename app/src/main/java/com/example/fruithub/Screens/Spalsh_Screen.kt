package com.example.fruithub.Screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fruithub.R

@Composable
fun splashScreen(modifier: Modifier = Modifier){

    Column(modifier = Modifier.fillMaxSize(),Arrangement.Center,Alignment.CenterHorizontally) {

        Image(painter = painterResource(R.drawable.shopping_basket),
            contentDescription = null,
        modifier.size(184.dp,206.dp)

        )
        Text(
            text = "Welcome",
            fontSize = 24.sp
        )
    }

}

@Composable
@Preview(showBackground = true)
fun spalshScreenPrev(){
    splashScreen()
}