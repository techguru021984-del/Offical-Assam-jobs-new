package com.example.data.repository

import com.example.data.local.JobDao
import com.example.data.local.JobPostEntity
import com.example.model.JobPost
import com.example.network.BloggerApiService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class JobRepository(
  private val apiService: BloggerApiService = BloggerApiService(),
  private val jobDao: JobDao
) {
  // In-memory cache of all loaded posts
  private var cachedPosts: List<JobPost> = emptyList()

  val savedJobs: Flow<List<JobPost>> = jobDao.getAllSavedJobs().map { entities ->
    entities.map { it.toDomain() }
  }

  val savedJobIds: Flow<Set<String>> = jobDao.getAllSavedJobIds().map { list ->
    list.toSet()
  }

  suspend fun fetchPosts(
    category: String? = null,
    searchQuery: String? = null,
    forceRefresh: Boolean = false
  ): Result<List<JobPost>> {
    // If not forcing refresh and we have cached posts and no special network query, we can return cache
    val result = apiService.fetchPosts(category = category, searchQuery = searchQuery)
    return result.onSuccess { posts ->
      if (category.isNullOrBlank() && searchQuery.isNullOrBlank()) {
        cachedPosts = posts
      }
    }
  }

  fun getCachedPosts(): List<JobPost> = cachedPosts

  suspend fun toggleBookmark(job: JobPost): Boolean {
    val isSaved = jobDao.isJobSaved(job.id)
    if (isSaved) {
      jobDao.deleteJobById(job.id)
      return false
    } else {
      jobDao.insertJob(JobPostEntity.fromDomain(job))
      return true
    }
  }

  suspend fun removeBookmark(jobId: String) {
    jobDao.deleteJobById(jobId)
  }

  suspend fun isJobSaved(jobId: String): Boolean {
    return jobDao.isJobSaved(jobId)
  }
}
