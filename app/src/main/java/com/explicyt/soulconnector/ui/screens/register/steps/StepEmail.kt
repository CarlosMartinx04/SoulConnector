package com.explicyt.soulconnector.ui.screens.register.steps

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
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
import com.explicyt.soulconnector.ui.components.inputs.BaseTextField
import com.explicyt.soulconnector.ui.theme.Aqua
import com.explicyt.soulconnector.ui.theme.nunitoFamily

@Composable
fun StepEmail(
    modifier: Modifier = Modifier,
    email: String,
    onEmailChange: (String) -> Unit,
    errorMessage: String?,
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(50.dp)
    ) {

        Text(
            fontFamily = nunitoFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 28.sp,
            lineHeight = 34.sp,
            text = "Proporcionanos un correo",
        )

        Text(
            fontFamily = nunitoFamily,
            fontWeight = FontWeight.Normal,
            fontSize = 28.sp,
            lineHeight = 34.sp,
            text = buildAnnotatedString {
                pushStyle(style = SpanStyle(color = Color.White.copy(alpha = 0.7f)))
                append("Asi podrás ")
                withStyle(SpanStyle(color = Aqua.copy(alpha = 0.7f))) {
                    append("iniciar")
                }
                append(" sesión")
            }
        )

        BaseTextField(
            label = "asd",
            placeholder = "asd",
            value = email,
            onValueChange = onEmailChange
        )

        errorMessage?.let {
            Text(
                text = it,
                color = Color.Red,
                fontFamily = nunitoFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                modifier = Modifier.padding(horizontal = 4.dp)
            )
        }

    }
}