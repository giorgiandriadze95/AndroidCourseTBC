package com.example.finalsummary8.presentation.screen.chatlist

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.rememberAsyncImagePainter
import com.example.finalsummary8.R
import com.example.finalsummary8.data.model.ChatDto
import com.example.finalsummary8.data.model.MessageType
import com.example.finalsummary8.presentation.ui.theme.*

@Composable
fun ChatListScreen(viewModel: ChatListViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(viewModel.sideEffect) {
        viewModel.sideEffect.collect { sideEffect ->
            when (sideEffect) {
                is ChatListSideEffect.ShowSnackBar -> {
                    snackbarHostState.showSnackbar(sideEffect.message)
                }
            }
        }
    }

    FinalSummary8Theme {
        ChatListContent(
            state = state,
            onEvent = viewModel::onEvent,
            snackbarHostState = snackbarHostState
        )
    }
}

@Composable
private fun ChatListContent(
    state: ChatListState,
    onEvent: (ChatListEvent) -> Unit,
    snackbarHostState: SnackbarHostState
) {
    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = { TopBar(onEvent = onEvent) },
        bottomBar = { BottomNavigationBar() }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(BackgroundDark)
        ) {
            if (state.isLoading) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            } else if (state.errorMessage != null) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(text = state.errorMessage, color = TextWhite)
                }
            } else {
                ChatList(chats = state.chats)
            }
        }
    }
}

@Composable
private fun TopBar(onEvent: (ChatListEvent) -> Unit) {
    var searchText by remember { mutableStateOf("") }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        SearchBar(modifier = Modifier.weight(1f), value = searchText, onValueChange = { searchText = it })
        Spacer(Modifier.width(16.dp))
        FilterButton(onClick = { onEvent(ChatListEvent.SearchChats(searchText)) })
    }
}

@Composable
private fun SearchBar(modifier: Modifier = Modifier, value: String, onValueChange: (String) -> Unit) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier
            .height(56.dp)
            .background(SearchBarGray, RoundedCornerShape(16.dp)),
        leadingIcon = {
            Icon(painter = painterResource(id = R.drawable.ic_google), contentDescription = "Search", tint = IconGray)
        },
        placeholder = { Text("Search", color = TextGray) },
        colors = TextFieldDefaults.colors(
            focusedTextColor = TextWhite,
            unfocusedTextColor = TextWhite,
            focusedContainerColor = SearchBarGray,
            unfocusedContainerColor = SearchBarGray,
            disabledContainerColor = SearchBarGray,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            disabledIndicatorColor = Color.Transparent
        )
    )
}

@Composable
fun FilterButton(onClick: () -> Unit) {
    Box(
        modifier = Modifier.clickable(
            interactionSource = remember { MutableInteractionSource() },
            indication = null, // To disable the ripple effect which is causing the crash
            onClick = onClick
        ),
        contentAlignment = Alignment.Center
    ) {
        Image(painter = painterResource(id = R.drawable.bg_icon_filter), contentDescription = "Filter Background")
        Icon(painter = painterResource(id = R.drawable.ic_filter), contentDescription = "Filter", tint = BackgroundDark)
    }
}

@Composable
private fun ChatList(chats: List<ChatDto>) {
    LazyColumn(modifier = Modifier.padding(horizontal = 16.dp)) {
        items(chats) { chat ->
            ChatItem(chat = chat)
        }
    }
}

@Composable
private fun ChatItem(chat: ChatDto) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = rememberAsyncImagePainter(
                model = chat.image,
                placeholder = painterResource(id = R.drawable.bg_avatar)
            ),
            contentDescription = "Avatar",
            modifier = Modifier
                .size(56.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = 16.dp)
        ) {
            Text(text = chat.owner, color = TextWhite, fontWeight = FontWeight.SemiBold)
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (chat.lastMessageType == MessageType.VOICE) {
                    Icon(painter = painterResource(id = R.drawable.ic_voice), contentDescription = null, tint = TextGray, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                }
                if (chat.lastMessageType == MessageType.FILE) {
                    Icon(painter = painterResource(id = R.drawable.ic_file), contentDescription = null, tint = TextGray, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                }
                Text(text = chat.lastMessage, color = TextGray, fontSize = 14.sp)
            }
        }

        Column(horizontalAlignment = Alignment.End) {
            Text(text = chat.lastActive, color = TextGray, fontSize = 12.sp)
            Spacer(modifier = Modifier.height(4.dp))
            if (chat.unreadMessages > 0) {
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .background(UnreadCountGreen, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = chat.unreadMessages.toString(),
                        color = Color.White,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            } else if (chat.isTyping) {
                Text("...", color = AccentGreen, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun BottomNavigationBar() {
    NavigationBar(
        modifier = Modifier.clip(RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)),
        containerColor = BottomNavGray
    ) {
        NavigationBarItem(
            icon = { Icon(Icons.Default.FavoriteBorder, contentDescription = "Favorites") },
            selected = false,
            onClick = { /*TODO*/ },
            colors = NavigationBarItemDefaults.colors(indicatorColor = BottomNavGray, unselectedIconColor = IconGray)
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
            selected = false,
            onClick = { /*TODO*/ },
            colors = NavigationBarItemDefaults.colors(indicatorColor = BottomNavGray, unselectedIconColor = IconGray)
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.MailOutline, contentDescription = "Messages") },
            selected = true,
            onClick = { /*TODO*/ },
            colors = NavigationBarItemDefaults.colors(indicatorColor = BottomNavGray, selectedIconColor = AccentGreen, unselectedIconColor = IconGray)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ChatListScreenPreview() {
    FinalSummary8Theme(darkTheme = true) {
        ChatListContent(
            state = ChatListState(
                chats = listOf(
                    ChatDto(id=1, image="https://www.alia.ge/wp-content/uploads/2022/09/grisha.jpg", owner="გრიშა ონიანი", lastMessage="თავის ტერიტორიას ბომბავდა", lastActive="4:20 PM", unreadMessages=3, isTyping=false, lastMessageType=MessageType.TEXT),
                    ChatDto(id=2, image=null, owner="ჯემალ კაკაურიძე", lastMessage="შემოგევლე", lastActive="3:00 AM", unreadMessages=0, isTyping=true, lastMessageType=MessageType.VOICE),
                    ChatDto(id=3, image="https://i.ytimg.com/vi/KYY0TBqTfQg/hqdefault.jpg", owner="გურამ ჯინორია", lastMessage="ცოცხალი ვარ მა რა ვარ შე..", lastActive="1:00 ", unreadMessages=0, isTyping=false, lastMessageType=MessageType.FILE),
                    ChatDto(id=4, image="", owner="კაკო წენგუაშვილი", lastMessage="ადამიანი რო მოსაკლავად გაგიმეტებს", lastActive="1:00 PM", unreadMessages=0, isTyping=false, lastMessageType=MessageType.TEXT)
                )
            ),
            onEvent = {},
            snackbarHostState = SnackbarHostState()
        )
    }
}