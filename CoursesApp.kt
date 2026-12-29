package com.example.task2

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Grain
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

data class Topic(
    val name: String,
    val availableCourses: Int,
    @DrawableRes val imageRes: Int
)

@Composable
fun CoursesApp() {
    val topics = listOf(
        Topic("Architecture", 58, R.drawable.lemon_tree),
        Topic("Automotive", 30, R.drawable.dice_1),
        Topic("Biology", 90, R.drawable.lemon_squeeze),
        Topic("Crafts", 121, R.drawable.dice_2),
        Topic("Business", 78, R.drawable.lemon_drink),
        Topic("Culinary", 118, R.drawable.dice_3),
        Topic("Design", 423, R.drawable.lemon_restart),
        Topic("Ecology", 28, R.drawable.dice_4),
        Topic("Engineering", 67, R.drawable.lemon_tree),
        Topic("Fashion", 92, R.drawable.dice_5),
        Topic("Finance", 100, R.drawable.lemon_squeeze),
        Topic("Film", 165, R.drawable.dice_6),
        Topic("Gaming", 37, R.drawable.lemon_drink),
        Topic("Geology", 290, R.drawable.lemon_restart)
    )


    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(8.dp)
    ) {
        items(topics) { topic ->
            TopicCard(topic)
        }
    }
}

@Composable
fun TopicCard(topic: Topic, modifier: Modifier = Modifier) {
    Card(modifier = modifier) {
        Row {
            Image(
                painter = painterResource(id = topic.imageRes),
                contentDescription = topic.name,
                modifier = Modifier
                    .size(width = 68.dp, height = 68.dp)
                    .aspectRatio(1f),
                contentScale = ContentScale.Crop
            )
            Column {
                Text(
                    text = topic.name,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 1,
                    modifier = Modifier.padding(
                        start = 12.dp,
                        top = 12.dp,
                        end = 8.dp,
                        bottom = 8.dp
                    )
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Filled.Grain,
                        contentDescription = null,
                        modifier = Modifier
                            .padding(start = 12.dp)
                            .size(16.dp)
                    )
                    Text(
                        text = topic.availableCourses.toString(),
                        style = MaterialTheme.typography.labelMedium,
                        modifier = Modifier.padding(start = 6.dp)
                    )
                }
            }
        }
    }
}
