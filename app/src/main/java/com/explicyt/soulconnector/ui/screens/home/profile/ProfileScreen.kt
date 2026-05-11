package com.explicyt.soulconnector.ui.screens.home.profile

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContract
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposeNode
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import com.explicyt.soulconnector.R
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
    onNavigateToLanding: () -> Unit,
    viewModel: ProfileViewModel = viewModel()
) {

    val uiState by viewModel.uiState.collectAsState()
    val navigateToLanding by viewModel.navigateToLanding.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }


    val profilePhotoLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri -> uri?.let { viewModel.uploadProfilePhoto(it) } }

    val galleryPhotoLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri -> uri?.let { viewModel.uploadGalleryPhoto(it) } }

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

                ProfileHero(
                    name = uiState.name,
                    age = uiState.age,
                    city = uiState.city,
                    country = uiState.country,
                    gender = uiState.gender,
                    profilePhotoUrl = uiState.profilePhotoUrl,
                    isUploading = uiState.isUploadingPhoto,
                    onLogout = viewModel::logout,
                    onChangePhoto = { profilePhotoLauncher.launch("image/*") },
                )

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {

                    ProfileCard(title = "Sobre mi") {
                        BooTextField(
                            value = uiState.bio,
                            onValueChange = viewModel::onBioChange,
                            placeholder = "Cuentannos sobre ti...",
                            singleLine = false,
                            maxLines = 4
                        )
                    }

                    ProfileCard(title = "Trabajo o educación") {
                        BooTextField(
                            value = uiState.work,
                            onValueChange = viewModel::onWorkChange,
                            placeholder = "¿A que te dedicas?",
                            singleLine = true,
                            maxLines = 1
                        )
                    }

                    ProfileCard(title = "Ubicación") {
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            BooTextField(
                                modifier = Modifier.weight(1f),
                                value = uiState.city,
                                onValueChange = viewModel::onCityChange,
                                placeholder = "Ciudad",
                                singleLine = true,
                                maxLines = 1
                            )

                            BooTextField(
                                modifier = Modifier.weight(1f),
                                value = uiState.country,
                                onValueChange = viewModel::onCountryChange,
                                placeholder = "Pais",
                                singleLine = true,
                                maxLines = 1
                            )
                        }
                    }

                    ProfileCard(title = "Aficiones") {
                        HobbiesSection(
                            hobbies = uiState.hobbies,
                            onAdd = viewModel::addHobby,
                            onRemove = viewModel::removeHobby
                        )
                    }

                    ProfileCard(title = "Mis Fotos ${uiState.photos.size}/6") {
                        PhotosGrid(
                            photos = uiState.photos,
                            isUploading = uiState.isUploadingPhoto,
                            onAddPhoto = { galleryPhotoLauncher.launch("image/*") },
                            onDelete = viewModel::deleteGalleryPhoto,
                        )
                    }

                    if (uiState.isSaving) {
                        CircularProgressIndicator(
                            color = Aqua,
                            modifier = Modifier.align(Alignment.CenterHorizontally)
                        )
                    } else {

                        Button(
                            onClick = viewModel::saveProfile,
                            modifier = Modifier
                                .fillMaxSize()
                                .height(52.dp),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = CyanMain,
                                contentColor = Color.Black,
                            )
                        ) {
                            Text(
                                text = "Guardar Cambios",
                                fontFamily = nunitoFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                            )
                        }
                    }

                    uiState.errorMessage?.let {
                        Text(
                            text = it,
                        )
                    }

                    Spacer(modifier = Modifier.height(32.dp))

                }
            }
        }

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 16.dp)
        )

    }
}


@Composable
private fun ProfileHero(
    name: String,
    age: Int,
    city: String,
    country: String,
    gender: String,
    profilePhotoUrl: String?,
    isUploading: Boolean,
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
        }



        Box(
            modifier = Modifier
                .fillMaxSize()
                .height(220.dp)
                .align(Alignment.BottomCenter)
                .background(
                    Brush.verticalGradient(listOf(Color.Transparent, BgMain))
                )
        )

        /**
         * Logout Button
         *
         */
        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(14.dp)
                .clip(CircleShape)
                .background(Color.Black.copy(alpha = 0.5f))
                .clickable { onLogout() }
                .padding(10.dp)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.logout),
                contentDescription = "Cerrar Sesión",
                tint = White,
                modifier = Modifier.size(20.dp)
            )
        }


        /**
         * Button to change photo
         *
         */
        Box(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(start = 16.dp, bottom = 80.dp)
                .clip(CircleShape)
                .background(CyanMain)
                .clickable { onChangePhoto() }
                .padding(10.dp)
        ) {
            if (isUploading) {
                CircularProgressIndicator(
                    color = Color.Black,
                    modifier = Modifier.size(18.dp),
                    strokeWidth = 2.dp
                )
            } else {
                Icon(
                    painter = painterResource(id = R.drawable.edit),
                    contentDescription = "Cambiar foto",
                    tint = White,
                    modifier = Modifier.size(18.dp)
                )
            }
        }

        /**
         * Information
         *
         */
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(horizontal = 16.dp, vertical = 16.dp),
        ) {

            Row(verticalAlignment = Alignment.Bottom) {
                Text(
                    text = name,
                    color = White,
                    fontFamily = nunitoFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 28.sp,
                )

                if (age > 0) {
                    Spacer(Modifier.width(8.dp)) //SPACER
                    Text(
                        text = "$age",
                        color = WhiteSoft,
                        fontFamily = nunitoFamily,
                        fontSize = 24.sp,
                    )
                }

            }


            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                val location = listOf(city, country)
                    .filter { it.isNotBlank() }
                    .joinToString(", ")

                if (location.isNotBlank()) InfoChip(location, R.drawable.location)
                if (gender.isNotBlank()) InfoChip(gender)
            }
        }
    }
}


