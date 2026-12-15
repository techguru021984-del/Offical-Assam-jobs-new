package com.example.ui.screens

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Policy
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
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

private enum class MenuDialog {
  NONE,
  ABOUT,
  DISCLAIMER,
  PRIVACY
}

@Composable
fun MenuScreen(
  modifier: Modifier = Modifier
) {
  val context = LocalContext.current
  var activeDialog by remember { mutableStateOf(MenuDialog.NONE) }

  Column(
    modifier = modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background)
      .verticalScroll(rememberScrollState())
      .padding(16.dp)
      .testTag("menu_screen"),
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    // App Branding Card
    Card(
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(20.dp),
      colors = CardDefaults.cardColors(containerColor = RoyalBlue900),
      elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
      ) {
        Box(
          modifier = Modifier
            .size(64.dp)
            .clip(CircleShape)
            .background(AccentOrange),
          contentAlignment = Alignment.Center
        ) {
          Icon(
            imageVector = Icons.Default.VerifiedUser,
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(36.dp)
          )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
          text = "Official Assam Jobs",
          style = MaterialTheme.typography.titleLarge.copy(
            fontWeight = FontWeight.Bold,
            color = Color.White,
            fontSize = 20.sp
          )
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
          text = "Your Trusted Government Job & Exam Updates Portal",
          style = MaterialTheme.typography.bodySmall.copy(
            color = RoyalBlue100
          )
        )

        Spacer(modifier = Modifier.height(8.dp))

        Box(
          modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0x33FFFFFF))
            .padding(horizontal = 10.dp, vertical = 4.dp)
        ) {
          Text(
            text = "Version 1.0 • Live Feed Active",
            style = MaterialTheme.typography.labelSmall.copy(color = Color.White)
          )
        }
      }
    }

    // Portal Actions Card
    Card(
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(16.dp),
      border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
      colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
      elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
      Column(modifier = Modifier.padding(vertical = 8.dp)) {
        MenuItemRow(
          title = "Open Live Website",
          subtitle = "officialassamjobs.blogspot.com",
          icon = Icons.Default.Language,
          iconBg = RoyalBlue100,
          iconTint = RoyalBlue900,
          onClick = {
            openUrl(context, "https://officialassamjobs.blogspot.com/")
          },
          testTag = "menu_open_website"
        )

        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), color = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))

        MenuItemRow(
          title = "About Us",
          subtitle = "Mission and portal information",
          icon = Icons.Default.Info,
          iconBg = RoyalBlue100,
          iconTint = RoyalBlue900,
          onClick = { activeDialog = MenuDialog.ABOUT },
          testTag = "menu_about_us"
        )

        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), color = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))

        MenuItemRow(
          title = "Disclaimer",
          subtitle = "Important notice regarding recruitment alerts",
          icon = Icons.Default.WarningAmber,
          iconBg = AccentOrangeLight,
          iconTint = AccentOrange,
          onClick = { activeDialog = MenuDialog.DISCLAIMER },
          testTag = "menu_disclaimer"
        )

        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), color = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))

        MenuItemRow(
          title = "Privacy Policy",
          subtitle = "Data security and usage terms",
          icon = Icons.Default.Policy,
          iconBg = RoyalBlue100,
          iconTint = RoyalBlue900,
          onClick = { activeDialog = MenuDialog.PRIVACY },
          testTag = "menu_privacy_policy"
        )

        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), color = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))

        MenuItemRow(
          title = "Share App",
          subtitle = "Help job seekers in Assam and Northeast India",
          icon = Icons.Default.Share,
          iconBg = AccentOrangeLight,
          iconTint = AccentOrange,
          onClick = {
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
              type = "text/plain"
              putExtra(Intent.EXTRA_SUBJECT, "Official Assam Jobs")
              putExtra(
                Intent.EXTRA_TEXT,
                "Check out Official Assam Jobs for the latest government notifications, exam updates, and admit cards: https://officialassamjobs.blogspot.com/"
              )
            }
            context.startActivity(Intent.createChooser(shareIntent, "Share Official Assam Jobs"))
          },
          testTag = "menu_share_app"
        )
      }
    }
  }

  // Dialogs
  when (activeDialog) {
    MenuDialog.ABOUT -> {
      AlertDialog(
        onDismissRequest = { activeDialog = MenuDialog.NONE },
        title = {
          Text(text = "About Official Assam Jobs", fontWeight = FontWeight.Bold)
        },
        text = {
          Text(
            text = "Official Assam Jobs is dedicated to empowering candidates in Assam and Northeast India with instant, accurate, and structured notifications about state government vacancies, central recruitments, bank & SSC jobs, UPSC exams, and admit cards.\n\nAll posts are synced directly in real time from our official publication feed at officialassamjobs.blogspot.com.",
            lineHeight = 20.sp,
            color = Slate600
          )
        },
        confirmButton = {
          TextButton(onClick = { activeDialog = MenuDialog.NONE }) {
            Text("Close", fontWeight = FontWeight.Bold, color = RoyalBlue900)
          }
        }
      )
    }

    MenuDialog.DISCLAIMER -> {
      AlertDialog(
        onDismissRequest = { activeDialog = MenuDialog.NONE },
        title = {
          Text(text = "Important Disclaimer", fontWeight = FontWeight.Bold)
        },
        text = {
          Text(
            text = "Official Assam Jobs is an informational career news portal. We are NOT an official government website and are NOT affiliated with, authorized, or endorsed by the Government of Assam, Government of India, or any recruitment commission.\n\nAll recruitment advertisements, exam dates, eligibility criteria, and fee structures are gathered from public notifications and gazettes. Candidates are strictly advised to double-check every notification on the official recruiting authority's website before applying or submitting fees.",
            lineHeight = 20.sp,
            color = Slate600
          )
        },
        confirmButton = {
          TextButton(onClick = { activeDialog = MenuDialog.NONE }) {
            Text("I Understand", fontWeight = FontWeight.Bold, color = RoyalBlue900)
          }
        }
      )
    }

    MenuDialog.PRIVACY -> {
      AlertDialog(
        onDismissRequest = { activeDialog = MenuDialog.NONE },
        title = {
          Text(text = "Privacy Policy", fontWeight = FontWeight.Bold)
        },
        text = {
          Text(
            text = "Your privacy is paramount to us. Official Assam Jobs does NOT collect, store, or sell any personal or identifying information.\n\nAll bookmarked job posts are saved strictly on your local device. Network requests are made solely to retrieve public job updates from officialassamjobs.blogspot.com feeds.",
            lineHeight = 20.sp,
            color = Slate600
          )
        },
        confirmButton = {
          TextButton(onClick = { activeDialog = MenuDialog.NONE }) {
            Text("Got It", fontWeight = FontWeight.Bold, color = RoyalBlue900)
          }
        }
      )
    }

    MenuDialog.NONE -> Unit
  }
}

