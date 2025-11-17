package com.example.diana132_30daysapp.uii


import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.diana132_30daysapp.model.Healthy

@Composable
fun HabitCard(
    habit: Healthy,
    index: Int,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp)
            .animateContentSize()
            .clickable { expanded = !expanded }
    ) {
        Column(modifier = Modifier.padding(12.dp)) {

            // Нумерация и название
            Text(text = "${index + 1}. ${stringResource(id = habit.nameRes)}")

            Spacer(modifier = Modifier.height(8.dp))

            // Картинка фиксированного размера
            Image(
                painter = painterResource(id = habit.imageRes),
                contentDescription = stringResource(id = habit.nameRes),
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clickable { expanded = !expanded }
            )

            // Скрытое описание
            if (expanded) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = stringResource(id = habit.descriptionRes))
            }
        }
    }
}
