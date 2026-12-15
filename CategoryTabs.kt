package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.AccentOrange
import com.example.ui.theme.RoyalBlue900
import com.example.ui.theme.Slate200
import com.example.ui.theme.Slate700

@Composable
fun CategoryTabs(
  categories: List<String>,
  selectedCategory: String,
  categoryCounts: Map<String, Int>,
  onCategorySelected: (String) -> Unit,
  modifier: Modifier = Modifier
) {
  LazyRow(
    modifier = modifier
      .fillMaxWidth()
      .testTag("category_tabs_row"),
    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalAlignment = Alignment.CenterVertically
  ) {
    items(categories, key = { it }) { category ->
      val isSelected = category.equals(selectedCategory, ignoreCase = true)
      val count = categoryCounts[category]

      Box(
        modifier = Modifier
          .clip(RoundedCornerShape(20.dp))
          .then(
            if (!isSelected) {
              Modifier.border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(20.dp))
            } else {
              Modifier
            }
          )
          .background(
            if (isSelected) RoyalBlue900 else MaterialTheme.colorScheme.surface
          )
          .clickable { onCategorySelected(category) }
          .padding(horizontal = 14.dp, vertical = 8.dp)
          .testTag("category_tab_$category")
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.Center
        ) {
          Text(
            text = category,
            style = MaterialTheme.typography.bodyMedium.copy(
              fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
              fontSize = 13.sp
            ),
            color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface
          )

          if (count != null && count > 0) {
            Spacer(modifier = Modifier.width(6.dp))
            Box(
              modifier = Modifier
                .clip(RoundedCornerShape(10.dp))
                .background(
                  if (isSelected) AccentOrange else Slate200
                )
                .padding(horizontal = 6.dp, vertical = 2.dp)
            ) {
              Text(
                text = count.toString(),
                style = MaterialTheme.typography.labelSmall.copy(
                  fontSize = 10.sp,
                  fontWeight = FontWeight.Bold
                ),
                color = if (isSelected) Color.White else Slate700
              )
            }
          }
        }
      }
    }
  }
}
