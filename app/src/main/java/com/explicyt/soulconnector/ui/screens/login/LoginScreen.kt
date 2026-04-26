package com.explicyt.soulconnector.ui.screens.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.explicyt.soulconnector.R
import com.explicyt.soulconnector.ui.theme.Aqua
import com.explicyt.soulconnector.ui.components.buttons.AppButton
import com.explicyt.soulconnector.ui.components.inputs.BaseTextField
import com.explicyt.soulconnector.ui.components.inputs.PasswordTextField
import com.explicyt.soulconnector.ui.theme.nunitoFamily

@Composable
fun LoginScreen(
    onNavigateToLanding: () -> Unit,
    onNavigateToRegister: () -> Unit,
    onNavigateToHome: () -> Unit,
    viewModel: LoginViewModel = viewModel()
) {

    LaunchedEffect(viewModel.navigateToHome) {
        if (viewModel.navigateToHome) {
            onNavigateToHome()
            viewModel.onNavigatedToHome()
        }
    }

    Scaffold { paddingValues ->
        Box(
            modifier = Modifier.fillMaxSize(),
        ) {

            Image(
                painter = painterResource(id = R.drawable.peakpx),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(bottom = 15.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {


                LoginHeader(
                    modifier = Modifier
                        .padding(paddingValues)
                        .padding(vertical = 24.dp)
                        .padding(horizontal = 24.dp),
                    onNavigateToLanding = onNavigateToLanding
                )

                LoginForm(
                    email = viewModel.email,
                    password = viewModel.password,
                    errorMessage = viewModel.errorMessage,
                    onEmailChanged = viewModel::onEmailChange,
                    onPasswordChanged = viewModel::onPasswordChange,

                    )

                LoginButtons(
                    modifier = Modifier.padding(horizontal = 15.dp),
                    isLoading = viewModel.isLoading,
                    onLoginClick = viewModel::onLoginClick,
                    onNavigateToRegister = onNavigateToRegister,
                )

            }

        }
    }
}

@Composable
fun LoginHeader(
    modifier: Modifier = Modifier,
    onNavigateToLanding: () -> Unit
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.SpaceBetween
    ) {

        Column(
            Modifier,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {

            Row {
                IconButton(
                    onClick = onNavigateToLanding,
                    modifier = Modifier.padding(0.dp)
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.official_back_button),
                        tint = Color.White,
                        contentDescription = "Back Button"
                    )
                }
                Spacer(modifier = Modifier.weight(1f))
            }

            Text(
                modifier = Modifier
                    .padding(top = 50.dp)
                    .fillMaxWidth(),
                color = Color.White,
                fontFamily = nunitoFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 28.sp,
                lineHeight = 34.sp,
                text = buildAnnotatedString {
                    append("BIENVENIDO DE ")
                    withStyle(SpanStyle(color = Aqua)) {
                        append("VUELTA")
                    }
                    append("!!")
                }
            )


            Text(
                text = "¿Por donde lo dejamos?",
                modifier = Modifier
                    .padding(top = 10.dp)
                    .fillMaxWidth(),
                color = Color.White,
                fontFamily = nunitoFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                lineHeight = 26.sp,
            )
        }


    }
}

@Composable
private fun LoginForm(
    modifier: Modifier = Modifier,
    email: String,
    password: String,
    errorMessage: String?,
    onEmailChanged: (String) -> Unit,
    onPasswordChanged: (String) -> Unit,
) {

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(15.dp)
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            BaseTextField(
                label = "Como te llamas",
                placeholder = "tuNombre",
                value = email,
                onValueChange = onEmailChanged
            )
        }

        Column {
            PasswordTextField(
                label =  "Contraseña",
                placeholder = "• • • • • •",
                value = password,
                onValueChange = onPasswordChanged,
            )
        }

        errorMessage?.let {
            Text(
                text = it,
                color = Color.Red,
                fontFamily = nunitoFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                lineHeight = 26.sp,
            )
        }
    }
}

@Composable
private fun LoginButtons(
    modifier: Modifier = Modifier,
    isLoading: Boolean,
    onLoginClick: () -> Unit,
    onNavigateToRegister: () -> Unit,
) {

    Column(modifier = modifier.fillMaxWidth()) {

        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        } else {
            AppButton(
                label = "INICIAR SESION",
                contentColor = Color.Black,
                onClick = onLoginClick,
                containerColor = Color.Cyan
            )
        }


        Row(
            modifier = Modifier.padding(vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            HorizontalDivider(thickness = 0.dp, modifier = Modifier.weight(1f))
            Text(
                "¿No tienes cuenta?",
                modifier = Modifier.padding(horizontal = 5.dp),
                color = Color.White,
                fontFamily = nunitoFamily,
                fontWeight = FontWeight.Normal,
                fontSize = 12.sp,
                lineHeight = 16.sp,
            )
            HorizontalDivider(thickness = 0.dp, modifier = Modifier.weight(1f))
        }

        AppButton(
            label = "REGISTRARME",
            containerColor = Color.Black.copy(alpha = 0.5f),
            contentColor = Color.White,
            onClick = onNavigateToRegister,
        )
    }

}





