package com.explicyt.soulconnector.ui.screens.home.discover

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.calculateTargetValue
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.splineBasedDecay
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.horizontalDrag
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.positionChange
import androidx.compose.ui.input.pointer.util.VelocityTracker
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import com.explicyt.soulconnector.R
import com.explicyt.soulconnector.ui.theme.BgCard
import com.explicyt.soulconnector.ui.theme.BgMain
import com.explicyt.soulconnector.ui.theme.CyanMain
import com.explicyt.soulconnector.ui.theme.DeepOcean
import com.explicyt.soulconnector.ui.theme.White
import com.explicyt.soulconnector.ui.theme.WhiteSoft
import com.explicyt.soulconnector.ui.theme.nunitoFamily
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import kotlin.math.absoluteValue
import kotlin.math.roundToInt

private val LikeGreen = Color(0xFF4CAF50)
private val DislikeRed = Color(0xFFAF4C4C)
private const val SWIPE_THRESHOLD = 350f //->SwipeableCard

@Composable
fun DiscoverScreen(
    viewModel: DiscoverViewModel = viewModel()
) {

    val uiState by viewModel.uiState.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BgMain),
    ) {
        when {
            uiState.isLoading -> {
                CircularProgressIndicator(
                    color = CyanMain,
                    modifier = Modifier.align(Alignment.Center)
                )
            }

            uiState.isEmpty -> {
                EmptyState(onRetry = viewModel::onRetry)
            }

            uiState.cards.isNotEmpty() -> {

                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.SpaceBetween,
                ) {

                    Text(
                        text = "Descubrir",
                        color = White,
                        fontFamily = nunitoFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp,
                        modifier = Modifier.padding(top = 20.dp, start = 20.dp)
                    )

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        contentAlignment = Alignment.Center,
                    ) {

                        val visibleCards = uiState.cards.take(3).reversed()
                        visibleCards.forEachIndexed { index, card ->
                            val isTop = index == visibleCards.lastIndex

                            if (isTop) {
                                SwipeableCard(
                                    card = card,
                                    onLink = viewModel::onLike,
                                    onDislike = viewModel::onDislike
                                )
                            } else {
                                val scale = 1f - (visibleCards.lastIndex - index) * 0.04f
                                val offset = (visibleCards.lastIndex - index) * 12
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .offset(y = offset.dp)
                                        .alpha(scale)
                                        .clip(RoundedCornerShape(24.dp))
                                        .background(BgCard)
                                )
                            }
                        }
                    }

                    ActionButtons(
                        onDislike = viewModel::onDislike,
                        onLink = viewModel::onLike,
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                }
            }
        }

        uiState.errorMessage?.let {
            Text(
                text = it,
                color = DislikeRed,
                fontFamily = nunitoFamily,
                fontSize = 13.sp,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 16.dp)
            )
        }

        AnimatedVisibility(
            visible = uiState.matchName != null,
            enter = fadeIn() + scaleIn(),
            exit = fadeOut() + scaleOut(),
            modifier = Modifier.align(Alignment.Center)
        ) {
            uiState.matchName?.let { name ->
                MatchPopup(
                    name = name,
                    onDismissed = viewModel::onMatchDismissed
                )
            }
        }
    }
}

@Composable
fun EmptyState(
    onRetry: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            textAlign = TextAlign.Center,
            text = "SIN\nRESULTADOS",
            color = White,
            fontFamily = nunitoFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 40.sp,
            lineHeight = 48.sp,
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = "No hay mas perfiles",
            color = White,
            fontFamily = nunitoFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
        )
        Text(
            text = "Vuelve mas tarde",
            color = White,
            fontFamily = nunitoFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
        )

        Spacer(Modifier.height(12.dp))

        IconButton(
            onClick = onRetry,
            modifier = Modifier
                .size(56.dp)
                .clip(CircleShape)
                .background(BgCard)
                .border(2.dp, CyanMain.copy(alpha = 0.5f), CircleShape)
        ) {
            Icon(
                painter = painterResource(R.drawable.load),
                contentDescription = "Reintentar",
                tint = CyanMain,
                modifier = Modifier.size(26.dp)
            )
        }
    }
}


