package com.example.task2

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

data class Affirmation(
    val text: String,
    @DrawableRes val imageResourceId: Int
)

@Composable
fun AffirmationsApp() {
    val affirmationsList = listOf(
        Affirmation("I am strong.", R.drawable.image1),
        Affirmation("I believe in myself.", R.drawable.image2),
        Affirmation("Each day is a new opportunity to grow and be a better version of myself.", R.drawable.image3),
        Affirmation("Every challenge in my life is an opportunity to learn from.", R.drawable.image4),
        Affirmation("I have so much to be grateful for.", R.drawable.image5)
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
    ) {
        items(affirmationsList) { affirmation ->
            AffirmationCard(
                affirmation = affirmation,
                modifier = Modifier.padding(8.dp)
            )
        }
    }
}

@Composable
fun AffirmationCard(affirmation: Affirmation, modifier: Modifier = Modifier) {
    Card(modifier = modifier) {
        Column {
            Image(
                painter = painterResource(affirmation.imageResourceId),
                contentDescription = affirmation.text,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(194.dp),
                contentScale = ContentScale.Crop
            )
            Text(
                text = affirmation.text,
                modifier = Modifier.padding(16.dp),
                style = MaterialTheme.typography.headlineSmall
            )
        }
    }
}
