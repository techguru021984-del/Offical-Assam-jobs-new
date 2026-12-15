package com.example.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Menu
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.NavTab
import com.example.ui.theme.AccentOrange
import com.example.ui.theme.RoyalBlue100
import com.example.ui.theme.RoyalBlue900
import com.example.ui.theme.Slate500

@Composable
fun PortalBottomNavBar(
  currentTab: NavTab,
  savedCount: Int,
  onTabSelected: (NavTab) -> Unit,
  modifier: Modifier = Modifier
) {
  NavigationBar(
    modifier = modifier.testTag("portal_bottom_nav_bar"),
    containerColor = MaterialTheme.colorScheme.surface,
    tonalElevation = 6.dp
  ) {
    // Home
    NavigationBarItem(
      selected = currentTab == NavTab.HOME,
      onClick = { onTabSelected(NavTab.HOME) },
      icon = {
        Icon(
          imageVector = if (currentTab == NavTab.HOME) Icons.Filled.Home else Icons.Outlined.Home,
          contentDescription = "Home"
        )
      },
      label = {
        Text(
          text = "Home",
          style = MaterialTheme.typography.labelMedium.copy(
            fontWeight = if (currentTab == NavTab.HOME) FontWeight.Bold else FontWeight.Medium
          )
        )
      },
      colors = NavigationBarItemDefaults.colors(
        selectedIconColor = RoyalBlue900,
        selectedTextColor = RoyalBlue900,
        indicatorColor = RoyalBlue100,
        unselectedIconColor = Slate500,
        unselectedTextColor = Slate500
      ),
      modifier = Modifier.testTag("nav_tab_home")
    )

    // Saved Jobs
    NavigationBarItem(
      selected = currentTab == NavTab.SAVED,
      onClick = { onTabSelected(NavTab.SAVED) },
      icon = {
        BadgedBox(
          badge = {
            if (savedCount > 0) {
              Badge(
                containerColor = AccentOrange,
                contentColor = Color.White
              ) {
                Text(text = "$savedCount")
              }
            }
          }
        ) {
          Icon(
            imageVector = if (currentTab == NavTab.SAVED) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
            contentDescription = "Saved Jobs"
          )
        }
      },
      label = {
        Text(
          text = "Saved Jobs",
          style = MaterialTheme.typography.labelMedium.copy(
            fontWeight = if (currentTab == NavTab.SAVED) FontWeight.Bold else FontWeight.Medium
          )
        )
      },
      colors = NavigationBarItemDefaults.colors(
        selectedIconColor = RoyalBlue900,
        selectedTextColor = RoyalBlue900,
        indicatorColor = RoyalBlue100,
        unselectedIconColor = Slate500,
        unselectedTextColor = Slate500
      ),
      modifier = Modifier.testTag("nav_tab_saved")
    )

    // Categories
    NavigationBarItem(
      selected = currentTab == NavTab.CATEGORIES,
      onClick = { onTabSelected(NavTab.CATEGORIES) },
      icon = {
        Icon(
          imageVector = if (currentTab == NavTab.CATEGORIES) Icons.Filled.GridView else Icons.Outlined.GridView,
          contentDescription = "Categories"
        )
      },
      label = {
        Text(
          text = "Categories",
          style = MaterialTheme.typography.labelMedium.copy(
            fontWeight = if (currentTab == NavTab.CATEGORIES) FontWeight.Bold else FontWeight.Medium
          )
        )
      },
      colors = NavigationBarItemDefaults.colors(
        selectedIconColor = RoyalBlue900,
        selectedTextColor = RoyalBlue900,
        indicatorColor = RoyalBlue100,
        unselectedIconColor = Slate500,
        unselectedTextColor = Slate500
      ),
      modifier = Modifier.testTag("nav_tab_categories")
    )

    // Menu
    NavigationBarItem(
      selected = currentTab == NavTab.MENU,
      onClick = { onTabSelected(NavTab.MENU) },
      icon = {
        Icon(
          imageVector = if (currentTab == NavTab.MENU) Icons.Filled.Menu else Icons.Outlined.Menu,
          contentDescription = "Menu"
        )
      },
      label = {
        Text(
          text = "Menu",
          style = MaterialTheme.typography.labelMedium.copy(
            fontWeight = if (currentTab == NavTab.MENU) FontWeight.Bold else FontWeight.Medium
          )
        )
      },
      colors = NavigationBarItemDefaults.colors(
        selectedIconColor = RoyalBlue900,
        selectedTextColor = RoyalBlue900,
        indicatorColor = RoyalBlue100,
        unselectedIconColor = Slate500,
        unselectedTextColor = Slate500
      ),
      modifier = Modifier.testTag("nav_tab_menu")
    )
  }
}
