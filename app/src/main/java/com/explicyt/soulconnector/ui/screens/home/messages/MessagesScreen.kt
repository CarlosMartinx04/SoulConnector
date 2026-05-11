package com.explicyt.soulconnector.ui.screens.home.messages

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import com.explicyt.soulconnector.R
import com.explicyt.soulconnector.data.model.Conversation
import com.explicyt.soulconnector.data.model.Message
import com.explicyt.soulconnector.ui.screens.home.profile.booTextFieldColors
import com.explicyt.soulconnector.ui.theme.BgCard
import com.explicyt.soulconnector.ui.theme.BgInput
import com.explicyt.soulconnector.ui.theme.BgMain
import com.explicyt.soulconnector.ui.theme.BgMyMsg
import com.explicyt.soulconnector.ui.theme.BgTheirMsg
import com.explicyt.soulconnector.ui.theme.CyanMain
import com.explicyt.soulconnector.ui.theme.DeepOcean
import com.explicyt.soulconnector.ui.theme.White
import com.explicyt.soulconnector.ui.theme.WhiteDim
import com.explicyt.soulconnector.ui.theme.WhiteSoft
import com.explicyt.soulconnector.ui.theme.nunitoFamily
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun MessagesScreen(
    viewModel: MessagesViewModel = viewModel()
) {

    val conversationsState by viewModel.conversationsState.collectAsState()
    var openedConversation by remember { mutableStateOf<Conversation?>(null) }

    if (openedConversation != null) {
        ChatScreen(
            conversation = openedConversation!!,
            viewModel = viewModel,
            onBack = {
                openedConversation = null
                viewModel.clearChat()
            }
        )
    } else {
        ConversationListScreen(
            state = conversationsState,
            onOpenChat = { conversation ->
                openedConversation = conversation
                viewModel.openChat(
                    matchId = conversation.matchId,
                    otherUid = conversation.otherUid,
                )
            }
        )
    }
}


