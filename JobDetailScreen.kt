package com.example.ui.screens

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.OpenInBrowser
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import coil.compose.AsyncImage
import com.example.model.JobPost
import com.example.ui.theme.AccentOrange
import com.example.ui.theme.AccentOrangeLight
import com.example.ui.theme.RoyalBlue100
import com.example.ui.theme.RoyalBlue900
import com.example.ui.theme.Slate500
import com.example.ui.theme.Slate600
import com.example.ui.theme.SuccessGreen

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun JobDetailScreen(
  job: JobPost,
  isSaved: Boolean,
  onBack: () -> Unit,
  onToggleBookmark: () -> Unit,
  isDark: Boolean = false,
  modifier: Modifier = Modifier
) {
  BackHandler { onBack() }
  val context = LocalContext.current

  Scaffold(
    topBar = {
      TopAppBar(
        title = {
          Text(
            text = "Job Details",
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = Color.White
          )
        },
        navigationIcon = {
          IconButton(
            onClick = onBack,
            modifier = Modifier.testTag("detail_back_button")
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Filled.ArrowBack,
              contentDescription = "Back to list",
              tint = Color.White
            )
          }
        },
        actions = {
          // Bookmark Action
          IconButton(
            onClick = {
              onToggleBookmark()
              val msg = if (isSaved) "Removed from Saved Jobs" else "Saved to Bookmarks"
              Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
            },
            modifier = Modifier.testTag("detail_bookmark_button")
          ) {
            Icon(
              imageVector = if (isSaved) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
              contentDescription = if (isSaved) "Bookmarked" else "Bookmark",
              tint = if (isSaved) AccentOrange else Color.White
            )
          }

          // Share Action
          IconButton(
            onClick = { shareJobDetails(context, job) },
            modifier = Modifier.testTag("detail_share_button")
          ) {
            Icon(
              imageVector = Icons.Default.Share,
              contentDescription = "Share",
              tint = Color.White
            )
          }
        },
        colors = TopAppBarDefaults.topAppBarColors(
          containerColor = RoyalBlue900
        )
      )
    },
    modifier = modifier.fillMaxSize()
  ) { innerPadding ->
    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(innerPadding)
        .verticalScroll(rememberScrollState())
        .background(MaterialTheme.colorScheme.background)
    ) {
      // Main Content Header Card
      Card(
        modifier = Modifier
          .fillMaxWidth()
          .padding(16.dp),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
      ) {
        Column(modifier = Modifier.padding(16.dp)) {
          // Category tags flow
          FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier.fillMaxWidth()
          ) {
            job.categories.forEach { category ->
              Box(
                modifier = Modifier
                  .clip(RoundedCornerShape(8.dp))
                  .background(
                    if (category.contains("Govt", ignoreCase = true) || category.contains("Assam", ignoreCase = true)) {
                      RoyalBlue100
                    } else {
                      AccentOrangeLight
                    }
                  )
                  .padding(horizontal = 10.dp, vertical = 4.dp)
              ) {
                Text(
                  text = category,
                  style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                  color = if (category.contains("Govt", ignoreCase = true) || category.contains("Assam", ignoreCase = true)) {
                    RoyalBlue900
                  } else {
                    Color(0xFF9A3412)
                  }
                )
              }
            }
          }

          Spacer(modifier = Modifier.height(10.dp))

          // Post Title
          Text(
            text = job.title,
            style = MaterialTheme.typography.titleLarge.copy(
              fontWeight = FontWeight.Bold,
              fontSize = 20.sp,
              lineHeight = 26.sp
            ),
            color = MaterialTheme.colorScheme.onSurface
          )

          Spacer(modifier = Modifier.height(10.dp))

          // Published Date
          Row(
            verticalAlignment = Alignment.CenterVertically
          ) {
            Icon(
              imageVector = Icons.Default.DateRange,
              contentDescription = null,
              tint = Slate500,
              modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = "Published: ${job.formattedDate}",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant
            )
          }

          Spacer(modifier = Modifier.height(16.dp))
          HorizontalDivider(color = MaterialTheme.colorScheme.outline)
          Spacer(modifier = Modifier.height(16.dp))

          // Action Buttons: Share on WhatsApp & Open Live Website
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
          ) {
            // WhatsApp Button (#16A34A with white text)
            Button(
              onClick = { shareOnWhatsApp(context, job) },
              colors = ButtonDefaults.buttonColors(
                containerColor = SuccessGreen,
                contentColor = Color.White
              ),
              shape = RoundedCornerShape(10.dp),
              modifier = Modifier
                .weight(1f)
                .height(44.dp)
                .testTag("share_whatsapp_button")
            ) {
              Icon(
                imageVector = Icons.Default.Share,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
              )
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = "WhatsApp",
                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold)
              )
            }

            // Open Live Website Button (Vibrant Orange #F97316 with bold white text)
            Button(
              onClick = { openInBrowser(context, job.webUrl) },
              colors = ButtonDefaults.buttonColors(
                containerColor = AccentOrange,
                contentColor = Color.White
              ),
              shape = RoundedCornerShape(10.dp),
              modifier = Modifier
                .weight(1f)
                .height(44.dp)
                .testTag("open_browser_button")
            ) {
              Icon(
                imageVector = Icons.Default.OpenInBrowser,
                contentDescription = null,
                modifier = Modifier.size(18.dp),
                tint = Color.White
              )
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = "Live Post",
                style = MaterialTheme.typography.labelLarge.copy(
                  fontWeight = FontWeight.Bold,
                  fontSize = 14.sp
                ),
                color = Color.White
              )
            }
          }
        }
      }

      // Full HTML Reader View Card
      Card(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
      ) {
        Column(modifier = Modifier.padding(16.dp)) {
          Text(
            text = "Job Notification & Eligibility",
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = if (isDark) Color(0xFF93C5FD) else RoyalBlue900
          )
          Spacer(modifier = Modifier.height(8.dp))
          HorizontalDivider(color = MaterialTheme.colorScheme.outline)
          Spacer(modifier = Modifier.height(8.dp))

          // Styled HTML WebView with horizontal scrolling table support
          AndroidView(
            factory = { ctx ->
              WebView(ctx).apply {
                settings.apply {
                  javaScriptEnabled = false
                  domStorageEnabled = false
                  loadsImagesAutomatically = true
                  defaultTextEncodingName = "utf-8"
                }
                webViewClient = object : WebViewClient() {
                  override fun shouldOverrideUrlLoading(view: WebView?, request: WebResourceRequest?): Boolean {
                    val url = request?.url?.toString() ?: return false
                    openInBrowser(context, url)
                    return true
                  }
                }
              }
            },
            update = { webView ->
              val styledHtml = buildStyledHtml(job.contentHtml, isDark)
              webView.loadDataWithBaseURL(
                "https://officialassamjobs.blogspot.com",
                styledHtml,
                "text/html",
                "utf-8",
                null
              )
            },
            modifier = Modifier
              .fillMaxWidth()
              .testTag("job_detail_webview")
          )
        }
      }

      Spacer(modifier = Modifier.height(24.dp))
    }
  }
}

