package com.explicyt.soulconnector.ui.screens.landing

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withLink
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.explicyt.soulconnector.R
import com.explicyt.soulconnector.ui.components.buttons.AppIconButton
import com.explicyt.soulconnector.ui.theme.Aqua
import com.explicyt.soulconnector.ui.theme.TransparentBlack
import com.explicyt.soulconnector.ui.theme.nunitoFamily

@Composable
fun LandingScreen(
    onNavigateToLogin: () -> Unit,
    onNavigateToRegister: () -> Unit,
) {

    Scaffold{ paddingValues ->
        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            Image(
                painter = painterResource(id = R.drawable.peakpx),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )

            Column(
                Modifier
                    .padding(paddingValues)
                    .padding(vertical = 10.dp)
                    .padding(horizontal = 24.dp)
                    .fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = "SOUL\nCONNECTOR",
                    fontFamily = nunitoFamily,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 36.sp,
                    lineHeight = 44.sp,
                    modifier = Modifier.padding(top = 50.dp),
                    color = Color.White,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.weight(1f))

                Text(
                    text = "CONECTAR NUNCA FUE TAN FACÍL",
                    fontFamily = nunitoFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 28.sp,
                    lineHeight = 34.sp,
                    modifier = Modifier.padding(top = 5.dp, bottom = 5.dp),
                    color = Color.White,
                )

                Text(
                    modifier = Modifier.padding(top = 5.dp),
                    color = Color.White,
                    fontFamily = nunitoFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    lineHeight = 26.sp,
                    text = buildAnnotatedString {
                        append("ENCUENTRA LAS ")
                        withStyle(SpanStyle(color = Aqua)) {
                            append("CONEXION PERFECTAS")
                        }
                        append(" ENTRE MILLONES DE USUARIOS")
                    }
                )

                Spacer(modifier = Modifier.weight(1f))

                MainButtons(
                    onNavigateToLogin = onNavigateToLogin
                )

                BottomText()
            }

        }

    }

}

@Composable
private fun MainButtons(
    onNavigateToLogin: () -> Unit,
) {
    Column(
        modifier = Modifier.padding(vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        AppIconButton(
            label = "CONTINUAR CON GOOGLE",
            icon = painterResource(R.drawable.google_logo_icon),
            onClick = {},
            containerColor = Color.White,
            contentColor = Color.Black,
        )


        AppIconButton(
            label = "CONTINUAR CON EMAIL",
            icon = painterResource(R.drawable.ic_launcher_foreground),
            onClick = onNavigateToLogin,
            containerColor = TransparentBlack,
            contentColor = Color.White,
        )
    }
}


@Preview
@Composable
private fun BottomText() {
    Box{
        Text(fontSize = 10.sp,
            lineHeight = 12.sp,
            fontFamily = nunitoFamily,
            fontWeight = FontWeight.Normal,
            text = buildAnnotatedString {
                pushStyle(style = SpanStyle(color = Color.White))
                append("Al regitrarte, aceptaste nuestros ")

                withLink(
                    LinkAnnotation.Url(
                        "https://developer.android.com/",
                        TextLinkStyles(style = SpanStyle(color = Color.Cyan, textDecoration = TextDecoration.Underline))
                    )
                ) {
                    append("Términos")
                }

                append(" y ")

                withLink(
                    LinkAnnotation.Url(
                        "https://developer.android.com/",
                        TextLinkStyles(style = SpanStyle(color = Color.Cyan, textDecoration = TextDecoration.Underline))
                    )
                ) {
                    append("Política de Privacidad")
                }
            },
            textAlign = TextAlign.Center
        )
    }

}