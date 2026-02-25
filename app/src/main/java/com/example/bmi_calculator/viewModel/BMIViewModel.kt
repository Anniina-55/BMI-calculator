package com.example.bmi_calculator.viewModel

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.lifecycle.ViewModel
import com.example.bmi_calculator.model.BMIOperations
import kotlin.math.roundToInt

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
        val bmiCalculated = BMIOperations.calculateBMI(height, weight)
        // round bmi to 1 decimal for UI display
        if (bmiCalculated != null ) {
            bmi = (bmiCalculated * 10).roundToInt() / 10f
            // description is based on exact value not rounded
            bmiText = BMIOperations.bmiDescription(bmiCalculated)
        } else {
            bmi = null
            // error message is now defined here and displayed on MainScreen UI
            bmiText = "Enter valid height and weight"
        }
    }
}