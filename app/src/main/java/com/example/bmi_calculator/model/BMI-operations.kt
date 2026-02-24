package com.example.bmi_calculator.model

// separate BMI calculations logic + description display
object BMIOperations {

    // bmi calculation = weight / (height * height)
    fun calculateBMI(height: Float, weight: Float): Float? {
        val heightInMeters = height / 100f

        return if (heightInMeters > 0f && weight > 0f) {
            weight / (heightInMeters * heightInMeters)
        } else {
            null
        }
    }

    // according to WHO standards
    // bmi is taken/passed as parameter (float or null) and string is returned
    fun bmiDescription(bmi: Float?): String {
        // compare bmi values with ranges and return written description
        // when-comparison can be used instead of if-else
        return when {
            bmi == null -> "Enter valid height and weight"
            bmi < 18.5 -> "Underweight"
            bmi < 25.0 -> "Normal weight"
            bmi < 30.0 -> "Overweight"
            else -> "Obese"
        }
    }
}
