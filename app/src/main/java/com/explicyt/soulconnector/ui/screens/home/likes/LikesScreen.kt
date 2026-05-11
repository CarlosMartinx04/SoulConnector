package com.explicyt.soulconnector.ui.screens.home.likes

import android.graphics.drawable.GradientDrawable
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Transparent
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import com.explicyt.soulconnector.ui.theme.BgBackground
import com.explicyt.soulconnector.ui.theme.BgMain
import com.explicyt.soulconnector.ui.theme.BhCard
import com.explicyt.soulconnector.ui.theme.CyanMain
import com.explicyt.soulconnector.ui.theme.TransparentBlack
import com.explicyt.soulconnector.ui.theme.White
import com.explicyt.soulconnector.ui.theme.WhiteSoft
import com.explicyt.soulconnector.ui.theme.nunitoFamily

@Composable
fun LikesScreen(
    modifier: Modifier = Modifier,
    viewModel: LikesViewModel = viewModel(),
) {

    val uiState by viewModel.uiState.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BgMain),
    ) {

        Column(modifier = Modifier.fillMaxSize()) {
            Text(
                text = "Likes",
                fontFamily = nunitoFamily,
                color = White,
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp,
                modifier = Modifier.padding(top = 20.dp, start = 20.dp)
            )

            val newLikes = uiState.users.count() {it.hasLikeMe}

            Text(
                text = if (newLikes > 0) "Personas te han dado like" else "Descubre nuevas conexiones",
                color = if (newLikes > 0) CyanMain else WhiteSoft,
                fontFamily = nunitoFamily,
                fontSize = 12.sp,
                modifier = Modifier.padding(start = 20.dp, top = 4.dp, bottom = 12.dp)
            )

            HorizontalDivider(color = White. copy(alpha = 0.05f))

            when {
                uiState.isLoading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ){
                        CircularProgressIndicator(
                            color = CyanMain
                        )
                    }
                }

                uiState.users.isEmpty() -> {
                    EmptyLikes()
                }

                else -> {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        modifier = Modifier.fillMaxSize().padding(horizontal = 12.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(uiState.users) { user ->
                            LikeCard(user = user)
                        }
                    }
                }

            }

        }
    }

}


@Composable
fun LikeCard(user: LikeUser) {

    val isBlurred = user.hasLikeMe && !user.iLikedThem

    Box(
        modifier = Modifier
            .aspectRatio(0.75f)
            .clip(RoundedCornerShape(16.dp))
    ) {
        AsyncImage(
            model = user.profilePhotoUrl,
            contentDescription = "fotoUrl",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .then(if (isBlurred) Modifier.blur(18.dp) else Modifier) //blur
        )

//        Box(
//            modifier = Modifier
//                .fillMaxSize()
//                .align(Alignment.BottomCenter)
//                .background(
//                    Brush.verticalGradient(listOf(Transparent.copy(alpha = 0.5f), BhCard.copy(alpha = 0.5f)))
//                )
//        )

        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(10.dp)
        ) {
            Text(
                text = if (isBlurred) "???" else "${user.name}, ${user.age}",
                fontFamily = nunitoFamily,
                color = White,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
            )
        }
    }
}


@Composable
fun EmptyLikes(modifier: Modifier = Modifier) {

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = "Sin Likes",
            color = White,
            fontFamily = nunitoFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Empieza a descubrir conexiones",
            color = WhiteSoft,
            fontFamily = nunitoFamily,
            fontWeight = FontWeight.Normal,
            fontSize = 15.sp,
            textAlign = TextAlign.Center
        )
    }

}
