package com.example.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AllInclusive
import androidx.compose.material.icons.filled.Block
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.ManageAccounts
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.UiState
import com.example.data.UserAccount
import com.example.ui.components.ChunkyButton
import com.example.ui.components.GamifiedCard
import com.example.ui.theme.LocalLingoAccents

@Composable
fun AdminConsoleScreen(
    adminAccount: UserAccount,
    usersState: UiState<List<UserAccount>>,
    onClose: () -> Unit,
    onToggleFeature: (targetUid: String, field: String, enabled: Boolean) -> Unit,
    onToggleBan: (targetUid: String, banned: Boolean, reason: String) -> Unit,
    onGrantEnergy: (targetUid: String, currentEnergy: Long, delta: Long) -> Unit,
    onPublishAnnouncement: (courseId: String, title: String, message: String, category: String) -> Unit
) {
    BackHandler(onBack = onClose)

    val accents = LocalLingoAccents.current
    var section by remember { mutableIntStateOf(0) }
    var searchQuery by remember { mutableStateOf("") }
    var selectedUserForBan by remember { mutableStateOf<UserAccount?>(null) }
    var banReasonText by remember { mutableStateOf("Violation of community guidelines") }
    var expandedUid by remember { mutableStateOf<String?>(null) }

    // Announcement composer state
    var annCourse by remember { mutableStateOf("all") }
    var annCategory by remember { mutableStateOf("COURSE_UPDATE") }
    var annTitle by remember { mutableStateOf("") }
    var annMessage by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 16.dp, vertical = 10.dp)
            .testTag("admin_console_screen")
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onClose, modifier = Modifier.testTag("admin_back_button")) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back to Dashboard")
            }
            Column(modifier = Modifier.weight(1f)) {
                Text("Admin Control Center", style = MaterialTheme.typography.titleLarge)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.AllInclusive, contentDescription = null, tint = accents.adminIndigo, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(
                        "Unlimited Energy Active • Full Account & Feature RBAC",
                        style = MaterialTheme.typography.labelSmall,
                        color = accents.adminIndigo
                    )
                }
            }
        }

        Spacer(Modifier.height(10.dp))

        SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
            SegmentedButton(
                selected = section == 0,
                onClick = { section = 0 },
                shape = SegmentedButtonDefaults.itemShape(0, 2),
                icon = { Icon(Icons.Default.ManageAccounts, contentDescription = null) },
                label = { Text("Accounts & Features") }
            )
            SegmentedButton(
                selected = section == 1,
                onClick = { section = 1 },
                shape = SegmentedButtonDefaults.itemShape(1, 2),
                icon = { Icon(Icons.Default.Campaign, contentDescription = null) },
                label = { Text("Course Updates") }
            )
        }

        Spacer(Modifier.height(12.dp))

        if (section == 0) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = { Text("Search users by name or email") },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(10.dp))

            when (usersState) {
                is UiState.Loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
                is UiState.Error -> Text(usersState.message, color = MaterialTheme.colorScheme.error)
                is UiState.Success -> {
                    val filtered = usersState.data.filter { user ->
                        searchQuery.isBlank() ||
                            user.displayName.contains(searchQuery, ignoreCase = true) ||
                            user.email.contains(searchQuery, ignoreCase = true)
                    }
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                        contentPadding = PaddingValues(bottom = 20.dp)
                    ) {
                        items(filtered, key = { it.userId }) { user ->
                            val isExpanded = expandedUid == user.userId
                            val isSelf = user.userId == adminAccount.userId
                            GamifiedCard(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { expandedUid = if (isExpanded) null else user.userId }
                                    .testTag("admin_user_card_${user.userId}"),
                                borderColor = if (user.banned) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.outline
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                            Text(
                                                text = if (isSelf) "${user.displayName} (You)" else user.displayName,
                                                style = MaterialTheme.typography.titleSmall,
                                                fontWeight = FontWeight.Bold
                                            )
                                            if (user.hasAdminPrivileges()) {
                                                Icon(Icons.Default.Shield, contentDescription = "Admin", tint = accents.adminIndigo, modifier = Modifier.size(16.dp))
                                            }
                                        }
                                        Text(user.email, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                        Text(
                                            text = "XP: ${user.totalXp} • Energy: ${if (user.hasUnlimitedEnergy()) "∞" else user.energy} • ${if (user.banned) "BANNED" else "ACTIVE"}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (user.banned) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
                                        )
                                    }
                                    Text(
                                        text = if (isExpanded) "Hide" else "Manage",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                }

                                if (isExpanded) {
                                    Spacer(Modifier.height(12.dp))
                                    Text("Feature Access Permissions", style = MaterialTheme.typography.labelLarge, color = accents.adminIndigo)
                                    Spacer(Modifier.height(6.dp))
                                    FeatureSwitchRow("AI Conversation Tutor", user.featureAiTutor) {
                                        onToggleFeature(user.userId, "featureAiTutor", it)
                                    }
                                    FeatureSwitchRow("Live AI Speech Translator", user.featureTranslator) {
                                        onToggleFeature(user.userId, "featureTranslator", it)
                                    }
                                    FeatureSwitchRow("Speaking Pronunciation Lab", user.featureSpeaking) {
                                        onToggleFeature(user.userId, "featureSpeaking", it)
                                    }
                                    FeatureSwitchRow("Listening Audio Lab", user.featureListening) {
                                        onToggleFeature(user.userId, "featureListening", it)
                                    }
                                    FeatureSwitchRow("Interactive Sprint Games", user.featureGames) {
                                        onToggleFeature(user.userId, "featureGames", it)
                                    }
                                    FeatureSwitchRow("Friends & Follow Requests", user.featureSocial) {
                                        onToggleFeature(user.userId, "featureSocial", it)
                                    }
                                    FeatureSwitchRow("Global Leaderboard", user.featureLeaderboard) {
                                        onToggleFeature(user.userId, "featureLeaderboard", it)
                                    }
                                    FeatureSwitchRow("Unlimited Energy Access", user.unlimitedEnergy) {
                                        onToggleFeature(user.userId, "unlimitedEnergy", it)
                                    }

                                    Spacer(Modifier.height(10.dp))
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Button(
                                            onClick = { onGrantEnergy(user.userId, user.energy, 5L) },
                                            modifier = Modifier.weight(1f)
                                        ) {
                                            Icon(Icons.Default.Bolt, contentDescription = null, modifier = Modifier.size(16.dp))
                                            Spacer(Modifier.width(4.dp))
                                            Text("+5 Energy")
                                        }
                                        if (!isSelf) {
                                            Button(
                                                onClick = {
                                                    if (user.banned) {
                                                        onToggleBan(user.userId, false, "")
                                                    } else {
                                                        banReasonText = "Violation of community guidelines"
                                                        selectedUserForBan = user
                                                    }
                                                },
                                                colors = ButtonDefaults.buttonColors(
                                                    containerColor = if (user.banned) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                                                ),
                                                modifier = Modifier.weight(1f)
                                            ) {
                                                Icon(Icons.Default.Block, contentDescription = null, modifier = Modifier.size(16.dp))
                                                Spacer(Modifier.width(4.dp))
                                                Text(if (user.banned) "Unban" else "Ban User")
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            // Course Updates & Deadline Broadcast Publisher
            GamifiedCard(modifier = Modifier.fillMaxWidth()) {
                Text("Broadcast Course Update or Deadline", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(8.dp))
                Text("Target Course:", style = MaterialTheme.typography.labelMedium)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("all" to "All", "german" to "German", "french" to "French").forEach { (id, label) ->
                        FilterChip(selected = annCourse == id, onClick = { annCourse = id }, label = { Text(label) })
                    }
                }
                Spacer(Modifier.height(6.dp))
                Text("Category:", style = MaterialTheme.typography.labelMedium)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("COURSE_UPDATE" to "Course Update", "DEADLINE" to "Exam Deadline").forEach { (id, label) ->
                        FilterChip(selected = annCategory == id, onClick = { annCategory = id }, label = { Text(label) })
                    }
                }
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = annTitle,
                    onValueChange = { annTitle = it },
                    label = { Text("Headline (e.g., Goethe B1 Registration Closes Friday)") },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = annMessage,
                    onValueChange = { annMessage = it },
                    label = { Text("Announcement Details") },
                    minLines = 3,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(12.dp))
                ChunkyButton(
                    text = "Publish to Learners",
                    leadingIcon = Icons.Default.Campaign,
                    containerColor = accents.adminIndigo,
                    depthColor = Color(0xFF312E81),
                    enabled = annTitle.isNotBlank() && annMessage.isNotBlank(),
                    tag = "publish_announcement_button",
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {
                        onPublishAnnouncement(annCourse, annTitle, annMessage, annCategory)
                        annTitle = ""
                        annMessage = ""
                    }
                )
            }
        }
    }

    val targetBan = selectedUserForBan
    if (targetBan != null) {
        AlertDialog(
            onDismissRequest = { selectedUserForBan = null },
            title = { Text("Ban ${targetBan.displayName}?") },
            text = {
                Column {
                    Text("Specify the community guideline violation reason shown to the user:")
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(
                        value = banReasonText,
                        onValueChange = { banReasonText = it },
                        label = { Text("Ban Reason") },
                        singleLine = false,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        onToggleBan(targetBan.userId, true, banReasonText)
                        selectedUserForBan = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                ) {
                    Text("Confirm Ban")
                }
            },
            dismissButton = {
                TextButton(onClick = { selectedUserForBan = null }) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Composable
private fun FeatureSwitchRow(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, style = MaterialTheme.typography.bodyMedium)
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}
