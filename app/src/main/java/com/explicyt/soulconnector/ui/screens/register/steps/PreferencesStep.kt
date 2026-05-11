package com.explicyt.soulconnector.ui.screens.register.steps

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.explicyt.soulconnector.ui.theme.Aqua
import com.explicyt.soulconnector.ui.theme.nunitoFamily

private val genderOption = listOf(
    "Hombre",
    "Mujer",
    "No binario",
    "Prefiero no decirlo",
)

private val lookingForOption = listOf(
    "Hombre",
    "Mujer",
    "No binario",
    "Ambos"
)

@Composable
fun PreferencesStep(
    modifier: Modifier = Modifier,
    gender: String,
    lookingFor: String,
    onLookingFor: (String) -> Unit,
    onGenderChange: (String) -> Unit,
    errorMessage: String?,
) {

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text(
            text = "Cuéntanos sobre ti",
            color = Color.White,
            fontFamily = nunitoFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 28.sp,
            lineHeight = 34.sp,
        )

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {

            Text(
                color = Color.White.copy(alpha = 0.7f),
                fontFamily = nunitoFamily,
                fontWeight = FontWeight.Normal,
                fontSize = 28.sp,
                lineHeight = 34.sp,
                text = buildAnnotatedString {
                    pushStyle(style = SpanStyle(color = Color.White.copy(alpha = 0.7f)))
                    append("Selecciona como te ")
                    withStyle(SpanStyle(color = Aqua.copy(alpha = 0.7f))) {
                        append("identificas")
                    }
                }
            )

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                genderOption.chunked(2).forEach { rowOption ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        rowOption.forEach { option ->
                            SelectionButton(
                                label = option,
                                isSelected = gender == option,
                                onClick = { onGenderChange(option) },
                                modifier = Modifier.weight(1f)
                            )
                        }

                        if (rowOption.size == 1) {
                            Spacer(modifier = Modifier.weight(1f))
                        }

                    }
                }
            }
        }


        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {


            Text(
                color = Color.White.copy(alpha = 0.7f),
                fontFamily = nunitoFamily,
                fontWeight = FontWeight.Normal,
                fontSize = 28.sp,
                lineHeight = 34.sp,
                text = buildAnnotatedString {
                    pushStyle(style = SpanStyle(color = Color.White.copy(alpha = 0.7f)))
                    append("¿Qué estás ")
                    withStyle(SpanStyle(color = Aqua.copy(alpha = 0.7f))) {
                        append("buscando")
                    }
                    append("?")
                }
            )

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                lookingForOption.chunked(2).forEach { rowOption ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        rowOption.forEach { option ->
                            SelectionButton(
                                label = option,
                                isSelected = lookingFor == option,
                                onClick = { onLookingFor(option) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                        if (rowOption.size == 1) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        }

        errorMessage?.let {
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
private fun SelectionButton(
    modifier: Modifier = Modifier,
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit,
) {

    OutlinedButton(
        onClick = onClick,
        modifier = modifier,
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