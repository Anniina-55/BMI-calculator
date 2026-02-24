package com.example.bmi_calculator.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.bmi_calculator.R
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.bmi_calculator.ui.components.InputField
import com.example.bmi_calculator.ui.components.ResultBox
import com.example.bmi_calculator.viewModel.BMIViewModel

/*
-Composable-funktio, joka rakentaa screenin layoutin
- sisältää InputFields ja napin laskentaa varten
- renderöi tuloksen
- kuuntelee ViewModelin tilaa
*/


@Composable

fun MainScreen (viewModel: BMIViewModel, modifier: Modifier = Modifier ) {

    Column(
        modifier
            .fillMaxWidth()
            .padding(30.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(R.string.app_name),
            modifier = Modifier.padding(16.dp),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )

        InputField(
            label = stringResource(R.string.enter_height),
            placeholder = stringResource(R.string.height_placeholder),
            value = viewModel.heightInput,
            onValueChange = { viewModel.heightInput = it }
        )

        InputField(
            label = stringResource(R.string.enter_weight),
            placeholder = stringResource(R.string.weight_placeholder),
            value = viewModel.weightInput,
            onValueChange = { viewModel.weightInput = it }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            // input fields can't be empty
            onClick = {
                if (viewModel.heightInput.isBlank() || viewModel.weightInput.isBlank()) {
                    viewModel.bmi = null // bmi is set to null since it can't be calculated
                    viewModel.bmiText = "Input fields can't be empty!"
                } else {
                    viewModel.displayBMI()
                }
            },
            modifier = Modifier
                .padding(vertical = 6.dp)
                .fillMaxWidth(),
        )
        {
            Text(
                text = stringResource(R.string.button_label),
                style = MaterialTheme.typography.labelSmall
            )
        }
        Spacer(modifier = Modifier.height(10.dp))

        // display results only if bmi result is valid
        val bmi = viewModel.bmi
        if (bmi != null) {
            ResultBox(
                bmi = bmi,
                bmiDescription = viewModel.bmiText,
            )
        }
        // if bmi result is set to null -> show error
        if (viewModel.bmi == null && viewModel.bmiText.isNotEmpty()) {
            Text(
                text = viewModel.bmiText,
                color = MaterialTheme.colorScheme.error,
                modifier = modifier.padding(top = 16.dp)
            )
        }

        Spacer(modifier = modifier.height(20.dp))
        // info text about bmi not telling whole truth about anyone's health
        Text(
            text = stringResource(R.string.note),
            modifier = modifier
                .fillMaxWidth(),
            color = MaterialTheme.colorScheme.primary,
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center
        )
    }

}




