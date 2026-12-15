package com.example.ui.screens

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import com.example.ui.components.JobCard
import com.example.ui.theme.RoyalBlue100
import com.example.ui.theme.RoyalBlue900
import com.example.ui.theme.Slate500
import com.example.ui.theme.Slate600

@Composable
fun SavedJobsScreen(
  savedJobs: List<JobPost>,
  onJobClick: (JobPost) -> Unit,
  onRemoveBookmark: (JobPost) -> Unit,
  onExploreClick: () -> Unit,
  modifier: Modifier = Modifier
) {
  val context = LocalContext.current

  if (savedJobs.isEmpty()) {
    // Empty state
    Box(
      modifier = modifier
        .fillMaxSize()
        .background(MaterialTheme.colorScheme.background)
        .padding(32.dp),
      contentAlignment = Alignment.Center
    ) {
      Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
      ) {
        Box(
          modifier = Modifier
            .size(96.dp)
            .clip(CircleShape)
            .background(RoyalBlue100),
          contentAlignment = Alignment.Center
        ) {
          Icon(
            imageVector = Icons.Default.BookmarkBorder,
            contentDescription = null,
            tint = RoyalBlue900,
            modifier = Modifier.size(48.dp)
          )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
          text = "No Saved Jobs Yet",
          style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
          color = MaterialTheme.colorScheme.onSurface
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
          text = "Tap the bookmark icon on any job post to save it for quick offline access.",
          style = MaterialTheme.typography.bodyMedium,
          color = Slate600,
          textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
          onClick = onExploreClick,
          colors = ButtonDefaults.buttonColors(
            containerColor = RoyalBlue900,
            contentColor = Color.White
          ),
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier.testTag("explore_jobs_button")
        ) {
          Icon(
            imageVector = Icons.Default.Explore,
            contentDescription = null,
            modifier = Modifier.size(18.dp)
          )
          Spacer(modifier = Modifier.padding(horizontal = 4.dp))
          Text("Browse Latest Jobs", fontWeight = FontWeight.SemiBold)
        }
      }
    }
  } else {
    LazyColumn(
      modifier = modifier
        .fillMaxSize()
        .background(MaterialTheme.colorScheme.background)
        .testTag("saved_jobs_list"),
      contentPadding = PaddingValues(16.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
      item {
        Text(
          text = "Saved Jobs (${savedJobs.size})",
          style = MaterialTheme.typography.titleMedium.copy(
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp
          ),
          color = RoyalBlue900,
          modifier = Modifier.padding(bottom = 4.dp)
        )
        Text(
          text = "Stored on your device for quick reference anytime.",
          style = MaterialTheme.typography.bodySmall,
          color = Slate500
        )
        Spacer(modifier = Modifier.height(8.dp))
      }

      items(savedJobs, key = { it.id }) { job ->
        JobCard(
          job = job,
          isSaved = true,
          onCardClick = { onJobClick(job) },
          onBookmarkClick = { onRemoveBookmark(job) },
          onShareClick = { shareJob(context, job) }
        )
      }
    }
  }
}

private fun shareJob(context: Context, job: JobPost) {
  val shareText = "${job.title}\n\nCheck details here: ${job.webUrl}"
  val intent = Intent(Intent.ACTION_SEND).apply {
    type = "text/plain"
    putExtra(Intent.EXTRA_SUBJECT, job.title)
    putExtra(Intent.EXTRA_TEXT, shareText)
  }
  context.startActivity(Intent.createChooser(intent, "Share Job Notification"))
}
