package com.explicyt.soulconnector.ui.screens.home.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.util.unpackInt1
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import com.explicyt.soulconnector.ui.theme.Aqua
import com.explicyt.soulconnector.ui.theme.nunitoFamily

private val BgMain = Color(0xFF0D0D0D)
private val BgCard = Color(0xFF1A1A1A)
private val BgInput = Color(0xFF242424)
private val BgChip = Color(0xFF1E2424)
private val CyanMain = Aqua
private val CyanSoft = Color(0xFF00BCD4)
private val White = Color(0xFFFFFFFF)
private val WhiteSoft = Color(0xFFAAAAAA)
private val WhiteDim = Color(0xFF555555)
private val DeepOcean = Color(0xFF1A2A2A)

@Composable
fun ProfileScreen(
    modifier: Modifier = Modifier,
    onNavigateToLanding: () -> Unit,
    viewModel: ProfileViewModel = viewModel()
) {

    val uiState by viewModel.uiState.collectAsState()
    val navigateToLanding by viewModel.navigateToLanding.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(navigateToLanding) {
        if (navigateToLanding) {
            onNavigateToLanding()
            viewModel.onNavigateToLanding()
        }
    }

    LaunchedEffect(uiState.saveSuccess) {
        if (uiState.saveSuccess) {
            snackbarHostState.showSnackbar("Perfil guardado")
            viewModel.onSaveHandled()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BgMain)
    ) {
        if (uiState.isLoading) {
            CircularProgressIndicator(
                color = CyanMain,
                modifier = Modifier.align(Alignment.Center)
            )
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
            ) {

            }
        }
    }
}


@Composable
private fun ProfileHero(
    modifier: Modifier = Modifier,
    name: String,
    age: String,
    city: String,
    country: String,
    gender: String,
    profilePhotoUrl: String?,
    onLogout: () -> Unit,
    onChangePhoto: () -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .height(420.dp)
    ) {
        if (profilePhotoUrl != null) {
            AsyncImage(
                model = profilePhotoUrl,
                contentDescription = "Foto de perfil",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        } else {

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(listOf(DeepOcean, BgMain))
                    ),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("Foto", fontSize = 56.sp)
                    Text(
                        "Añadir foto de perfil",
                        color = WhiteSoft,
                        fontFamily = nunitoFamily,
                        fontSize = 14.sp
                    )
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .height(220.dp)
                    .align(Alignment.BottomCenter)
                    .background(
                        Brush.verticalGradient(listOf(DeepOcean, BgMain))
                    )
            )



        }
    }
}