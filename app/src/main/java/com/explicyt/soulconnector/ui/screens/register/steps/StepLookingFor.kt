package com.explicyt.soulconnector.ui.screens.register.steps

import android.R
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.layout
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.explicyt.soulconnector.ui.theme.Aqua
import com.explicyt.soulconnector.ui.theme.nunitoFamily

private val lookingForOptions = listOf(
    "Hombres",
    "Mujeres",
    "Ambos",
)

@Composable
fun StepLookingFor(
    modifier: Modifier = Modifier,
    selected: String,
    onLookingForChange: (String) -> Unit,
    errorMessage: String?,
) {

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = "¿Que estas buscando?",
            color = Color.White,
            fontFamily = nunitoFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 28.sp,
            lineHeight = 34.sp,
        )

        Text(
            fontFamily = nunitoFamily,
            fontWeight = FontWeight.Normal,
            fontSize = 28.sp,
            lineHeight = 34.sp,
            text = "¿Que estas buscando?",
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            lookingForOptions.forEach { option ->
                LookingForOptionButton(
                    label = option,
                    isSelected = selected == option,
                    onClick = { onLookingForChange(option) },
                    modifier = Modifier.weight(1f),
                )
            }
        }


        errorMessage?.let{
            Text(
                modifier = Modifier.padding(horizontal = 4.dp),
                text = it,
                color = Color.Red,
                fontFamily = nunitoFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
            )
        }


    }

}


@Composable
private fun LookingForOptionButton(
    modifier: Modifier = Modifier,
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit,
) {
    OutlinedButton(
        modifier = modifier,
        onClick = onClick,
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = if (isSelected) Aqua else Color.Black.copy(alpha = 0.4f),
            contentColor = if (isSelected) Color.Black else Color.White,
        ),
        border = BorderStroke(
            width = 1.5.dp,
            color = if (isSelected) Aqua else Color.White.copy(alpha = 0.4f)
        )
    ) {
        Text(
            text = label,
            fontFamily = nunitoFamily,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
            fontSize = 14.sp,
        )
    }
}














