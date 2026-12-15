package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppDatabase
import com.example.data.repository.JobRepository
import com.example.model.CategoryConstants
import com.example.model.JobPost
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import android.content.Context
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class NavTab {
  HOME,
  SAVED,
  CATEGORIES,
  MENU
}

data class JobUiState(
  val allPosts: List<JobPost> = emptyList(),
  val filteredPosts: List<JobPost> = emptyList(),
  val isLoading: Boolean = false,
  val isRefreshing: Boolean = false,
  val errorMessage: String? = null,
  val selectedCategory: String = "All",
  val searchQuery: String = "",
  val isSearchActive: Boolean = false,
  val selectedJob: JobPost? = null,
  val currentTab: NavTab = NavTab.HOME,
  val categories: List<String> = CategoryConstants.DEFAULT_TABS,
  val categoryCounts: Map<String, Int> = emptyMap(),
  val isDarkMode: Boolean = false
)

class JobViewModel(application: Application) : AndroidViewModel(application) {

  private val repository: JobRepository
  private val prefs = application.getSharedPreferences("assam_jobs_theme_prefs", Context.MODE_PRIVATE)

  private val _uiState = MutableStateFlow(
    JobUiState(
      isLoading = true,
      isDarkMode = prefs.getBoolean("is_dark_mode", false)
    )
  )
  val uiState: StateFlow<JobUiState> = _uiState.asStateFlow()

  val savedJobs: StateFlow<List<JobPost>>
  val savedJobIds: StateFlow<Set<String>>

  init {
    val database = AppDatabase.getDatabase(application)
    repository = JobRepository(jobDao = database.jobDao())

    savedJobs = repository.savedJobs
      .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    savedJobIds = repository.savedJobIds
      .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet())

    loadPosts(forceRefresh = true)
  }

  fun toggleTheme() {
    _uiState.update { current ->
      val newMode = !current.isDarkMode
      prefs.edit().putBoolean("is_dark_mode", newMode).apply()
      current.copy(isDarkMode = newMode)
    }
  }

  fun loadPosts(forceRefresh: Boolean = false) {
    viewModelScope.launch {
      _uiState.update {
        if (forceRefresh && it.allPosts.isNotEmpty()) {
          it.copy(isRefreshing = true, errorMessage = null)
        } else {
          it.copy(isLoading = it.allPosts.isEmpty(), isRefreshing = false, errorMessage = null)
        }
      }

      val result = repository.fetchPosts(forceRefresh = forceRefresh)
      result.onSuccess { posts ->
        // Discover any additional categories from posts
        val discoveredCategories = linkedSetOf<String>()
        discoveredCategories.addAll(CategoryConstants.DEFAULT_TABS)
        posts.flatMap { it.categories }.forEach { cat ->
          if (cat.isNotBlank()) discoveredCategories.add(cat)
        }

        // Calculate counts
        val counts = mutableMapOf<String, Int>()
        counts["All"] = posts.size
        for (cat in discoveredCategories) {
          if (cat != "All") {
            counts[cat] = posts.count { post ->
              post.categories.any { it.equals(cat, ignoreCase = true) }
            }
          }
        }

        _uiState.update { current ->
          val updated = current.copy(
            allPosts = posts,
            isLoading = false,
            isRefreshing = false,
            errorMessage = null,
            categories = discoveredCategories.toList(),
            categoryCounts = counts
          )
          updated.copy(filteredPosts = computeFiltered(posts, current.selectedCategory, current.searchQuery))
        }
      }.onFailure { error ->
        _uiState.update { current ->
          current.copy(
            isLoading = false,
            isRefreshing = false,
            errorMessage = if (current.allPosts.isEmpty()) {
              error.localizedMessage ?: "Failed to load jobs. Please check your connection."
            } else null
          )
        }
      }
    }
  }

  fun selectCategory(category: String) {
    _uiState.update { current ->
      val updated = current.copy(selectedCategory = category)
      updated.copy(filteredPosts = computeFiltered(current.allPosts, category, current.searchQuery))
    }
  }

  fun setSearchQuery(query: String) {
    _uiState.update { current ->
      val updated = current.copy(searchQuery = query)
      updated.copy(filteredPosts = computeFiltered(current.allPosts, current.selectedCategory, query))
    }
  }

  fun toggleSearchActive(active: Boolean? = null) {
    _uiState.update { current ->
      val newActive = active ?: !current.isSearchActive
      if (!newActive) {
        val updated = current.copy(isSearchActive = false, searchQuery = "")
        updated.copy(filteredPosts = computeFiltered(current.allPosts, current.selectedCategory, ""))
      } else {
        current.copy(isSearchActive = true)
      }
    }
  }

  fun selectJob(job: JobPost?) {
    _uiState.update { it.copy(selectedJob = job) }
  }

  fun setCurrentTab(tab: NavTab) {
    _uiState.update {
      it.copy(
        currentTab = tab,
        // Close detail view when switching main tabs if open
        selectedJob = null
      )
    }
  }

  fun toggleBookmark(job: JobPost) {
    viewModelScope.launch {
      repository.toggleBookmark(job)
    }
  }

  fun removeBookmark(jobId: String) {
    viewModelScope.launch {
      repository.removeBookmark(jobId)
    }
  }

  private fun computeFiltered(
    allPosts: List<JobPost>,
    category: String,
    query: String
  ): List<JobPost> {
    return allPosts.filter { post ->
      val matchesCategory = if (category == "All") {
        true
      } else {
        post.categories.any { it.equals(category, ignoreCase = true) }
      }

      val matchesQuery = if (query.isBlank()) {
        true
      } else {
        post.title.contains(query, ignoreCase = true) ||
          post.summaryText.contains(query, ignoreCase = true) ||
          post.categories.any { it.contains(query, ignoreCase = true) }
      }

      matchesCategory && matchesQuery
    }
  }
}
