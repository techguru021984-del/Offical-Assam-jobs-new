package com.example.ui.screens

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.SearchOff
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.JobPost
import com.example.ui.JobUiState
import com.example.ui.components.CategoryTabs
import com.example.ui.components.JobCard
import com.example.ui.theme.AccentOrange
import com.example.ui.theme.RoyalBlue100
import com.example.ui.theme.RoyalBlue900
import com.example.ui.theme.Slate500
import com.example.ui.theme.Slate600

@Composable
fun HomeScreen(
  uiState: JobUiState,
  savedJobIds: Set<String>,
  onCategorySelected: (String) -> Unit,
  onJobClick: (JobPost) -> Unit,
  onBookmarkClick: (JobPost) -> Unit,
  onRefresh: () -> Unit,
  onClearFilters: () -> Unit,
  modifier: Modifier = Modifier
) {
  val context = LocalContext.current

  Column(
    modifier = modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background)
  ) {
    // Top Horizontal Category Filter Tabs
    CategoryTabs(
      categories = uiState.categories,
      selectedCategory = uiState.selectedCategory,
      categoryCounts = uiState.categoryCounts,
      onCategorySelected = onCategorySelected
    )

    // Active Search / Filter notification pill if filtering
    if (uiState.selectedCategory != "All" || uiState.searchQuery.isNotBlank()) {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 16.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Icon(
            imageVector = Icons.Default.FilterList,
            contentDescription = null,
            tint = AccentOrange,
            modifier = Modifier.size(16.dp)
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = buildString {
              if (uiState.selectedCategory != "All") append("Category: ${uiState.selectedCategory}")
              if (uiState.searchQuery.isNotBlank()) {
                if (isNotEmpty()) append(" • ")
                append("Search: \"${uiState.searchQuery}\"")
              }
              append(" (${uiState.filteredPosts.size})")
            },
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
            color = Slate600
          )
        }

        IconButton(
          onClick = onClearFilters,
          modifier = Modifier.size(28.dp).testTag("clear_filter_pill")
        ) {
          Icon(
            imageVector = Icons.Default.Close,
            contentDescription = "Clear filters",
            tint = Slate500,
            modifier = Modifier.size(16.dp)
          )
        }
      }
    }

    // Refreshing indicator bar
    if (uiState.isRefreshing) {
      LinearProgressIndicator(
        modifier = Modifier.fillMaxWidth().height(3.dp),
        color = AccentOrange,
        trackColor = RoyalBlue100
      )
    }

    // Main Content
    when {
      uiState.isLoading -> {
        Box(
          modifier = Modifier
            .fillMaxSize()
            .testTag("home_loading_box"),
          contentAlignment = Alignment.Center
        ) {
          Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
          ) {
            CircularProgressIndicator(
              color = RoyalBlue900,
              modifier = Modifier.size(44.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
              text = "Fetching live jobs from Official Assam Jobs…",
              style = MaterialTheme.typography.bodyMedium,
              color = Slate600
            )
          }
        }
      }

      uiState.errorMessage != null && uiState.allPosts.isEmpty() -> {
        Box(
          modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .testTag("home_error_box"),
          contentAlignment = Alignment.Center
        ) {
          Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
          ) {
            Box(
              modifier = Modifier
                .size(72.dp)
                .clip(CircleShape)
                .background(Color(0xFFFFE4E6)),
              contentAlignment = Alignment.Center
            ) {
              Icon(
                imageVector = Icons.Default.WarningAmber,
                contentDescription = null,
                tint = Color(0xFFE11D48),
                modifier = Modifier.size(36.dp)
              )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
              text = "Unable to load jobs",
              style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
              text = uiState.errorMessage,
              style = MaterialTheme.typography.bodySmall,
              color = Slate600,
              textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(20.dp))
            Button(
              onClick = onRefresh,
              colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue900),
              shape = RoundedCornerShape(10.dp)
            ) {
              Icon(
                imageVector = Icons.Default.Refresh,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
              )
              Spacer(modifier = Modifier.width(6.dp))
              Text("Retry")
            }
          }
        }
      }

      uiState.filteredPosts.isEmpty() -> {
        Box(
          modifier = Modifier
            .fillMaxSize()
            .padding(32.dp)
            .testTag("home_empty_box"),
          contentAlignment = Alignment.Center
        ) {
          Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
          ) {
            Box(
              modifier = Modifier
                .size(72.dp)
                .clip(CircleShape)
                .background(RoyalBlue100),
              contentAlignment = Alignment.Center
            ) {
              Icon(
                imageVector = Icons.Default.SearchOff,
                contentDescription = null,
                tint = RoyalBlue900,
                modifier = Modifier.size(36.dp)
              )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
              text = "No job posts found",
              style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
              text = if (uiState.searchQuery.isNotBlank()) {
                "No results matching \"${uiState.searchQuery}\" in this category."
              } else {
                "There are currently no posts listed under \"${uiState.selectedCategory}\"."
              },
              style = MaterialTheme.typography.bodySmall,
              color = Slate600,
              textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedButton(
              onClick = onClearFilters,
              shape = RoundedCornerShape(10.dp)
            ) {
              Text("Show All Jobs", color = RoyalBlue900, fontWeight = FontWeight.SemiBold)
            }
          }
        }
      }

      else -> {
        LazyColumn(
          modifier = Modifier
            .fillMaxSize()
            .testTag("jobs_feed_list"),
          contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 16.dp),
          verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
          items(uiState.filteredPosts, key = { it.id }) { job ->
            val isSaved = savedJobIds.contains(job.id)
            JobCard(
              job = job,
              isSaved = isSaved,
              onCardClick = { onJobClick(job) },
              onBookmarkClick = { onBookmarkClick(job) },
              onShareClick = { shareJob(context, job) }
            )
          }
        }
      }
    }
  }
}

private fun shareJob(context: Context, job: JobPost) {
  val shareText = "📢 *${job.title}*\n\n" +
    "📅 Date: ${job.formattedDate}\n" +
    "🔗 Read full notification:\n${job.webUrl}\n\n" +
    "_Shared via Official Assam Jobs App_"

  val intent = Intent(Intent.ACTION_SEND).apply {
    type = "text/plain"
    putExtra(Intent.EXTRA_SUBJECT, job.title)
    putExtra(Intent.EXTRA_TEXT, shareText)
  }
  context.startActivity(Intent.createChooser(intent, "Share Job Notification"))
}
