package com.explicyt.soulconnector.ui.screens.home.messages

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.animateScrollBy
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import com.explicyt.soulconnector.R
import com.explicyt.soulconnector.data.model.Conversation
import com.explicyt.soulconnector.data.model.Message
import com.explicyt.soulconnector.ui.theme.BgBackground
import com.explicyt.soulconnector.ui.theme.BgCard
import com.explicyt.soulconnector.ui.theme.BgMain
import com.explicyt.soulconnector.ui.theme.CyanMain
import com.explicyt.soulconnector.ui.theme.White
import com.explicyt.soulconnector.ui.theme.nunitoFamily

@Composable
fun MessagesScreen(
    viewModel: MessagesViewModel = viewModel()
) {

    val conversationsState by viewModel.conversationsState.collectAsState()
    var openConversationsState by remember { mutableStateOf<Conversation?>(null) }



    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("Messages")
    }

}


@Composable
fun ChatScreen(
    conversation: Conversation,
    viewModel: MessagesViewModel,
    onBack: () -> Unit,
) {
    val chatState by viewModel.chatState.collectAsState()
    val inputText by viewModel.inputText.collectAsState()
    val listState = rememberLazyListState()

    //Scroll to the last message
    LaunchedEffect(chatState.messages.isNotEmpty()) {
        if (chatState.messages.isNotEmpty()) {
            listState.animateScrollToItem(chatState.messages.lastIndex)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgMain)
            .imePadding() //Keyboard
    ) {
        ChatHeader(
            name = chatState.otherName.ifBlank { conversation.otherName },
            photoUrl = chatState.otherPhotoUrl ?: conversation.otherPhotoUrl,
            onBack = onBack,
        )

        HorizontalDivider(color = White.copy(alpha = 0.06f))

        if (chatState.isLoading) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = CyanMain)
            }
        } else {
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
                reverseLayout = false,
            ) {
                item { Spacer(Modifier.height(8.dp)) }
                item (chatState.messages) { message ->
                    
                }
            }
        }

    }
}


@Composable
fun ChatHeader(
    modifier: Modifier = Modifier,
    name: String,
    photoUrl: String?,
    onBack: () -> Unit,
) {


    Row(
        modifier = Modifier
            .fillMaxSize()
            .background(BgMain)
            .padding(horizontal = 8.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        IconButton(
            onClick = onBack,
        ) {
            Icon(
                painter = painterResource(id = R.drawable.official_back_button),
                tint = Color.Black,
                contentDescription = "back",
                modifier = modifier.size(24.dp),
            )
        }

        if (photoUrl != null) {
            AsyncImage(
                model = photoUrl,
                contentDescription = "fotoUrl",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
            )
        } else {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(BgCard)
                    .border(1.dp, CyanMain.copy(alpha = 0.3f), CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = name, //
                    color = CyanMain,
                    fontFamily = nunitoFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            }
        }

        Spacer(modifier = Modifier.width(10.dp))


        Column() {
            Text(
                text = name,
                color = White,
                fontFamily = nunitoFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )

            Text(
                text = "Match",
                color = CyanMain,
                fontFamily = nunitoFamily,
                fontWeight = FontWeight.Normal,
                fontSize = 16.sp
            )
        }
    }
}

@Composable
fun MessageBubble(
    message: Message,
    isFromMe: Boolean,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if(isFromMe) Arrangement.End else Arrangement.Start,
    ){

        Box(
            modifier = Modifier
                .widthIn(max = 280.dp)
        )

    }
}
