@Composable
fun ConversationListScreen(
    state: ConversationsUiState,
    onOpenChat: (Conversation) -> Unit,
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgMain)
    ) {
        Text(
            text = "Mensajes",
            color = White,
            fontFamily = nunitoFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 22.sp,
            modifier = Modifier.padding(top = 20.dp, start = 20.dp, bottom = 16.dp)
        )

        HorizontalDivider(color = White.copy(alpha = 0.06f))

        when {
            state.isLoading -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = CyanMain)
                }
            }

            state.conversations.isEmpty() -> {
                EmptyMessage()
            }

            else -> {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(state.conversations) { conversations ->
                        ConversationItem(
                            conversation = conversations,
                            onClick = { onOpenChat(conversations) },
                        )
                        HorizontalDivider(
                            color = White.copy(alpha = 0.4f),
                            modifier = Modifier.padding(start = 80.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ConversationItem(
    modifier: Modifier = Modifier,
    conversation: Conversation,
    onClick: () -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxSize()
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {

        Box {
            if (conversation.otherPhotoUrl != null) {
                AsyncImage(
                    model = conversation.otherPhotoUrl,
                    contentDescription = conversation.otherName,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                )
            } else {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                        .background(BgCard)
                        .border(1.dp, CyanMain.copy(alpha = 0.3f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        modifier = Modifier.size(24.dp),
                        painter = painterResource(id = R.drawable.default_user),
                        contentDescription = "without photo",
                        tint = CyanMain
                    )
                }
            }

            if (conversation.unreadCount > 0) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .size(18.dp)
                        .clip(CircleShape)
                        .background(CyanMain),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = if (conversation.unreadCount > 9) "+9" else "${conversation.unreadCount}",
                        color = Color.Black,
                        fontSize = 10.sp,
                        fontFamily = nunitoFamily,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(Modifier.width(12.dp))

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            Text(
                text = conversation.otherName,
                color = White,
                fontFamily = nunitoFamily,
                fontWeight = if (conversation.unreadCount > 0) FontWeight.Bold else FontWeight.Normal,
            )
            Text(
                text = conversation.lastMessage.ifBlank { "Iniciasteis una conversación" },
                color = if (conversation.unreadCount > 0) CyanMain else WhiteSoft,
                fontFamily = nunitoFamily,
                fontSize = 13.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                fontWeight = if (conversation.unreadCount > 0) FontWeight.SemiBold else FontWeight.Normal,
            )
        }

        Spacer(modifier = Modifier.width(8.dp))
        if (conversation.lastMessageTime > 0) {
            Text(
                text = formatTime(conversation.lastMessageTime),
                color = WhiteDim,
                fontFamily = nunitoFamily,
                fontSize = 11.sp
            )
        }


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
    LaunchedEffect(chatState.messages.size) {
        if (chatState.messages.isNotEmpty()) {
            listState.animateScrollToItem(chatState.messages.lastIndex)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgMain)
    ) {
        ChatHeader(
            name = chatState.otherName,
            photoUrl = chatState.otherPhotoUrl,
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
                items(chatState.messages) { message ->
                    MessageBubble(
                        message = message,
                        isFromMe = message.senderId == viewModel.currentUid
                    )
                }
                item { Spacer(Modifier.height(8.dp)) }
            }
        }

        ChatInput(
            text = inputText,
            isSending = chatState.isSending,
            onChange = viewModel::onInputChange,
            onSend = {
                viewModel.sendMessage(
                    matchId = conversation.matchId,
                    otherUid = conversation.otherUid
                )
            }
        )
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
            .fillMaxWidth()
            .background(BgMain)
            .padding(horizontal = 8.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        IconButton(
            onClick = onBack,
        ) {
            Icon(
                painter = painterResource(id = R.drawable.official_back_button),
                tint = DeepOcean,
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
                    text = name, //without photo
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
        horizontalArrangement = if (isFromMe) Arrangement.End else Arrangement.Start,
    ) {

        Box(
            modifier = Modifier
                .widthIn(max = 280.dp)
                .clip(
                    RoundedCornerShape(
                        topStart = 18.dp,
                        topEnd = 18.dp,
                        bottomStart = if (isFromMe) 18.dp else 4.dp,
                        bottomEnd = if (isFromMe) 4.dp else 18.dp,
                    )
                )
                .background(if (isFromMe) BgMyMsg else BgTheirMsg)
                .padding(horizontal = 14.dp, vertical = 10.dp)
        ) {
            Column() {
                Text(
                    text = message.text,
                    color = if (isFromMe) Color.Black else White,
                    fontFamily = nunitoFamily,
                    fontSize = 14.sp,
                    lineHeight = 20.sp,
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = formatTime(message.timestamp),
                    color = if (isFromMe) Color.Black.copy(alpha = 0.5f) else WhiteDim,
                    fontFamily = nunitoFamily,
                    fontSize = 10.sp,
                    modifier = Modifier.align(Alignment.End)
                )
            }
        }
    }
}


@Composable
fun ChatInput(
    text: String,
    isSending: Boolean,
    onChange: (String) -> Unit,
    onSend: () -> Unit,
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(BgMain)
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        OutlinedTextField(
            modifier = Modifier.weight(1f),
            value = text,
            onValueChange = onChange,
            placeholder = {
                Text(
                    text = "Escribe un mensaje",
                    color = WhiteDim,
                    fontFamily = nunitoFamily,
                    fontSize = 14.sp
                )
            },
            singleLine = false,
            maxLines = 4,
            shape = RoundedCornerShape(24.dp),
            colors = booTextFieldColors(),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
            keyboardActions = KeyboardActions(
                onSend = { onSend() })
        )

        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(if (text.isNotBlank()) CyanMain else BgCard)
                .border(
                    1.dp,
                    if (text.isNotBlank()) CyanMain else WhiteDim.copy(alpha = 0.3f),
                    CircleShape
                )
                .clickable { if (text.isNotBlank() && !isSending) onSend() },
            contentAlignment = Alignment.Center
        ) {
            if (isSending) {
                CircularProgressIndicator(
                    color = if (text.isNotBlank()) Color.Black else CyanMain,
                    modifier = Modifier.size(20.dp),
                    strokeWidth = 2.dp,
                )
            } else {
                Icon(
                    painter = painterResource(id = R.drawable.send),
                    tint = if (text.isNotBlank()) Color.Black else WhiteDim,
                    contentDescription = "send",
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }

}

@Composable
fun EmptyMessage(modifier: Modifier = Modifier) {

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = "Sin mensajes",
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


private fun formatTime(timestamp: Long): String {
    if (timestamp == 0L) return ""
    val now = System.currentTimeMillis()
    val diff = now - timestamp
    return when {
        diff < 60_000 -> "ahora"
        diff < 3_600_000 -> "${diff / 60_000}m"
        diff < 86_400_000 -> SimpleDateFormat("HH:mm", Locale.forLanguageTag("es")).format(
            Date(
                timestamp
            )
        )

        else -> SimpleDateFormat("HH:mm", Locale.forLanguageTag("es")).format(Date(timestamp))
    }
}














