package com.example.network

import com.example.model.JobPost
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import java.net.URLEncoder
import java.util.concurrent.TimeUnit

class BloggerApiService(
  private val client: OkHttpClient = OkHttpClient.Builder()
    .connectTimeout(15, TimeUnit.SECONDS)
    .readTimeout(20, TimeUnit.SECONDS)
    .followRedirects(true)
    .build()
) {
  companion object {
    private const val BASE_URL = "https://officialassamjobs.blogspot.com"
  }

  suspend fun fetchPosts(
    category: String? = null,
    searchQuery: String? = null,
    maxResults: Int = 50
  ): Result<List<JobPost>> = withContext(Dispatchers.IO) {
    try {
      val urlBuilder = StringBuilder(BASE_URL)

      if (!category.isNullOrBlank() && category != "All") {
        val encodedCategory = URLEncoder.encode(category, "UTF-8").replace("+", "%20")
        urlBuilder.append("/feeds/posts/default/-/$encodedCategory?alt=json&max-results=$maxResults")
      } else {
        urlBuilder.append("/feeds/posts/default?alt=json&max-results=$maxResults")
      }

      if (!searchQuery.isNullOrBlank()) {
        val encodedQ = URLEncoder.encode(searchQuery.trim(), "UTF-8")
        urlBuilder.append("&q=").append(encodedQ)
      }

      val request = Request.Builder()
        .url(urlBuilder.toString())
        .header("User-Agent", "OfficialAssamJobs-Android/1.0")
        .header("Accept", "application/json")
        .build()

      val response = client.newCall(request).execute()
      if (!response.isSuccessful) {
        return@withContext Result.failure(Exception("HTTP error ${response.code}: ${response.message}"))
      }

      val bodyString = response.body?.string() ?: ""
      val parsedPosts = BloggerFeedParser.parseFeed(bodyString)
      Result.success(parsedPosts)
    } catch (e: Exception) {
      Result.failure(e)
    }
  }
}