@Composable
fun SwipeableCard(
    card: UserCard,
    onLink: () -> Unit,
    onDislike: () -> Unit,
) {
    val scope = rememberCoroutineScope()
    val offsetX = remember { Animatable(0f) }
    val offsetY = remember { Animatable(0f) }


    val rotation = (offsetX.value / 30f).coerceIn(-15f, 15f)

    val likeAlpha = (offsetX.value / SWIPE_THRESHOLD).coerceIn(0f, 1f)
    val dislikeAlpha = (-offsetY.value / SWIPE_THRESHOLD).coerceIn(0f, 1f)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .offset {
                IntOffset(
                    offsetX.value.roundToInt(),
                    offsetY.value.roundToInt(),
                )
            }
            .rotate(rotation)
            .clip(RoundedCornerShape(24.dp)) //Rounded(24.dp)
            .pointerInput(Unit) {
                detectDragGestures(
                    onDragEnd = {
                        scope.launch {
                            when {
                                offsetX.value < SWIPE_THRESHOLD -> onLink()
                                offsetX.value > -SWIPE_THRESHOLD -> onDislike()
                                else -> {
                                    offsetX.animateTo(
                                        targetValue = 0f,
                                        animationSpec = spring(
                                            dampingRatio = Spring.DampingRatioNoBouncy,
                                            stiffness = Spring.StiffnessLow,
                                        )
                                    )
                                    offsetY.animateTo(
                                        targetValue = 0f,
                                        animationSpec = spring(stiffness = Spring.StiffnessLow)
                                    )
                                }
                            }
                        }
                    },
                    onDrag = { change, dragAmount ->
                        change.consume()
                        scope.launch {
                            offsetX.snapTo(offsetX.value + dragAmount.x)
                            offsetY.snapTo(offsetY.value + dragAmount.y * 0.3f)
                        }
                    }
                )
            }
    ) {

        if (card.profilePhotoUrl != null) {
            AsyncImage(
                model = card.profilePhotoUrl,
                contentDescription = "PHOTO",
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
                Text(
                    text = "User",
                    color = White,
                    fontFamily = nunitoFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 28.sp,
                )
            }

        }


        //Gradient
        Box(
            modifier = Modifier
                .fillMaxSize()
                .height(280.dp)
                .align(Alignment.BottomCenter)
                .background(
                    Brush.verticalGradient(listOf(Color.Transparent, White.copy(0.5f)))
                )
        )

        //Rigth like
        Box(
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(24.dp)
                .alpha(likeAlpha)
                .border(3.dp, LikeGreen, RoundedCornerShape(8.dp))
                .padding(horizontal = 12.dp, vertical = 6.dp)
        ) {
            Text(
                text = "Like",
                color = LikeGreen,
                fontFamily = nunitoFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 28.sp,
            )
        }

        //left Dislike
        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(24.dp)
                .alpha(dislikeAlpha)
                .border(width = 3.dp, color = DislikeRed, shape = RoundedCornerShape(8.dp))
                .padding(horizontal = 12.dp, vertical = 6.dp)
        ) {

            Text(
                text = "DisLike",
                color = DislikeRed,
                fontFamily = nunitoFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 28.sp,
            )
        }

        UserInfo(card = card)

    }
}


@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun UserInfo(card: UserCard) {

    Column(
        modifier = Modifier
            .padding(20.dp)
            .fillMaxSize(),
    ) {

        Row(verticalAlignment = Alignment.Bottom) {
            Text(
                text = card.name,
                color = White,
                fontFamily = nunitoFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 28.sp,
            )

            if (card.age > 0) {
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "${card.age}",
                    color = WhiteSoft,
                    fontFamily = nunitoFamily,
                    fontSize = 24.sp,
                )
            }
        }


        val location = listOf(card.city, card.country)
            .filter { it.isNotBlank() }
            .joinToString(", ")

        if (location.isNotBlank()) {
            Text(
                text = location,
                color = White,
                fontFamily = nunitoFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 28.sp,
            )
        }

        if (card.bio.isNotBlank()) {
            Text(
                text = card.bio,
                color = White.copy(alpha = 0.8f),
                fontFamily = nunitoFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                maxLines = 2,
                modifier = Modifier.padding(top = 6.dp)
            )
        }

        if (card.hobbies.isNotEmpty()) {
            Spacer(Modifier.height(10.dp))
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {

                card.hobbies.take(4).forEach { hobby ->
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .background(Color.Black.copy(alpha = 0.5f))
                            .border(1.dp, CyanMain.copy(alpha = 0.5f), RoundedCornerShape(20.dp))
                            .padding(horizontal = 10.dp, vertical = 5.dp)
                    ) {
                        Text(
                            text = hobby,
                            color = CyanMain,
                            fontFamily = nunitoFamily,
                            fontSize = 12.sp,
                        )
                    }
                }
            }
        }
    }
}


