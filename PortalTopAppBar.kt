package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.RoyalBlue900
import com.example.ui.theme.Slate600

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PortalTopAppBar(
  isSearchActive: Boolean,
  searchQuery: String,
  onSearchQueryChanged: (String) -> Unit,
  onToggleSearch: () -> Unit,
  onRefresh: () -> Unit,
  isDarkMode: Boolean,
  onToggleTheme: () -> Unit,
  modifier: Modifier = Modifier
) {
  val focusRequester = remember { FocusRequester() }

  LaunchedEffect(isSearchActive) {
    if (isSearchActive) {
      focusRequester.requestFocus()
    }
  }

  TopAppBar(
    modifier = modifier.testTag("portal_top_app_bar"),
    colors = TopAppBarDefaults.topAppBarColors(
      containerColor = RoyalBlue900,
      titleContentColor = Color.White,
      actionIconContentColor = Color.White,
      navigationIconContentColor = Color.White
    ),
    title = {
      if (isSearchActive) {
        Box(
          modifier = Modifier
            .fillMaxWidth()
            .height(42.dp)
            .clip(RoundedCornerShape(22.dp))
            .background(Color.White)
            .padding(horizontal = 14.dp),
          contentAlignment = Alignment.CenterStart
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
          ) {
            BasicTextField(
              value = searchQuery,
              onValueChange = onSearchQueryChanged,
              modifier = Modifier
                .weight(1f)
                .focusRequester(focusRequester)
                .testTag("search_text_input"),
              singleLine = true,
              textStyle = TextStyle(
                color = Color(0xFF0F172A),
                fontSize = 15.sp,
                fontWeight = FontWeight.Normal
              ),
              cursorBrush = SolidColor(RoyalBlue900),
              decorationBox = { innerTextField ->
                if (searchQuery.isEmpty()) {
                  Text(
                    text = "Search jobs, exams, posts…",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Slate600
                  )
                }
                innerTextField()
              }
            )

            AnimatedVisibility(
              visible = searchQuery.isNotEmpty(),
              enter = fadeIn(),
              exit = fadeOut()
            ) {
              IconButton(
                onClick = { onSearchQueryChanged("") },
                modifier = Modifier.size(28.dp).testTag("clear_search_btn")
              ) {
                Icon(
                  imageVector = Icons.Default.Close,
                  contentDescription = "Clear search",
                  tint = Slate600,
                  modifier = Modifier.size(18.dp)
                )
              }
            }
          }
        }
      } else {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Text(
            text = "Official Assam Jobs",
            style = MaterialTheme.typography.titleLarge.copy(
              fontWeight = FontWeight.Bold,
              fontSize = 19.sp
            ),
            color = Color.White
          )
        }
      }
    },
    navigationIcon = {
      if (isSearchActive) {
        IconButton(
          onClick = onToggleSearch,
          modifier = Modifier.testTag("close_search_icon_btn")
        ) {
          Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = "Exit search",
            tint = Color.White
          )
        }
      }
    },
    actions = {
      if (!isSearchActive) {
        // Theme Toggle Switch (Next to search icon)
        IconButton(
          onClick = onToggleTheme,
          modifier = Modifier.testTag("theme_toggle_btn")
        ) {
          Icon(
            imageVector = if (isDarkMode) Icons.Default.LightMode else Icons.Default.DarkMode,
            contentDescription = if (isDarkMode) "Switch to Light Mode" else "Switch to Dark Mode",
            tint = if (isDarkMode) Color(0xFFFDE047) else Color.White
          )
        }

        // Search Icon
        IconButton(
          onClick = onToggleSearch,
          modifier = Modifier.testTag("open_search_btn")
        ) {
          Icon(
            imageVector = Icons.Default.Search,
            contentDescription = "Search jobs",
            tint = Color.White
          )
        }

        // Refresh Button
        IconButton(
          onClick = onRefresh,
          modifier = Modifier.testTag("refresh_feed_btn")
        ) {
          Icon(
            imageVector = Icons.Default.Refresh,
            contentDescription = "Refresh feed",
            tint = Color.White
          )
        }
      }
    }
  )
}
