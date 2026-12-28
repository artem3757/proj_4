package com.example.flagguesser.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll

import androidx.compose.material3.*

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import com.example.flagguesser.ui.FlagQuizViewModel

import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed


@Composable
fun QuizScreen(

    viewModel: FlagQuizViewModel,

    onFinish: () -> Unit

) {

    val state by viewModel.uiState.collectAsState()

    val question = state.currentQuestion

    if (question == null) {

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {

            Text("Вопрос не найден")

        }

        return
    }


    val progress = (
            state.currentQuestionIndex + 1
            ).toFloat() / state.questions.size


    Column(

        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),

        verticalArrangement = Arrangement.spacedBy(18.dp)

    ) {


        Row(

            modifier = Modifier.fillMaxWidth(),

            horizontalArrangement = Arrangement.SpaceBetween

        ) {

            Text(

                text = "ВОПРОС ${state.currentQuestionIndex + 1} / ${state.questions.size}",

                color = MaterialTheme.colorScheme.secondary,

                style = MaterialTheme.typography.titleSmall

            )


            Text(

                text = "СЧЁТ: ${state.score}",

                color = MaterialTheme.colorScheme.primary,

                style = MaterialTheme.typography.titleMedium

            )

        }



        Box(

            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.surfaceVariant)

        ) {

            Box(

                modifier = Modifier
                    .fillMaxWidth(progress)
                    .fillMaxHeight()
                    .background(MaterialTheme.colorScheme.primary)

            )

        }


        Spacer(modifier = Modifier.height(10.dp))



        Text(

            text = "Найди правильный флаг",

            style = MaterialTheme.typography.titleLarge

        )



        Surface(

            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(18.dp),

            color = MaterialTheme.colorScheme.surface,

            tonalElevation = 3.dp

        ) {

            Column(

                modifier = Modifier.padding(24.dp),

                horizontalAlignment = Alignment.CenterHorizontally

            ) {

                Text(

                    text = "Какой флаг принадлежит стране?",

                    color = MaterialTheme.colorScheme.secondary

                )


                Spacer(modifier = Modifier.height(12.dp))


                Text(

                    text = question.country.name,

                    style = MaterialTheme.typography.headlineMedium

                )

            }

        }


        Spacer(modifier = Modifier.height(5.dp))


        Text(

            text = "ВЫБЕРИ ОДИН ВАРИАНТ",

            style = MaterialTheme.typography.labelLarge,

            color = MaterialTheme.colorScheme.secondary

        )


        LazyVerticalGrid(

            columns = GridCells.Fixed(2),

            modifier = Modifier
                .fillMaxWidth()
                .height(190.dp),

            horizontalArrangement = Arrangement.spacedBy(12.dp),

            verticalArrangement = Arrangement.spacedBy(12.dp),

            userScrollEnabled = false

        ) {

            itemsIndexed(question.options) { index, option ->

                val isAnswered = state.selectedOptionCode != null

                val isCorrect = option.code == question.country.code

                val isSelected = option.code == state.selectedOptionCode


                val cardColor = when {

                    !isAnswered -> MaterialTheme.colorScheme.surface

                    isCorrect -> androidx.compose.ui.graphics.Color(0xFF28553B)

                    isSelected -> androidx.compose.ui.graphics.Color(0xFF613B3B)

                    else -> MaterialTheme.colorScheme.surface

                }


                Surface(

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(85.dp)
                        .clickable(
                            enabled = !isAnswered
                        ) {
                            viewModel.selectOption(option)
                        },

                    shape = RoundedCornerShape(16.dp),

                    color = cardColor,

                    tonalElevation = 3.dp

                ) {

                    Box(

                        contentAlignment = Alignment.Center

                    ) {

                        Text(

                            text = option.flag,

                            fontSize = 48.sp

                        )

                    }

                }

            }

        }

        if (state.selectedOptionCode != null) {


            val answerIsCorrect =
                state.selectedOptionCode == question.country.code


            Text(

                text = if (answerIsCorrect) {

                    "Правильно! Отличная работа!"

                } else {

                    "Неправильно! Правильный ответ: ${question.country.flag} ${question.country.name}"

                },

                color = if (answerIsCorrect) {

                    MaterialTheme.colorScheme.primary

                } else {

                    MaterialTheme.colorScheme.error

                },

                style = MaterialTheme.typography.titleMedium

            )

            Button(

                onClick = {

                    if (viewModel.nextQuestion()) {

                        onFinish()

                    }

                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp)

            ) {

                Text(

                    text = if (
                        state.currentQuestionIndex == state.questions.lastIndex
                    ) {

                        "ПОКАЗАТЬ РЕЗУЛЬТАТ"

                    } else {

                        "СЛЕДУЮЩИЙ ВОПРОС"

                    }

                )

            }

        } else {

            Text(

                text = "Выбери один из четырёх флагов.",

                color = MaterialTheme.colorScheme.secondary

            )

        }

    }

}