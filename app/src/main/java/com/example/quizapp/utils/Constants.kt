package com.example.quizapp.utils

import com.example.quizapp.R
import com.example.quizapp.model.Questions

object Constants{

    const val USER_NAME= "user_name"
    const val TOTAL_QUESTIONS= "total_questions"
    const val SCORE = "correct_answers"

    fun getQuestions() : MutableList<Questions> {
        val questions = mutableListOf<Questions>()

        val ques1 = Questions(
            1, "Which gas is commonly known as 'laughing gas' ?",
            R.drawable.laughing_gas_copy, "Nitrogen", "Nitrous oxide",
            "Carbon monoxide", "Methane",
            2
        )
        questions.add(ques1)

        val ques2 = Questions(
            2, "Which instrument is used to measure atmospheric pressure?",
            R.drawable.atmospheric_pressure, "Thermometer", "Hygrometer",
            "Barometer", "Anemometer",
            3
        )
        questions.add(ques2)

        val ques3 = Questions(
            3, "What is the main ore of aluminium?",
            R.drawable.aluminum, "Magnetite", "Bauxite",
            "Galena", "Hematite",
            2
        )
        questions.add(ques3)

        val ques4 = Questions(
            4, "Which planet rotates in the opposite direction compared to most planets?",
            R.drawable.planets, "Mars", "Saturn",
            "Venus", "Uranus",
            3
        )
        questions.add(ques4)

        val ques5 = Questions(
            5, "What is the SI unit of force?",
            R.drawable.force, "Joule", "Newton",
            "Watt", "Pascal",
            2
        )
        questions.add(ques5)

        val ques6 = Questions(
            6, "Which Indian scientist is known as the 'Missile Man of India'?",
            R.drawable.missile, "Homi Bhabha", "Vikram Sarabhai",
            "A. P. J. Abdul Kalam", "C. V. Raman",
            3
        )
        questions.add(ques6)

        val ques7 = Questions(
            7, "Which chemical is harmful and responsible for thinning the ozone layer?",
            R.drawable.chemical_formula, "CFCs", "CO₂",
            "O₂", "NO₂",
            1
        )
        questions.add(ques7)

        val ques8 = Questions(
            8, "What is the process of converting a solid directly into gas called?",
            R.drawable.conversion, "Condensation", "Sublimation",
            "Evaporation", "Melting",
            2
        )
        questions.add(ques8)

        val ques9 = Questions(
            9, "The device that converts sound energy into electrical signals is called?",
            R.drawable.sound_energy, "Speaker", "Microphone",
            "Amplifier", "Transformer",
            2
        )
        questions.add(ques9)

        val ques10 = Questions(
            10, "Which country is the largest producer of solar energy in the world?",
            R.drawable.solar_energy, "USA", "India",
            "China", "Germany",
            3
        )
        questions.add(ques10)
        return questions

    }
}