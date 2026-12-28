package com.example.flagguesser

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

import com.example.flagguesser.ui.FlagQuizApp
import com.example.flagguesser.ui.theme.FlagGuesserTheme


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContent {

            FlagGuesserTheme {

                FlagQuizApp()

            }

        }

    }

}