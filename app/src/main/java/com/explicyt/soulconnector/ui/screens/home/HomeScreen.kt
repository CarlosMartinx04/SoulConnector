package com.explicyt.soulconnector.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.explicyt.soulconnector.R
import com.explicyt.soulconnector.ui.navigation.Discover
import com.explicyt.soulconnector.ui.navigation.Likes
import com.explicyt.soulconnector.ui.navigation.Messages
import com.explicyt.soulconnector.ui.navigation.Profile
import com.explicyt.soulconnector.ui.screens.home.discover.DiscoverScreen
import com.explicyt.soulconnector.ui.screens.home.likes.LikesScreen
import com.explicyt.soulconnector.ui.screens.home.messages.MessagesScreen
import com.explicyt.soulconnector.ui.screens.home.profile.ProfileScreen
import com.explicyt.soulconnector.ui.theme.Aqua
import com.explicyt.soulconnector.ui.theme.DeepOcean
import com.explicyt.soulconnector.ui.theme.White
import com.explicyt.soulconnector.ui.theme.nunitoFamily

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onNavigateToLanding: () -> Unit
) {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = DeepOcean
            ) {
                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate(Discover) },
                    icon = {
                        Icon(
                            modifier = Modifier.size(24.dp),
                            painter = painterResource(id = R.drawable.connector),
                            contentDescription = null,
                            tint = Aqua,
                        )
                    },
                    label = {
                        Text(
                            "Discover",
                            fontFamily = nunitoFamily,
                            color = White
                        )
                    }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate(Likes) },
                    icon = {
                        Icon(
                            modifier = Modifier.size(24.dp),
                            painter = painterResource(id = R.drawable.heart),
                            contentDescription = null,
                            tint = Aqua,
                        )
                    },
                    label = {
                        Text(
                            "Likes",
                            fontFamily = nunitoFamily,
                            color = White
                        )
                    }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate(Messages) },
                    icon = {
                        Icon(
                            modifier = Modifier.size(24.dp),
                            painter = painterResource(id = R.drawable.snapchat),
                            contentDescription = null,
                            tint = Aqua,
                        )
                    },
                    label = {
                        Text(
                            "Messages",
                            fontFamily = nunitoFamily,
                            color = White,
                        )
                    }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate(Profile) },
                    icon = {
                        Icon(
                            modifier = Modifier.size(24.dp),
                            painter = painterResource(id = R.drawable.default_user),
                            contentDescription = null,
                            tint = Aqua,
                        )
                    },
                    label = {
                        Text(
                            "Profile",
                            fontFamily = nunitoFamily,
                            color = White
                        )
                    }
                )
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = Discover,
            modifier = Modifier.padding(paddingValues = paddingValues)
        ) {
            composable<Discover> { DiscoverScreen() }
            composable<Likes> { LikesScreen() }
            composable<Messages> { MessagesScreen() }
            composable<Profile> {
                ProfileScreen(
                    onNavigateToLanding = onNavigateToLanding
                )
            }

        }
    }

}