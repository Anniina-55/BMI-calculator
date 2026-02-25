## BMI-calculator
This is simple Android app that calculates Body Mass Index (BMI) based on user input for height and weight. 
The app demonstrates MVVM architecture.  
Implemented in Kotlin + Jetpack Compose

### Screenshots
<table>
    <tr>
        <td><img src="img.png" alt="overview" width="250" height="auto"/></td>
        <td><img src="img_1.png" alt="bmi calculated" width="250" height="auto"/></td>
    </tr>
    <tr>
        <td><img src="img_2.png" alt="error with invalid input" width="250" height="auto"/></td>
        <td><img src="img_3.png" alt="error with empty input" width="250" height="auto"/></td>
    </tr>
</table>

### Features
- Main screen with input fields for height (cm) and weight (kg)
- Calculates BMI when "Calculate your BMI" button is pressed
- Displays BMI value rounded to 1 decimal place
- Displays also textual description based on WHO BMI categories:
  - Underweight (<18.5)
  - Normal weight (18.5–24.9)
  - Overweight (25–29.9)
  - Obese (≥30)
- Reminder note that BMI doesn't tell whole truth about anyone's health and doesn't distinguish between body fat and muscle mass
- Shows error messages if input is empty or invalid (negative or non-numeric values)
- Optimized for Light theme 

### Implementation details
- `ViewModel` to hold data (input field values, calculated bmi and description text) 
and business logic (functions for calculation and description display), keeping UI composables stateless
- Separate `BMIOperations-object` containing BMI calculation and description logic, used by ViewModel
- `OutlinedTextField` components with `KeyboardType` set to number
- `ResultBox component` taking `bmi` and `bmiDescription` as parameters
- `Button` which calls for `displayBMI` method in `BMIViewModel`
- Uses `String resources` for text
- `MainScreen component` for displaying fields, button and results 
- Input validation is done on button press, preventing calculation with blank or invalid input
- Rounding is done for UI display, calculations are done with exact values
- Modifiers and Material3 styling

### Running the app

This project was created using **Android Studio**. To clone and run the project:
````
- git clone https://github.com/Anniina-55/BMI-calculator.git
- cd BMI-calculator
- open project in Android Studio
- build and run on emulator or physical device