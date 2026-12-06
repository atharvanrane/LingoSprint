package com.example.ui.screens

import android.Manifest
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.AllInclusive
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.CourseAnnouncement
import com.example.data.CourseEnrollment
import com.example.data.CurriculumCatalog
import com.example.data.UiState
import com.example.data.UserAccount
import com.example.notifications.DeadlineNotificationManager
import com.example.ui.components.CefrBadge
import com.example.ui.components.ChunkyButton
import com.example.ui.components.GamifiedCard
import com.example.ui.theme.LocalLingoAccents
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.TimeUnit

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DashboardScreen(
    account: UserAccount,
    enrollmentsState: UiState<List<CourseEnrollment>>,
    announcementsState: UiState<List<CourseAnnouncement>>,
    onUpdateEnrollment: (courseId: String, targetCefr: String, examDateMillis: Long, dailyGoalXp: Long, active: Boolean) -> Unit,
    onUpdateReminders: (Boolean, Int) -> Unit,
    onOpenAdminConsole: () -> Unit,
    onSignOut: () -> Unit
) {
    val context = LocalContext.current
    val accents = LocalLingoAccents.current
    val enrollments = (enrollmentsState as? UiState.Success)?.data.orEmpty()
    val announcements = (announcementsState as? UiState.Success)?.data.orEmpty()
    var notifFeedback by remember { mutableStateOf<String?>(null) }

    val activeEnrollment = enrollments.firstOrNull { it.courseId == account.activeCourseId }
    val daysToExam = activeEnrollment?.examDateMillis?.let {
        TimeUnit.MILLISECONDS.toDays((it - System.currentTimeMillis()).coerceAtLeast(0L))
    } ?: 60L

    val notifPermLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            DeadlineNotificationManager.scheduleDailyDeadlineReminder(
                context = context,
                enabled = true,
                hourOfDay = account.reminderHour.toInt(),
                courseName = CurriculumCatalog.courseDisplayName(account.activeCourseId),
                daysUntilExam = daysToExam
            )
            val sent = DeadlineNotificationManager.postImmediateNotification(
                context,
                "LingoSprint Reminders Active",
                "You'll receive automated CEFR deadline & course updates at ${account.reminderHour}:00 daily."
            )
            notifFeedback = if (sent) "Automated deadline notification sent & scheduled!" else "Notifications scheduled."
        } else {
            notifFeedback = "Notification permission denied. Enable it in Android Settings to receive deadline alerts."
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("dashboard_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // 1. Secure Account Header
        item {
            GamifiedCard(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primaryContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.VerifiedUser,
                            contentDescription = "Verified account",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(account.displayName, style = MaterialTheme.typography.titleLarge)
                        Text(account.email, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Spacer(Modifier.height(4.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Surface(
                                color = if (account.hasAdminPrivileges()) accents.adminIndigo.copy(alpha = 0.16f) else MaterialTheme.colorScheme.primaryContainer,
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text(
                                    text = if (account.hasAdminPrivileges()) "ADMIN • UNLIMITED ENERGY ∞" else "CEFR LEARNER",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (account.hasAdminPrivileges()) accents.adminIndigo else MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                        }
                    }
                }
                Spacer(Modifier.height(14.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    MetricCol("Total XP", "${account.totalXp}")
                    MetricCol("Best Streak", "${account.longestStreak}d")
                    MetricCol("German Words", "${account.knownWordsGerman.size}")
                    MetricCol("French Words", "${account.knownWordsFrench.size}")
                }
            }
        }

        // 2. Admin Console Entry (Admin accounts only)
        if (account.hasAdminPrivileges()) {
            item {
                ChunkyButton(
                    text = "Open Admin Management Console",
                    leadingIcon = Icons.Default.AdminPanelSettings,
                    containerColor = accents.adminIndigo,
                    depthColor = Color(0xFF312E81),
                    tag = "open_admin_console_button",
                    modifier = Modifier.fillMaxWidth(),
                    onClick = onOpenAdminConsole
                )
            }
        }

        // 3. Course Enrollments & Exam Deadlines Manager
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.School, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.width(8.dp))
                Text("Course Enrollments & CEFR Targets", style = MaterialTheme.typography.titleMedium)
            }
        }

        items(listOf("german", "french"), key = { it }) { courseId ->
            val enroll = enrollments.firstOrNull { it.courseId == courseId }
            val isEnrolled = enroll?.active == true
            val currentCefr = CurriculumCatalog.computedCefrLevel(account, courseId)
            val targetCefr = enroll?.targetCefr ?: "B1"
            val examDate = enroll?.examDateMillis ?: (System.currentTimeMillis() + 60L * 86400_000L)
            val daysLeft = TimeUnit.MILLISECONDS.toDays((examDate - System.currentTimeMillis()).coerceAtLeast(0L))
            val dateFormatted = remember(examDate) {
                SimpleDateFormat("MMM dd, yyyy", Locale.US).format(Date(examDate))
            }

            GamifiedCard(
                modifier = Modifier.fillMaxWidth(),
                borderColor = if (isEnrolled) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(CurriculumCatalog.courseDisplayName(courseId), style = MaterialTheme.typography.titleMedium)
                        Text(
                            text = if (isEnrolled) "Enrolled • Exam in $daysLeft days ($dateFormatted)" else "Not enrolled yet",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Switch(
                        checked = isEnrolled,
                        onCheckedChange = { active ->
                            onUpdateEnrollment(courseId, targetCefr, examDate, enroll?.dailyGoalXp ?: 80L, active)
                        }
                    )
                }

                if (isEnrolled) {
                    Spacer(Modifier.height(10.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text("Current:", style = MaterialTheme.typography.labelMedium)
                        CefrBadge(currentCefr)
                        Text("• Target Certification:", style = MaterialTheme.typography.labelMedium)
                    }
                    Spacer(Modifier.height(6.dp))
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        listOf("A1", "A2", "B1", "B2", "C1", "C2").forEach { lvl ->
                            FilterChip(
                                selected = targetCefr == lvl,
                                onClick = { onUpdateEnrollment(courseId, lvl, examDate, enroll?.dailyGoalXp ?: 80L, true) },
                                label = { Text(lvl) }
                            )
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Event, contentDescription = null, modifier = Modifier.size(16.dp), tint = MaterialTheme.colorScheme.secondary)
                        Text("Deadline:", style = MaterialTheme.typography.labelMedium)
                        listOf(30L to "30d", 60L to "60d", 90L to "90d").forEach { (days, label) ->
                            FilterChip(
                                selected = daysLeft in (days - 5)..(days + 5),
                                onClick = {
                                    val newDeadline = System.currentTimeMillis() + days * 86400_000L
                                    onUpdateEnrollment(courseId, targetCefr, newDeadline, enroll?.dailyGoalXp ?: 80L, true)
                                },
                                label = { Text(label) }
                            )
                        }
                    }
                }
            }
        }

        // 4. Automated Deadline & Course Update Notification System
        item {
            GamifiedCard(
                modifier = Modifier.fillMaxWidth(),
                containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.35f),
                borderColor = MaterialTheme.colorScheme.secondary
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                        Icon(Icons.Default.NotificationsActive, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                        Spacer(Modifier.width(8.dp))
                        Column {
                            Text("Automated Deadline Notifications", style = MaterialTheme.typography.titleSmall)
                            Text("Daily exam countdown & course update alerts at ${account.reminderHour}:00", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                    Switch(
                        checked = account.remindersEnabled,
                        onCheckedChange = { enabled ->
                            onUpdateReminders(enabled, account.reminderHour.toInt())
                            if (enabled) {
                                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && !DeadlineNotificationManager.hasNotificationPermission(context)) {
                                    notifPermLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                                } else {
                                    DeadlineNotificationManager.scheduleDailyDeadlineReminder(
                                        context, true, account.reminderHour.toInt(),
                                        CurriculumCatalog.courseDisplayName(account.activeCourseId), daysToExam
                                    )
                                    notifFeedback = "Automated notifications enabled for ${account.reminderHour}:00 daily."
                                }
                            } else {
                                DeadlineNotificationManager.scheduleDailyDeadlineReminder(
                                    context, false, account.reminderHour.toInt(), "", 0
                                )
                                notifFeedback = "Automated notifications paused."
                            }
                        }
                    )
                }
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(9 to "9 AM", 14 to "2 PM", 19 to "7 PM").forEach { (hour, label) ->
                        FilterChip(
                            selected = account.reminderHour.toInt() == hour,
                            onClick = {
                                onUpdateReminders(account.remindersEnabled, hour)
                                DeadlineNotificationManager.scheduleDailyDeadlineReminder(
                                    context, account.remindersEnabled, hour,
                                    CurriculumCatalog.courseDisplayName(account.activeCourseId), daysToExam
                                )
                            },
                            label = { Text(label) }
                        )
                    }
                }
                Spacer(Modifier.height(8.dp))
                OutlinedButton(
                    onClick = {
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && !DeadlineNotificationManager.hasNotificationPermission(context)) {
                            notifPermLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                        } else {
                            val sent = DeadlineNotificationManager.postImmediateNotification(
                                context,
                                "Exam Countdown: ${CurriculumCatalog.courseDisplayName(account.activeCourseId)}",
                                "$daysToExam days until your certification deadline! Complete today's CEFR sprint."
                            )
                            notifFeedback = if (sent) "Deadline notification sent to your status bar!" else "Enable notifications in system settings."
                        }
                    },
                    modifier = Modifier.testTag("test_deadline_notification_button")
                ) {
                    Text("Send Deadline Alert Preview")
                }
                if (notifFeedback != null) {
                    Spacer(Modifier.height(6.dp))
                    Text(notifFeedback ?: "", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.secondary)
                }
            }
        }

        // 5. Course Updates & Admin Announcements Feed
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Campaign, contentDescription = null, tint = accents.goldDepth)
                Spacer(Modifier.width(8.dp))
                Text("Course Updates & Deadlines Feed", style = MaterialTheme.typography.titleMedium)
            }
        }
        if (announcements.isEmpty()) {
            item {
                GamifiedCard(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        "You're all caught up! New Goethe & DELF curriculum announcements from administrators will appear here.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            items(announcements, key = { it.id }) { ann ->
                GamifiedCard(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(ann.category.replace("_", " "), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                        Text(ann.courseId.uppercase(), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Spacer(Modifier.height(4.dp))
                    Text(ann.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(2.dp))
                    Text(ann.message, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }

        // 6. Sign Out
        item {
            Spacer(Modifier.height(6.dp))
            OutlinedButton(
                onClick = onSignOut,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("sign_out_button")
            ) {
                Icon(Icons.Default.Logout, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("Sign Out")
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun MetricCol(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