@Composable
private fun ActionButtons(
    onDislike: () -> Unit,
    onLink: () -> Unit,
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 60.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {


        IconButton(
            onClick = onDislike,
            modifier = Modifier
                .size(64.dp)
                .clip(CircleShape)
                .background(BgCard)
                .border(2.dp, DislikeRed.copy(alpha = 0.5f), CircleShape)
        ) {
            Icon(
                painter = painterResource(R.drawable.curved_cross),
                contentDescription = "",
                tint = DislikeRed,
                modifier = Modifier.size(30.dp)
            )
        }

        IconButton(
            onClick = onLink,
            modifier = Modifier
                .size(64.dp)
                .clip(CircleShape)
                .background(BgCard)
                .border(2.dp, LikeGreen.copy(alpha = 0.5f), CircleShape)
        ) {
            Icon(
                painter = painterResource(R.drawable.tick),
                contentDescription = "",
                tint = LikeGreen,
                modifier = Modifier.size(30.dp)
            )
        }
    }
}


@Composable
fun MatchPopup(
    name: String,
    onDismissed: () -> Unit
) {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.85f)),
        contentAlignment = Alignment.Center
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(40.dp),
        ) {

            Text(
                text = "¡Match!",
                color = CyanMain,
                fontFamily = nunitoFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 32.sp,
            )

            Text(
                text = "Tu y $name os habeis gustado",
                color = White,
                fontFamily = nunitoFamily,
                fontWeight = FontWeight.Normal,
                fontSize = 16.sp,
            )

            Spacer(modifier = Modifier.height(16.dp))

            Box(
                modifier = Modifier
                    .width(200.dp)
                    .height(50.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(CyanMain),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "Enviar mensaje",
                    color = Color.Black,
                    fontFamily = nunitoFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Seguir descubriendo",
                color = WhiteSoft,
                fontFamily = nunitoFamily,
                fontSize = 15.sp,
                modifier = Modifier
                    .padding(8.dp)
                    .clickable(
                        onClick = onDismissed
                    )
            )

        }

        IconButton(
            onClick = onDismissed,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(16.dp)
        ) {
            Icon(
                painter = painterResource(R.drawable.curved_cross),
                contentDescription = ""
            )
        }
    }
}

//
//fun Modifier.swipeToDismiss(
//    onDismissed: () -> Unit
//): Modifier = composed {
//    val offsetX = remember { Animatable(0f) }
//    pointerInput(Unit) {
//        // Used to calculate fling decay.
//        val decay = splineBasedDecay<Float>(this)
//        // Use suspend functions for touch events and the Animatable.
//        coroutineScope {
//            while (true) {
//                val velocityTracker = VelocityTracker()
//                // Stop any ongoing animation.
//                offsetX.stop()
//                awaitPointerEventScope {
//                    // Detect a touch down event.
//                    val pointerId = awaitFirstDown().id
//
//                    horizontalDrag(pointerId) { change ->
//                        // Update the animation value with touch events.
//                        launch {
//                            offsetX.snapTo(
//                                offsetX.value + change.positionChange().x
//                            )
//                        }
//                        velocityTracker.addPosition(
//                            change.uptimeMillis,
//                            change.position
//                        )
//                    }
//                }
//                // No longer receiving touch events. Prepare the animation.
//                val velocity = velocityTracker.calculateVelocity().x
//                val targetOffsetX = decay.calculateTargetValue(
//                    offsetX.value,
//                    velocity
//                )
//                // The animation stops when it reaches the bounds.
//                offsetX.updateBounds(
//                    lowerBound = -size.width.toFloat(),
//                    upperBound = size.width.toFloat()
//                )
//                launch {
//                    if (targetOffsetX.absoluteValue <= size.width) {
//                        // Not enough velocity; Slide back.
//                        offsetX.animateTo(
//                            targetValue = 0f,
//                            initialVelocity = velocity
//                        )
//                    } else {
//                        // The element was swiped away.
//                        offsetX.animateDecay(velocity, decay)
//                        onDismissed()
//                    }
//                }
//            }
//        }
//    }
//        .offset { IntOffset(offsetX.value.roundToInt(), 0) }
//}