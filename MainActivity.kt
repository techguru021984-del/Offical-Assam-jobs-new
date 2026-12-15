package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.JobViewModel
import com.example.ui.NavTab
import com.example.ui.components.PortalBottomNavBar
import com.example.ui.components.PortalTopAppBar
import com.example.ui.screens.CategoriesScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.JobDetailScreen
import com.example.ui.screens.MenuScreen
import com.example.ui.screens.SavedJobsScreen
import com.example.ui.theme.OfficialAssamJobsTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      val viewModel: JobViewModel = viewModel()
      val uiState by viewModel.uiState.collectAsStateWithLifecycle()
      OfficialAssamJobsTheme(darkTheme = uiState.isDarkMode) {
        PortalApp(viewModel = viewModel)
      }
    }
  }
}

@Composable
fun PortalApp(
  viewModel: JobViewModel = viewModel()
) {
  val uiState by viewModel.uiState.collectAsStateWithLifecycle()
  val savedJobs by viewModel.savedJobs.collectAsStateWithLifecycle()
  val savedJobIds by viewModel.savedJobIds.collectAsStateWithLifecycle()

  // Back handling for search and tabs
  if (uiState.selectedJob == null) {
    if (uiState.isSearchActive) {
      BackHandler {
        viewModel.toggleSearchActive(false)
      }
    } else if (uiState.currentTab != NavTab.HOME) {
      BackHandler {
        viewModel.setCurrentTab(NavTab.HOME)
      }
    }
  }

  // Detail view takes full screen with its own scaffold & back handler
  val currentSelectedJob = uiState.selectedJob
  if (currentSelectedJob != null) {
    JobDetailScreen(
      job = currentSelectedJob,
      isSaved = savedJobIds.contains(currentSelectedJob.id),
      onBack = { viewModel.selectJob(null) },
      onToggleBookmark = { viewModel.toggleBookmark(currentSelectedJob) },
      isDark = uiState.isDarkMode
    )
  } else {
    Scaffold(
      modifier = Modifier.fillMaxSize(),
      topBar = {
        PortalTopAppBar(
          isSearchActive = uiState.isSearchActive,
          searchQuery = uiState.searchQuery,
          onSearchQueryChanged = { viewModel.setSearchQuery(it) },
          onToggleSearch = { viewModel.toggleSearchActive() },
          onRefresh = { viewModel.loadPosts(forceRefresh = true) },
          isDarkMode = uiState.isDarkMode,
          onToggleTheme = { viewModel.toggleTheme() }
        )
      },
      bottomBar = {
        PortalBottomNavBar(
          currentTab = uiState.currentTab,
          savedCount = savedJobs.size,
          onTabSelected = { tab -> viewModel.setCurrentTab(tab) }
        )
      }
    ) { innerPadding ->
      val contentModifier = Modifier
        .fillMaxSize()
        .padding(innerPadding)

      when (uiState.currentTab) {
        NavTab.HOME -> {
          HomeScreen(
            uiState = uiState,
            savedJobIds = savedJobIds,
            onCategorySelected = { category -> viewModel.selectCategory(category) },
            onJobClick = { job -> viewModel.selectJob(job) },
            onBookmarkClick = { job -> viewModel.toggleBookmark(job) },
            onRefresh = { viewModel.loadPosts(forceRefresh = true) },
            onClearFilters = {
              viewModel.selectCategory("All")
              viewModel.setSearchQuery("")
            },
            modifier = contentModifier
          )
        }

        NavTab.SAVED -> {
          SavedJobsScreen(
            savedJobs = savedJobs,
            onJobClick = { job -> viewModel.selectJob(job) },
            onRemoveBookmark = { job -> viewModel.removeBookmark(job.id) },
            onExploreClick = { viewModel.setCurrentTab(NavTab.HOME) },
            modifier = contentModifier
          )
        }

        NavTab.CATEGORIES -> {
          CategoriesScreen(
            categories = uiState.categories,
            categoryCounts = uiState.categoryCounts,
            onCategorySelected = { category ->
              viewModel.selectCategory(category)
              viewModel.setCurrentTab(NavTab.HOME)
            },
            modifier = contentModifier
          )
        }

        NavTab.MENU -> {
          MenuScreen(
            modifier = contentModifier
          )
        }
      }
    }
  }
}
