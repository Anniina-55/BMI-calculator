package com.example.bmi_calculator.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.stringResource
import com.example.bmi_calculator.R

@Composable
// parameters
fun ResultBox(
    bmi: Float,
    bmiDescription: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(10.dp)
            )
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    )
    {
        Text(
            text = stringResource(R.string.bmi_result, "%.2f".format(bmi)),
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            text = bmiDescription,
            color = MaterialTheme.colorScheme.onSecondary,
            modifier = Modifier.padding(top = 12.dp)
        )
    }
}

