package com.example.skillcinema

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.ui_home.navigation.Home

@Composable
fun BottomNavBar(navController: NavHostController) {
    val bottomScreens = listOf(
        BottomNavBarItem.HomeItem,
        BottomNavBarItem.SearchItem,
        BottomNavBarItem.ProfileItem
    )

    NavigationBar {
        val navStackBackEntry by navController.currentBackStackEntryAsState()
        val currentGraphRoute = navStackBackEntry?.destination?.route

        bottomScreens.forEach { item ->
            val isSelected = currentGraphRoute == item.route

            NavigationBarItem(
                selected = isSelected,
                icon = { Icon(item.icon, item.title) },
                label = { Text(item.title) },
                onClick = {
                    navController.navigate(item.route) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }
    }
}

sealed class BottomNavBarItem(val title: String, val icon: ImageVector, val route: String) {
    data object HomeItem : BottomNavBarItem("Главное", Icons.Default.Home, Home.HOMESCREEN)
    data object SearchItem : BottomNavBarItem("Поиск", Icons.Default.Search, Search.SEARCHSCREEN)
    data object ProfileItem : BottomNavBarItem("Профиль", Icons.Default.AccountCircle, Profile.PROFILESCREEN)
}