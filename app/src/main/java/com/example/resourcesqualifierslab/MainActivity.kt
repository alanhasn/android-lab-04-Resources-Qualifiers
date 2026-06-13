package com.example.resourcesqualifierslab

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            ResourcesScreen()
        }
    }
}

@Composable
fun ResourcesScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                colorResource(
                    R.color.screen_background
                )
            )
            .padding(dimensionResource(R.dimen.content_padding)),

        verticalArrangement = Arrangement.Center,

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Image(
            painter = painterResource(
                R.drawable.android_logo
            ),

            contentDescription = null,

            modifier = Modifier.size(dimensionResource(R.dimen.logo_size))
        )

        Spacer(
            modifier = Modifier.height(dimensionResource(R.dimen.content_padding))
        )

        Text(
            text = stringResource(
                R.string.welcome_message
            ),

            color = colorResource(
                R.color.main_text
            ),

            fontSize = dimensionResource(R.dimen.title_text_size).value.sp
        )

        Spacer(
            modifier = Modifier.height(dimensionResource(R.dimen.content_padding))
        )

        Button(
            onClick = {},
            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(R.color.button_background),
                contentColor = colorResource(R.color.button_text)
            )
        ) {

            Text(
                text = stringResource(
                    R.string.click_me
                )
            )

        }
    }
}