@Composable
fun PhotosGrid(
    photos: List<String>,
    isUploading: Boolean,
    onAddPhoto: () -> Unit,
    onDelete: (String) -> Unit,
) {
    val totalSlots = 6
    val emptySlots = (totalSlots - photos.size - 1).coerceAtLeast(0)
    val gridHeight =
        (((totalSlots / 3f)) * 110 + 12).dp

    LazyVerticalGrid(
        modifier = Modifier
            .fillMaxWidth()
            .height(gridHeight),
        columns = GridCells.Fixed(3),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
        userScrollEnabled = false
    ) {

        items(photos) { url ->
            Box(
                modifier = Modifier
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(12.dp)),
            ) {
                AsyncImage(
                    model = url,
                    contentDescription = "Foto",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )

                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(4.dp)
                        .size(20.dp)
                        .clip(CircleShape)
                        .background(Color.Black.copy(alpha = 0.7f))
                        .clickable { onDelete(url) },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(R.drawable.curved_cross),
                        contentDescription = "Eliminar",
                    )
                }
            }
        }

        if (photos.size < totalSlots) {
            item {
                Box(
                    modifier = Modifier
                        .aspectRatio(1f)
                        .aspectRatio(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .background(BgInput)
                        .border(1.5.dp, CyanMain.copy(alpha = 0.4f), RoundedCornerShape(12.dp))
                        .clickable { if (!isUploading) onAddPhoto() },
                    contentAlignment = Alignment.Center
                ) {
                    if (isUploading) {
                        CircularProgressIndicator(
                            color = CyanMain,
                            modifier = Modifier.size(24.dp),
                            strokeWidth = 2.dp
                        )
                    } else {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                painter = painterResource(R.drawable.small_plus),
                                tint = CyanMain,
                                contentDescription = "add"
                            )
                            Text(
                                text = "Añadir",
                                color = CyanMain,
                                fontFamily = nunitoFamily,
                                fontSize = 11.sp
                            )
                        }
                    }
                }


            }
        }

    }

}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HobbiesSection(
    hobbies: List<String>,
    onAdd: (String) -> Unit,
    onRemove: (String) -> Unit,
) {

    var input by remember { mutableStateOf("") }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        if (hobbies.isNotEmpty()) {
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                hobbies.forEach { hobby ->
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .background(BgChip)
                            .border(1.dp, CyanMain.copy(alpha = 0.3f), RoundedCornerShape(20.dp))
                            .padding(start = 12.dp, end = 8.dp, top = 7.dp, bottom = 7.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Text(
                            text = hobby,
                            color = CyanMain,
                            fontFamily = nunitoFamily,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                        )

                        Box(
                            modifier = Modifier
                                .size(16.dp)
                                .clip(CircleShape)
                                .background(CyanMain.copy(alpha = 0.15f))
                                .clickable { onRemove(hobby) },
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                painter = painterResource(id = R.drawable.curved_cross),
                                contentDescription = "Quitar",
                                tint = CyanMain,
                                modifier = Modifier.size(10.dp),
                            )
                        }
                    }
                }
            }
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                placeholder = {
                    Text(
                        text = "Añadir aficion...",
                        color = WhiteDim,
                        fontFamily = nunitoFamily,
                        fontSize = 14.sp
                    )
                },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = booTextFieldColors(),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(
                    onDone = {
                        onAdd(input)
                        input = ""
                    }),
                modifier = Modifier.weight(1f)
            )

            Box(
                modifier = Modifier
                    .size(50.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(CyanMain)
                    .clickable { onAdd(input); input = "" },
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.small_plus),
                    contentDescription = "Añadir",
                    tint = Color.Black,
                    modifier = Modifier.size(22.dp)
                )
            }
        }
    }
}

@Composable
fun ProfileCard(
    title: String,
    content: @Composable () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(BgCard)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = title.uppercase(),
            color = CyanMain,
            fontFamily = nunitoFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 11.sp,
            letterSpacing = 1.5.sp,
        )
        content()
    }
}

@Composable
private fun InfoChip(text: String, idIcon: Int? = null) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(Color.Black.copy(alpha = 0.5f))
            .border(1.dp, White.copy(alpha = 0.2f), RoundedCornerShape(20.dp))
            .padding(horizontal = 10.dp, vertical = 5.dp),
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(2.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (idIcon != null) {
                Icon(
                    modifier = Modifier.size(12.dp),
                    painter = painterResource(idIcon),
                    tint = CyanSoft,
                    contentDescription = ""
                )
            }
            Text(text = text, color = White, fontFamily = nunitoFamily, fontSize = 12.sp)
        }

    }
}

@Composable
fun booTextFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedTextColor = White,
    unfocusedTextColor = White,
    focusedBorderColor = CyanMain,
    unfocusedBorderColor = WhiteDim.copy(alpha = 0.4f),
    cursorColor = CyanMain,
    focusedContainerColor = BgInput,
    unfocusedContainerColor = BgInput,
)

@Composable
fun BooTextField(
    modifier: Modifier = Modifier,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    singleLine: Boolean = true,
    maxLines: Int = 1,
) {

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = {
            Text(
                placeholder,
                color = WhiteDim,
                fontFamily = nunitoFamily,
                fontSize = 14.sp
            )
        },
        singleLine = singleLine,
        maxLines = maxLines,
        shape = RoundedCornerShape(12.dp),
        colors = booTextFieldColors(),
        modifier = modifier
    )

}