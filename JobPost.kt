package com.example.model

data class JobPost(
  val id: String,
  val title: String,
  val publishedIso: String,
  val formattedDate: String,
  val categories: List<String>,
  val thumbnailUrl: String?,
  val webUrl: String,
  val contentHtml: String,
  val summaryText: String,
  val isBookmarked: Boolean = false
) {
  val primaryCategory: String
    get() = categories.firstOrNull { it.isNotBlank() } ?: "Recruitment"
}

object CategoryConstants {
  val DEFAULT_TABS = listOf(
    "All",
    "Assam Govt Jobs",
    "Central Govt Jobs",
    "Bank & SSC Jobs",
    "Banking",
    "UPSC",
    "Addmission",
    "Examination",
    "ASSEB"
  )
}
