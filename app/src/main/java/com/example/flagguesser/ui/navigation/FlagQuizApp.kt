package com.example.flagguesser.ui

import androidx.compose.runtime.Composable

import androidx.compose.ui.Modifier

import androidx.compose.material3.Scaffold
import androidx.compose.material3.MaterialTheme

import androidx.lifecycle.viewmodel.compose.viewModel

import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

import com.example.flagguesser.ui.screens.StartScreen
import com.example.flagguesser.ui.screens.QuizScreen
import com.example.flagguesser.ui.screens.ResultScreen
import androidx.compose.foundation.layout.padding


object Routes {

    const val START = "start"

    const val QUIZ = "quiz"

    const val RESULT = "result"

}


@Composable
fun FlagQuizApp() {

    val navController = rememberNavController()

    val viewModel: FlagQuizViewModel = viewModel()

    Scaffold(

        containerColor = MaterialTheme.colorScheme.background

    ) { innerPadding ->



        NavHost(

            navController = navController,

            startDestination = Routes.START,

            modifier = Modifier.padding(innerPadding)

        ) {



            composable(Routes.START) {

                StartScreen(

                    viewModel = viewModel,

                    onStart = {


                        if (viewModel.startQuiz()) {

                            navController.navigate(Routes.QUIZ) {

                                popUpTo(Routes.START) {

                                    inclusive = true

                                }

                                launchSingleTop = true

                            }

                        }

                    }

                )

            }



            composable(Routes.QUIZ) {

                QuizScreen(

                    viewModel = viewModel,

                    onFinish = {

                        navController.navigate(Routes.RESULT) {

                            popUpTo(Routes.QUIZ) {

                                inclusive = true

                            }

                            launchSingleTop = true

                        }

                    }

                )

            }



            composable(Routes.RESULT) {

                ResultScreen(

                    viewModel = viewModel,

                    onRestart = {


                        viewModel.resetQuiz()


                        navController.navigate(Routes.START) {

                            popUpTo(Routes.RESULT) {

                                inclusive = true

                            }

                            launchSingleTop = true

                        }

                    }

                )

            }

        }

    }

}