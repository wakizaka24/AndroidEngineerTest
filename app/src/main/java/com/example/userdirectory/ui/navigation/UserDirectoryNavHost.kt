package com.example.userdirectory.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.userdirectory.ui.userdetail.UserDetailScreen
import com.example.userdirectory.ui.userlist.UserListScreen

object Routes {
    const val USER_LIST = "users"
    const val USER_DETAIL = "userDetail/{userId}"

    fun userDetail(userId: Int) = "userDetail/$userId"
}

@Composable
fun UserDirectoryNavHost() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Routes.USER_LIST) {
        composable(Routes.USER_LIST) {
            UserListScreen(
                onUserClick = { userId -> navController.navigate(Routes.userDetail(userId)) { launchSingleTop = true } },
            )
        }
        composable(
            route = Routes.USER_DETAIL,
            arguments = listOf(navArgument("userId") { type = NavType.IntType }),
        ) {
            UserDetailScreen(onBack = { navController.popBackStack() })
        }
    }
}
