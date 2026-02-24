package com.example.bmi_calculator.viewModel

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.lifecycle.ViewModel
import com.example.bmi_calculator.model.BMIOperations

// ViewModel holds states and logic for BMI calculation
// MainScreen calls for displayBMI method
class BMIViewModel: ViewModel() {
    var heightInput by mutableStateOf("")
    var weightInput by mutableStateOf("")
    var bmi by mutableStateOf<Float?>(null)
    var bmiText by mutableStateOf("")

    private val height: Float
        get () {
            return heightInput.toFloatOrNull() ?: 0f
        }

    private val weight : Float
        get () {
            return weightInput.toFloatOrNull() ?: 0f
        }

    fun displayBMI () {
        bmi = BMIOperations.calculateBMI(height, weight)
        bmiText = BMIOperations.bmiDescription(bmi)
    }
}