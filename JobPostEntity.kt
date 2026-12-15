package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.model.JobPost

@Entity(tableName = "saved_jobs")
data class JobPostEntity(
  @PrimaryKey val id: String,
  val title: String,
  val publishedIso: String,
  val formattedDate: String,
  val categoriesCsv: String,
  val thumbnailUrl: String?,
  val webUrl: String,
  val contentHtml: String,
  val summaryText: String,
  val savedAt: Long = System.currentTimeMillis()
) {
  fun toDomain(): JobPost {
    val cats = if (categoriesCsv.isBlank()) emptyList() else categoriesCsv.split("|||")
    return JobPost(
      id = id,
      title = title,
      publishedIso = publishedIso,
      formattedDate = formattedDate,
      categories = cats,
      thumbnailUrl = thumbnailUrl,
      webUrl = webUrl,
      contentHtml = contentHtml,
      summaryText = summaryText,
      isBookmarked = true
    )
  }

  companion object {
    fun fromDomain(job: JobPost): JobPostEntity {
      return JobPostEntity(
        id = job.id,
        title = job.title,
        publishedIso = job.publishedIso,
        formattedDate = job.formattedDate,
        categoriesCsv = job.categories.joinToString("|||"),
        thumbnailUrl = job.thumbnailUrl,
        webUrl = job.webUrl,
        contentHtml = job.contentHtml,
        summaryText = job.summaryText
      )
    }
  }
}
