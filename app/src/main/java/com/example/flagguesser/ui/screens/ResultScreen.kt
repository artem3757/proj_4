package com.example.flagguesser.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import com.example.flagguesser.ui.FlagQuizViewModel


@Composable
fun ResultScreen(

    viewModel: FlagQuizViewModel,

    onRestart: () -> Unit

) {

    val state by viewModel.uiState.collectAsState()

    val resultMessage = when {

        state.score == state.questions.size -> {

            "Географический гений!"

        }

        state.score >= 6 -> {

            "Отличный результат!"

        }

        state.score >= 2 -> {

            "Хорошее начало!"

        }

        else -> {

            "Пора изучать флаги!"

        }

    }








    Column(

        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),

        verticalArrangement = Arrangement.Center,

        horizontalAlignment = Alignment.CenterHorizontally

    ) {


        Text(

            text = "ИГРА ЗАВЕРШЕНА",

            color = MaterialTheme.colorScheme.secondary,

            style = MaterialTheme.typography.titleMedium

        )


        Spacer(modifier = Modifier.height(30.dp))


        Text(

            text = "Отличная работа, ${state.playerName}!",

            style = MaterialTheme.typography.headlineSmall,

            fontWeight = FontWeight.Bold

        )


        Spacer(modifier = Modifier.height(32.dp))

        Text(

            text = "${state.score} / ${state.questions.size}",

            fontSize = 64.sp,

            fontWeight = FontWeight.Bold,

            color = MaterialTheme.colorScheme.primary

        )


        Text(

            text = "ПРАВИЛЬНЫХ ОТВЕТОВ",

            color = MaterialTheme.colorScheme.secondary,

            style = MaterialTheme.typography.labelLarge

        )


        Spacer(modifier = Modifier.height(35.dp))

        Text(

            text = resultMessage,

            style = MaterialTheme.typography.headlineSmall,

            color = MaterialTheme.colorScheme.primary

        )





        Spacer(modifier = Modifier.height(40.dp))



        Button(

            onClick = onRestart,

            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp)

        ) {

            Text(

                text = "ПРОЙТИ ЗАНОВО",

                fontSize = 16.sp

            )

        }

    }

}