@Composable
private fun MenuItemRow(
  title: String,
  subtitle: String,
  icon: ImageVector,
  iconBg: Color,
  iconTint: Color,
  onClick: () -> Unit,
  testTag: String
) {
  Row(
    modifier = Modifier
      .fillMaxWidth()
      .clickable { onClick() }
      .padding(horizontal = 16.dp, vertical = 12.dp)
      .testTag(testTag),
    verticalAlignment = Alignment.CenterVertically
  ) {
    Box(
      modifier = Modifier
        .size(40.dp)
        .clip(RoundedCornerShape(10.dp))
        .background(iconBg),
      contentAlignment = Alignment.Center
    ) {
      Icon(
        imageVector = icon,
        contentDescription = null,
        tint = iconTint,
        modifier = Modifier.size(20.dp)
      )
    }

    Spacer(modifier = Modifier.width(14.dp))

    Column(modifier = Modifier.weight(1f)) {
      Text(
        text = title,
        style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
        color = MaterialTheme.colorScheme.onSurface
      )
      Text(
        text = subtitle,
        style = MaterialTheme.typography.bodySmall,
        color = Slate500
      )
    }

    Icon(
      imageVector = Icons.AutoMirrored.Filled.ArrowForwardIos,
      contentDescription = null,
      tint = Slate500,
      modifier = Modifier.size(14.dp)
    )
  }
}

private fun openUrl(context: Context, url: String) {
  try {
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
    context.startActivity(intent)
  } catch (_: Exception) {
  }
}