private fun buildStyledHtml(rawHtml: String, isDark: Boolean): String {
  val bgColor = if (isDark) "#1E293B" else "#FAF9F6"
  val textColor = if (isDark) "#CBD5E1" else "#334155"
  val headerColor = if (isDark) "#93C5FD" else "#1E3A8A"
  val tableHeaderBg = if (isDark) "#334155" else "#EFF6FF"
  val borderColor = if (isDark) "#475569" else "#E2E8F0"
  val linkColor = if (isDark) "#FB923C" else "#EA580C"

  return """
    <!DOCTYPE html>
    <html>
    <head>
      <meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no" />
      <style>
        body {
          font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, Helvetica, Arial, sans-serif;
          background-color: $bgColor;
          color: $textColor;
          margin: 0;
          padding: 4px;
          line-height: 1.6;
          font-size: 15px;
          word-wrap: break-word;
        }
        h1, h2, h3, h4 {
          color: $headerColor;
          margin-top: 18px;
          margin-bottom: 8px;
          font-weight: 700;
        }
        h2 {
          font-size: 18px;
          border-bottom: 2px solid $headerColor;
          padding-bottom: 4px;
        }
        p {
          margin-bottom: 12px;
        }
        ul, ol {
          padding-left: 20px;
          margin-bottom: 12px;
        }
        li {
          margin-bottom: 6px;
        }
        /* Mobile responsive horizontally scrollable tables */
        .table-wrapper {
          width: 100%;
          overflow-x: auto;
          -webkit-overflow-scrolling: touch;
          margin: 14px 0;
        }
        table {
          width: 100%;
          min-width: 320px;
          border-collapse: collapse;
          border: 1px solid $borderColor;
          border-radius: 8px;
          overflow: hidden;
        }
        th, td {
          border: 1px solid $borderColor;
          padding: 8px 12px;
          text-align: left;
          font-size: 14px;
        }
        th {
          background-color: $tableHeaderBg;
          color: $headerColor;
          font-weight: 600;
        }
        a {
          color: $linkColor;
          font-weight: bold;
          text-decoration: underline;
        }
        img {
          max-width: 100% !important;
          height: auto !important;
          border-radius: 8px;
          display: block;
          margin: 12px auto !important;
          box-sizing: border-box !important;
          object-fit: contain;
        }
        .separator {
          text-align: center;
          margin: 10px 0;
          max-width: 100% !important;
          overflow: hidden;
        }
        .separator a, .separator img {
          max-width: 100% !important;
          height: auto !important;
        }
        div, p, iframe, video {
          max-width: 100% !important;
          box-sizing: border-box !important;
        }
      </style>
      <script>
        document.addEventListener('DOMContentLoaded', function() {
          // Horizontally scrollable tables
          const tables = document.querySelectorAll('table');
          tables.forEach(table => {
            if (!table.parentElement.classList.contains('table-wrapper')) {
              const wrapper = document.createElement('div');
              wrapper.className = 'table-wrapper';
              table.parentNode.insertBefore(wrapper, table);
              wrapper.appendChild(table);
            }
          });

          // Enforce 100% responsive images and clean blogger inline styles
          const imgs = document.querySelectorAll('img');
          imgs.forEach(img => {
            img.removeAttribute('width');
            img.removeAttribute('height');
            img.style.maxWidth = '100%';
            img.style.height = 'auto';
            img.style.marginLeft = 'auto';
            img.style.marginRight = 'auto';
          });
        });
      </script>
    </head>
    <body>
      $rawHtml
    </body>
    </html>
  """.trimIndent()
}

