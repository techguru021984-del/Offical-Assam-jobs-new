package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.CorporateFare
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Domain
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.AccentOrange
import com.example.ui.theme.AccentOrangeLight
import com.example.ui.theme.RoyalBlue100
import com.example.ui.theme.RoyalBlue900
import com.example.ui.theme.Slate500
import com.example.ui.theme.Slate600

@Composable
fun CategoriesScreen(
  categories: List<String>,
  categoryCounts: Map<String, Int>,
  onCategorySelected: (String) -> Unit,
  modifier: Modifier = Modifier
) {
  LazyVerticalGrid(
    columns = GridCells.Fixed(2),
    modifier = modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background)
      .testTag("categories_grid"),
    contentPadding = PaddingValues(16.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp),
    horizontalArrangement = Arrangement.spacedBy(12.dp)
  ) {
    item(span = { GridItemSpan(2) }) {
      Column(modifier = Modifier.padding(bottom = 8.dp)) {
        Text(
          text = "Explore Job Sectors",
          style = MaterialTheme.typography.titleLarge.copy(
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp
          ),
          color = RoyalBlue900
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
          text = "Select a department or exam category to view matching notifications.",
          style = MaterialTheme.typography.bodySmall,
          color = Slate500
        )
      }
    }

    items(categories, key = { it }) { category ->
      val count = categoryCounts[category] ?: 0
      val icon = getCategoryIcon(category)
      val isAssam = category.contains("Assam", ignoreCase = true) || category.contains("ASSEB", ignoreCase = true)

      Card(
        modifier = Modifier
          .fillMaxWidth()
          .clip(RoundedCornerShape(16.dp))
          .clickable { onCategorySelected(category) }
          .testTag("category_card_$category"),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
      ) {
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .padding(14.dp)
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Box(
              modifier = Modifier
                .size(42.dp)
                .clip(CircleShape)
                .background(if (isAssam) RoyalBlue100 else AccentOrangeLight),
              contentAlignment = Alignment.Center
            ) {
              Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (isAssam) RoyalBlue900 else AccentOrange,
                modifier = Modifier.size(22.dp)
              )
            }

            if (count > 0) {
              Box(
                modifier = Modifier
                  .clip(RoundedCornerShape(10.dp))
                  .background(if (isAssam) RoyalBlue100 else AccentOrangeLight)
                  .padding(horizontal = 8.dp, vertical = 2.dp)
              ) {
                Text(
                  text = "$count",
                  style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                  color = if (isAssam) RoyalBlue900 else Color(0xFF9A3412)
                )
              }
            }
          }

          Spacer(modifier = Modifier.height(12.dp))

          Text(
            text = category,
            style = MaterialTheme.typography.titleSmall.copy(
              fontWeight = FontWeight.Bold,
              lineHeight = 18.sp
            ),
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 2
          )

          Spacer(modifier = Modifier.height(8.dp))

          Row(
            verticalAlignment = Alignment.CenterVertically
          ) {
            Text(
              text = "View Jobs",
              style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
              color = Slate600
            )
            Spacer(modifier = Modifier.padding(horizontal = 2.dp))
            Icon(
              imageVector = Icons.AutoMirrored.Filled.ArrowForward,
              contentDescription = null,
              tint = Slate600,
              modifier = Modifier.size(12.dp)
            )
          }
        }
      }
    }
  }
}

private fun getCategoryIcon(category: String): ImageVector {
  return when {
    category.contains("Assam", ignoreCase = true) -> Icons.Default.AccountBalance
    category.contains("Central", ignoreCase = true) -> Icons.Default.Domain
    category.contains("Bank", ignoreCase = true) -> Icons.Default.CorporateFare
    category.contains("UPSC", ignoreCase = true) -> Icons.Default.Star
    category.contains("Addmission", ignoreCase = true) || category.contains("Admission", ignoreCase = true) -> Icons.Default.School
    category.contains("Exam", ignoreCase = true) -> Icons.Default.Assignment
    category.contains("ASSEB", ignoreCase = true) -> Icons.Default.Work
    category.equals("All", ignoreCase = true) -> Icons.Default.Description
    else -> Icons.Default.Work
  }
}
