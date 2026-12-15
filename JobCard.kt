package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.model.JobPost
import com.example.ui.theme.AccentOrange
import com.example.ui.theme.AccentOrangeLight
import com.example.ui.theme.RoyalBlue100
import com.example.ui.theme.RoyalBlue800
import com.example.ui.theme.RoyalBlue900
import com.example.ui.theme.Slate500
import com.example.ui.theme.Slate600

@Composable
fun JobCard(
  job: JobPost,
  isSaved: Boolean,
  onCardClick: () -> Unit,
  onBookmarkClick: () -> Unit,
  onShareClick: () -> Unit,
  modifier: Modifier = Modifier
) {
  Card(
    modifier = modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(16.dp))
      .clickable { onCardClick() }
      .testTag("job_card_${job.id.hashCode()}"),
    shape = RoundedCornerShape(16.dp),
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
    colors = CardDefaults.cardColors(
      containerColor = MaterialTheme.colorScheme.surface
    ),
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(16.dp)
    ) {
      // Top meta row: Category badge & published date
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        // Category Badge
        Box(
          modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(
              if (job.primaryCategory.contains("Govt", ignoreCase = true) || job.primaryCategory.contains("Assam", ignoreCase = true)) {
                RoyalBlue100
              } else {
                AccentOrangeLight
              }
            )
            .padding(horizontal = 10.dp, vertical = 4.dp)
        ) {
          Text(
            text = job.primaryCategory,
            style = MaterialTheme.typography.labelSmall.copy(
              fontWeight = FontWeight.Bold,
              fontSize = 11.sp
            ),
            color = if (job.primaryCategory.contains("Govt", ignoreCase = true) || job.primaryCategory.contains("Assam", ignoreCase = true)) {
              RoyalBlue900
            } else {
              Color(0xFF9A3412)
            },
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
          )
        }

        // Published Date
        Row(
          verticalAlignment = Alignment.CenterVertically
        ) {
          Icon(
            imageVector = Icons.Default.DateRange,
            contentDescription = "Published date",
            tint = Slate500,
            modifier = Modifier.size(14.dp)
          )
          Spacer(modifier = Modifier.width(4.dp))
          Text(
            text = job.formattedDate,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
          )
        }
      }

      Spacer(modifier = Modifier.height(10.dp))

      // Content row with optional thumbnail
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.Top
      ) {
        Column(
          modifier = Modifier.weight(1f)
        ) {
          // Title
          Text(
            text = job.title,
            style = MaterialTheme.typography.titleMedium.copy(
              fontWeight = FontWeight.Bold,
              fontSize = 16.sp,
              lineHeight = 22.sp
            ),
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 3,
            overflow = TextOverflow.Ellipsis
          )

          if (job.summaryText.isNotBlank()) {
            Spacer(modifier = Modifier.height(6.dp))
            // Body text
            Text(
              text = job.summaryText,
              style = MaterialTheme.typography.bodySmall.copy(
                lineHeight = 18.sp
              ),
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              maxLines = 2,
              overflow = TextOverflow.Ellipsis
            )
          }
        }

        // Thumbnail Image
        if (!job.thumbnailUrl.isNullOrBlank()) {
          AsyncImage(
            model = job.thumbnailUrl,
            contentDescription = "Post thumbnail",
            modifier = Modifier
              .size(width = 86.dp, height = 72.dp)
              .clip(RoundedCornerShape(10.dp)),
            contentScale = ContentScale.Crop
          )
        }
      }

      Spacer(modifier = Modifier.height(14.dp))

      // Bottom action row
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        ElevatedButton(
          onClick = onCardClick,
          colors = ButtonDefaults.elevatedButtonColors(
            containerColor = RoyalBlue900,
            contentColor = Color.White
          ),
          shape = RoundedCornerShape(10.dp),
          contentPadding = ButtonDefaults.ContentPadding,
          modifier = Modifier
            .height(38.dp)
            .testTag("view_details_btn_${job.id.hashCode()}")
        ) {
          Text(
            text = "View Details",
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold)
          )
          Spacer(modifier = Modifier.width(6.dp))
          Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
            contentDescription = null,
            modifier = Modifier.size(16.dp)
          )
        }

        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
          // Bookmark Toggle
          IconButton(
            onClick = onBookmarkClick,
            modifier = Modifier.size(40.dp).testTag("bookmark_btn_${job.id.hashCode()}")
          ) {
            Icon(
              imageVector = if (isSaved) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
              contentDescription = if (isSaved) "Remove from saved" else "Save job",
              tint = if (isSaved) AccentOrange else Slate500
            )
          }

          // Share
          IconButton(
            onClick = onShareClick,
            modifier = Modifier.size(40.dp).testTag("share_btn_${job.id.hashCode()}")
          ) {
            Icon(
              imageVector = Icons.Default.Share,
              contentDescription = "Share job post",
              tint = Slate500
            )
          }
        }
      }
    }
  }
}