private fun shareOnWhatsApp(context: Context, job: JobPost) {
  val shareText = "📢 *${job.title}*\n\n" +
    "📅 Date: ${job.formattedDate}\n" +
    "🏷️ Category: ${job.primaryCategory}\n\n" +
    "ℹ️ ${job.summaryText}\n\n" +
    "🔗 Read full official notification & apply here:\n${job.webUrl}\n\n" +
    "_Shared via Official Assam Jobs App_"

  val intent = Intent(Intent.ACTION_SEND).apply {
    type = "text/plain"
    putExtra(Intent.EXTRA_TEXT, shareText)
    setPackage("com.whatsapp")
  }

  try {
    context.startActivity(intent)
  } catch (_: Exception) {
    // If WhatsApp is not installed, open default system share sheet
    val chooser = Intent.createChooser(
      Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_SUBJECT, job.title)
        putExtra(Intent.EXTRA_TEXT, shareText)
      },
      "Share via"
    )
    context.startActivity(chooser)
  }
}

private fun shareJobDetails(context: Context, job: JobPost) {
  val shareText = "${job.title}\n\nPublished: ${job.formattedDate}\n\nApply and read notification:\n${job.webUrl}"
  val intent = Intent(Intent.ACTION_SEND).apply {
    type = "text/plain"
    putExtra(Intent.EXTRA_SUBJECT, job.title)
    putExtra(Intent.EXTRA_TEXT, shareText)
  }
  context.startActivity(Intent.createChooser(intent, "Share Job Notification"))
}

private fun openInBrowser(context: Context, url: String) {
  try {
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
    context.startActivity(intent)
  } catch (e: Exception) {
    Toast.makeText(context, "Could not open link", Toast.LENGTH_SHORT).show()
  }
}
