package com.example.flagguesser.ui

import androidx.lifecycle.ViewModel
import com.example.flagguesser.data.Country
import com.example.flagguesser.data.CountryRepository
import com.example.flagguesser.data.QuizQuestion

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class QuizUiState(

    val playerName: String = "",

    val questions: List<QuizQuestion> = emptyList(),

    val currentQuestionIndex: Int = 0,

    val currentQuestion: QuizQuestion? = null,

    val score: Int = 0,

    val selectedOptionCode: String? = null

)


class FlagQuizViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(QuizUiState())

    val uiState: StateFlow<QuizUiState> = _uiState.asStateFlow()



    fun onNameChanged(name: String) {

        _uiState.value = _uiState.value.copy(
            playerName = name
        )

    }


    fun startQuiz(): Boolean {

        val name = _uiState.value.playerName.trim()

        if (name.isBlank()) {
            return false
        }


        val questions = createQuestions()


        _uiState.value = QuizUiState(

            playerName = name,

            questions = questions,

            currentQuestionIndex = 0,

            currentQuestion = questions.first(),

            score = 0,

            selectedOptionCode = null

        )

        return true
    }



    private fun createQuestions(): List<QuizQuestion> {

        val allCountries = CountryRepository.countries


        val questionCountries = allCountries.shuffled().take(10)


        return questionCountries.map { correctCountry ->


            val wrongOptions = allCountries
                .filter { it.code != correctCountry.code }
                .shuffled()
                .take(3)


            val options = (wrongOptions + correctCountry).shuffled()

            QuizQuestion(

                country = correctCountry,

                options = options

            )

        }

    }



    fun selectOption(option: Country) {

        val state = _uiState.value

        val question = state.currentQuestion ?: return


        if (state.selectedOptionCode != null) {
            return
        }


        val newScore = if (
            option.code == question.country.code
        ) {
            state.score + 1
        } else {
            state.score
        }


        _uiState.value = state.copy(

            selectedOptionCode = option.code,

            score = newScore

        )

    }


    fun nextQuestion(): Boolean {

        val state = _uiState.value

        if (state.selectedOptionCode == null) {
            return false
        }

        val nextIndex = state.currentQuestionIndex + 1

        if (nextIndex >= state.questions.size) {
            return true
        }

        _uiState.value = state.copy(

            currentQuestionIndex = nextIndex,

            currentQuestion = state.questions[nextIndex],

            selectedOptionCode = null

        )

        return false
    }

    fun resetQuiz() {

        _uiState.value = QuizUiState()

    }

}