package com.explicyt.soulconnector.ui.screens.register

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.ProgressIndicatorDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.explicyt.soulconnector.R
import com.explicyt.soulconnector.ui.components.buttons.AppButton
import com.explicyt.soulconnector.ui.screens.register.steps.AccountInfoStep
import com.explicyt.soulconnector.ui.screens.register.steps.BirthDayStep
import com.explicyt.soulconnector.ui.screens.register.steps.PasswordsStep
import com.explicyt.soulconnector.ui.screens.register.steps.PreferencesStep
import com.explicyt.soulconnector.ui.screens.register.steps.StepEmail
import com.explicyt.soulconnector.ui.screens.register.steps.StepLookingFor
import com.explicyt.soulconnector.ui.theme.Aqua
import com.explicyt.soulconnector.ui.theme.BgBackground
import com.explicyt.soulconnector.ui.theme.BgCard
import com.explicyt.soulconnector.ui.theme.BgMain
import com.explicyt.soulconnector.ui.theme.nunitoFamily

@Composable
fun RegisterScreen(
    onNavigateToLanding: () -> Unit,
    onNavigateToHome: () -> Unit,
    viewModel: RegisterViewModel = viewModel(),
) {

    LaunchedEffect(viewModel.navigateToHome) {
        if (viewModel.navigateToHome) {
            onNavigateToHome()
            viewModel.onNavigatedToHome()
        }
    }

    Scaffold { paddingValues ->
        Box(modifier = Modifier
            .fillMaxSize()
            .background(color = BgBackground)) {

//            Image(
//                painter = painterResource(id = R.drawable.peakpx),
//                contentDescription = null,
//                contentScale = ContentScale.Crop,
//                modifier = Modifier.fillMaxSize()
//            )

            Column(
                Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(horizontal = 25.dp)
                    .padding(bottom = 30.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {

                RegisterHeader(
                    currentStep = viewModel.currentStep,
                    totalSteps = viewModel.totalSteps,
                    onBackClick = {
                        if (viewModel.currentStep == 1) onNavigateToLanding()
                        else viewModel.onPreviousStep()
                    }
                )

                when (viewModel.currentStep) {
                    1 -> AccountInfoStep(
                        name = viewModel.name,
                        email = viewModel.email,
                        onNameChange = viewModel::onNameChange,
                        onEmailChange = viewModel::onEmailChange,
                        errorMessage = viewModel.errorMessage,
                    )

                    2 -> PasswordsStep(
                        password = viewModel.password,
                        confirmPassword = viewModel.confirmPassword,
                        onPasswordChange = viewModel::onPasswordChange,
                        onConfirmPasswordChange = viewModel::onConfirmPasswordChange,
                        errorMessage = viewModel.errorMessage,
                    )

                    3 -> BirthDayStep(
                        day = viewModel.birthDay,
                        month = viewModel.birthMonth,
                        year = viewModel.birthYear,
                        onDayChange = viewModel::onBirthDayChange,
                        onMonthChange = viewModel::onBirthMonthChange,
                        onYearChange = viewModel::onBirthYearChange,
                        errorMessage = viewModel.errorMessage,
                    )

                    4 -> PreferencesStep(
                        gender = viewModel.gender,
                        lookingFor = viewModel.lookingFor,
                        onGenderChange = viewModel::onGenderChange,
                        onLookingFor = viewModel::onLookingForChange,
                        errorMessage = viewModel.errorMessage,
                    )
                }


                RegisterButton(
                    currentStep = viewModel.currentStep,
                    totalSteps = viewModel.totalSteps,
                    isLoading = viewModel.isLoading,
                    onNextStep = viewModel::onNextStep,
                    onRegister = viewModel::onRegisterClick
                )


            }
        }
    }
}

@Composable
fun RegisterHeader(
    currentStep: Int,
    totalSteps: Int,
    onBackClick: () -> Unit,
) {


    Column(
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconButton(onClick = onBackClick) {
                Icon(
                    painter = painterResource(id = R.drawable.official_back_button),
                    tint = Color.White,
                    contentDescription = "Back Button"
                )
            }

            LinearProgressIndicator(
                progress = { currentStep / totalSteps.toFloat() },
                modifier = Modifier
                    .weight(1f)
                    .height(6.dp)
                    .clip(CircleShape),
                color = Aqua,
                trackColor = Color.White.copy(alpha = 0.3f),
                strokeCap = ProgressIndicatorDefaults.LinearStrokeCap,
            )

            Text(
                text = "$currentStep/$totalSteps",
                color = Color.White,
                modifier = Modifier.padding(start = 8.dp)
            )

        }

        Text(
            modifier = Modifier
                .padding(top = 25.dp)
                .fillMaxWidth(),
            color = Color.White,
            fontFamily = nunitoFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 28.sp,
            lineHeight = 34.sp,
            textAlign = TextAlign.Justify,
            text = buildAnnotatedString {
                append("CREA TU ")
                withStyle(SpanStyle(color = Aqua)) {
                    append("PERFIL")
                }
            }
        )

        Text(
            modifier = Modifier
                .padding(top = 10.dp)
                .fillMaxWidth(),
            color = Color.White,
            fontFamily = nunitoFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            lineHeight = 26.sp,
            textAlign = TextAlign.Justify,
            text = buildAnnotatedString {
                withStyle(SpanStyle(color = Aqua)) {
                    append("Completa")
                }
                append(" todos los datos para registrarte")
            }
        )

    }


}

@Composable
private fun RegisterButton(
    currentStep: Int,
    totalSteps: Int,
    isLoading: Boolean,
    onNextStep: () -> Unit,
    onRegister: () -> Unit
) {

    Column(modifier = Modifier.fillMaxWidth()) {

        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.CenterHorizontally),
                color = Aqua
            )
        } else {
            AppButton(
                label = if (currentStep < totalSteps) "CONTINUAR" else "CREAR CUENTA",
                contentColor = Color.Black,
                containerColor = Color.Cyan,
                onClick = if (currentStep < totalSteps) onNextStep else onRegister
            )
        }

    }

}

