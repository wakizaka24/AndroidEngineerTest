package com.example.userdirectory.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.userdirectory.ui.userlist.UserListScreen

object Routes {
    const val USER_LIST = "users"
}

@Composable
fun UserDirectoryNavHost() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Routes.USER_LIST) {
        composable(Routes.USER_LIST) {
            UserListScreen(
                // Detail navigation is added in the "user detail" feature PR.
                onUserClick = { /* no-op for now */ },
            )
        }
    }
}
