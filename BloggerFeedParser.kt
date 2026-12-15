package com.example.network

import com.example.model.JobPost
import org.json.JSONObject
import java.util.regex.Pattern

object BloggerFeedParser {

  private val IMG_PATTERN = Pattern.compile("<img[^>]+src=[\"']([^\"']+)[\"']", Pattern.CASE_INSENSITIVE)

  fun parseFeed(jsonString: String): List<JobPost> {
    val posts = mutableListOf<JobPost>()
    try {
      val root = JSONObject(jsonString)
      val feed = root.optJSONObject("feed") ?: return emptyList()
      val entries = feed.optJSONArray("entry") ?: return emptyList()

      for (i in 0 until entries.length()) {
        val entry = entries.optJSONObject(i) ?: continue

        // Post ID
        val rawId = entry.optJSONObject("id")?.optString("\$t") ?: "post_$i"
        // Title
        val title = entry.optJSONObject("title")?.optString("\$t") ?: "Job Notification"
        // Published ISO timestamp
        val publishedIso = entry.optJSONObject("published")?.optString("\$t") ?: ""
        val formattedDate = formatDate(publishedIso)

        // Categories / Tags
        val categoryList = mutableListOf<String>()
        val categoryArray = entry.optJSONArray("category")
        if (categoryArray != null) {
          for (c in 0 until categoryArray.length()) {
            val term = categoryArray.optJSONObject(c)?.optString("term")
            if (!term.isNullOrBlank()) {
              categoryList.add(term.trim())
            }
          }
        }

        // Web Link (alternate)
        var webUrl = "https://officialassamjobs.blogspot.com/"
        val linkArray = entry.optJSONArray("link")
        if (linkArray != null) {
          for (l in 0 until linkArray.length()) {
            val linkObj = linkArray.optJSONObject(l) ?: continue
            if (linkObj.optString("rel") == "alternate") {
              val href = linkObj.optString("href")
              if (href.isNotBlank()) {
                webUrl = href
                break
              }
            }
          }
        }

        // Content HTML
        val contentHtml = entry.optJSONObject("content")?.optString("\$t") ?: ""

        // Thumbnail extraction:
        // 1. media$thumbnail
        // 2. First <img> inside contentHtml
        var thumbnail: String? = null
        val mediaThumb = entry.optJSONObject("media\$thumbnail")?.optString("url")
        if (!mediaThumb.isNullOrBlank()) {
          thumbnail = upgradeThumbnailResolution(mediaThumb)
        } else if (contentHtml.isNotBlank()) {
          val matcher = IMG_PATTERN.matcher(contentHtml)
          if (matcher.find()) {
            thumbnail = matcher.group(1)
          }
        }

        val summary = generateSummary(contentHtml)

        posts.add(
          JobPost(
            id = rawId,
            title = title,
            publishedIso = publishedIso,
            formattedDate = formattedDate,
            categories = categoryList,
            thumbnailUrl = thumbnail,
            webUrl = webUrl,
            contentHtml = contentHtml,
            summaryText = summary
          )
        )
      }
    } catch (e: Exception) {
      e.printStackTrace()
    }
    return posts
  }

  private fun upgradeThumbnailResolution(url: String): String {
    // Blogger default thumbnail is s72-c or w72-h72; upgrade to w640-h360 or s1600
    return url.replace("/s72-c/", "/w640-h360/")
      .replace("/w72-h72/", "/w640-h360/")
      .replace("/s72/", "/w640-h360/")
  }

  private fun formatDate(iso: String): String {
    if (iso.isBlank()) return "Recent"
    return try {
      val datePart = iso.substringBefore("T")
      val parts = datePart.split("-")
      if (parts.size == 3) {
        val year = parts[0]
        val month = when (parts[1]) {
          "01" -> "Jan"
          "02" -> "Feb"
          "03" -> "Mar"
          "04" -> "Apr"
          "05" -> "May"
          "06" -> "Jun"
          "07" -> "Jul"
          "08" -> "Aug"
          "09" -> "Sep"
          "10" -> "Oct"
          "11" -> "Nov"
          "12" -> "Dec"
          else -> parts[1]
        }
        val day = parts[2].trimStart('0')
        "$day $month $year"
      } else {
        datePart
      }
    } catch (_: Exception) {
      "Recent"
    }
  }

  private fun generateSummary(html: String, maxLength: Int = 160): String {
    if (html.isBlank()) return "Tap to view full eligibility details and application instructions."
    return try {
      val clean = html
        .replace(Regex("<style[^>]*>.*?</style>", RegexOption.DOT_MATCHES_ALL), "")
        .replace(Regex("<script[^>]*>.*?</script>", RegexOption.DOT_MATCHES_ALL), "")
        .replace(Regex("<[^>]+>"), " ")
        .replace("&nbsp;", " ")
        .replace("&amp;", "&")
        .replace("&lt;", "<")
        .replace("&gt;", ">")
        .replace("&quot;", "\"")
        .replace("&#39;", "'")
        .replace(Regex("\\s+"), " ")
        .trim()
      if (clean.length > maxLength) clean.take(maxLength).trimEnd() + "…" else clean
    } catch (_: Exception) {
      "Tap to view full details."
    }
  }
}