//
//@Preview(showBackground = true)
//@Composable
//fun RegisterScreenPreview() {
//
//    val fakeStep = 1
//
//    Scaffold { paddingValues ->
//        Box(modifier = Modifier.fillMaxSize()) {
//
//            Image(
//                painter = painterResource(id = R.drawable.peakpx),
//                contentDescription = null,
//                contentScale = ContentScale.Crop,
//                modifier = Modifier.fillMaxSize()
//            )
//
//            Column(
//                Modifier
//                    .fillMaxSize()
//                    .padding(paddingValues)
//                    .padding(horizontal = 24.dp)
//                    .padding(bottom = 15.dp),
//                verticalArrangement = Arrangement.SpaceBetween
//            ) {
//
//                RegisterHeader(
//                    currentStep = fakeStep,
//                    totalSteps = 6,
//                    onBackClick = {}
//                )
//
//                when (fakeStep) {
//                    1 -> StepName(
//                        name = "Juan",
//                        onNameChange = {},
//                        errorMessage = null,
//                    )
//                    2 -> StepEmail(
//                        email = "test@email.com",
//                        onEmailChange = {},
//                        errorMessage = null,
//                    )
//                    3 -> StepPassword(
//                        password = "123456",
//                        confirmPassword = "123456",
//                        onPasswordChange = {},
//                        onConfirmPasswordChange = {},
//                        errorMessage = null,
//                    )
//                    4 -> StepBirthDay(
//                        day = 15,
//                        month = 8,
//                        year = 1995,
//                        onDayChange = {},
//                        onMonthChange = {},
//                        onYearChange = {},
//                        errorMessage = null,
//                    )
//                    5 -> StepGender(
//                        selected = "Male",
//                        onGenderChange = {},
//                        errorMessage = null,
//                    )
//                    6 -> StepLookingFor(
//                        selected = "Hombre",
//                        onLookingForChange = {},
//                        errorMessage = null,
//                    )
//                }
//
//                RegisterButton(
//                    currentStep = fakeStep,
//                    totalSteps = 6,
//                    isLoading = false,
//                    onNextStep = {},
//                    onRegister = {}
//                )
//            }
//        }
//    }
//}