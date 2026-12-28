package com.example.flagguesser.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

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
fun StartScreen(

    viewModel: FlagQuizViewModel,

    onStart: () -> Unit

) {


    val state by viewModel.uiState.collectAsState()


    Column(

        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),

        verticalArrangement = Arrangement.Center,

        horizontalAlignment = Alignment.CenterHorizontally

    ) {

        Text(

            text = "FLAG",

            fontSize = 48.sp,

            fontWeight = FontWeight.Bold,

            color = MaterialTheme.colorScheme.primary

        )

        Text(

            text = "GUESSER",

            fontSize = 36.sp,

            fontWeight = FontWeight.Bold,

            color = MaterialTheme.colorScheme.primary

        )


        Spacer(modifier = Modifier.height(16.dp))


        Text(

            text = "Угадай флаг страны!",

            style = MaterialTheme.typography.titleMedium,

            color = MaterialTheme.colorScheme.secondary

        )


        Spacer(modifier = Modifier.height(40.dp))


        OutlinedTextField(

            value = state.playerName,

            onValueChange = viewModel::onNameChanged,

            label = {
                Text("Имя игрока")
            },

            singleLine = true,

            modifier = Modifier.fillMaxWidth()

        )


        Spacer(modifier = Modifier.height(24.dp))


        Button(

            onClick = onStart,

            enabled = state.playerName.isNotBlank(),

            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp)

        ) {

            Text(

                text = "НАЧАТЬ ИГРУ",

                fontSize = 16.sp

            )

        }


    }

}