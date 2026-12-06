package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material.icons.filled.PersonRemove
import androidx.compose.material.icons.filled.People
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.FriendRequest
import com.example.data.PublicProfile
import com.example.data.UiState
import com.example.data.UserAccount
import com.example.ui.components.CefrBadge
import com.example.ui.components.FeatureLockedCard
import com.example.ui.components.GamifiedCard
import com.example.ui.theme.LocalLingoAccents

@Composable
fun SocialLeaderboardScreen(
    account: UserAccount,
    leaderboardState: UiState<List<PublicProfile>>,
    friendRequestsState: UiState<List<FriendRequest>>,
    onSendFollowRequest: (PublicProfile) -> Unit,
    onRespondFollowRequest: (String, Boolean) -> Unit,
    onRemoveConnection: (String) -> Unit
) {
    var selectedSection by remember { mutableIntStateOf(0) }
    val accents = LocalLingoAccents.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 10.dp)
            .testTag("social_leaderboard_screen")
    ) {
        SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
            SegmentedButton(
                selected = selectedSection == 0,
                onClick = { selectedSection = 0 },
                shape = SegmentedButtonDefaults.itemShape(0, 2),
                icon = { Icon(Icons.Default.EmojiEvents, contentDescription = null) },
                label = { Text("Leaderboard") },
                modifier = Modifier.testTag("tab_leaderboard")
            )
            SegmentedButton(
                selected = selectedSection == 1,
                onClick = { selectedSection = 1 },
                shape = SegmentedButtonDefaults.itemShape(1, 2),
                icon = { Icon(Icons.Default.People, contentDescription = null) },
                label = { Text("Friends") },
                modifier = Modifier.testTag("tab_friends")
            )
        }

        Spacer(Modifier.height(12.dp))

        if (selectedSection == 0) {
            if (!account.featureLeaderboard) {
                FeatureLockedCard("Global Leaderboard")
                return
            }
            when (leaderboardState) {
                is UiState.Loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
                is UiState.Error -> GamifiedCard(modifier = Modifier.fillMaxWidth()) {
                    Text(leaderboardState.message, color = MaterialTheme.colorScheme.error)
                }
                is UiState.Success -> {
                    val profiles = leaderboardState.data
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                        contentPadding = PaddingValues(bottom = 16.dp)
                    ) {
                        item {
                            GamifiedCard(
                                modifier = Modifier.fillMaxWidth(),
                                containerColor = accents.gold.copy(alpha = 0.14f),
                                borderColor = accents.gold
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.EmojiEvents, contentDescription = null, tint = accents.goldDepth, modifier = Modifier.size(28.dp))
                                    Spacer(Modifier.width(10.dp))
                                    Column {
                                        Text("Global CEFR Mastery League", style = MaterialTheme.typography.titleMedium)
                                        Text(
                                            "Compete in German & French certification XP rankings worldwide.",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }
                        if (profiles.isEmpty()) {
                            item {
                                Text("No ranked learners yet. Complete a sprint to take #1!", style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                        itemsIndexed(profiles, key = { _, p -> p.userId }) { index, profile ->
                            val rank = index + 1
                            val isMe = profile.userId == account.userId
                            val rankColor = when (rank) {
                                1 -> accents.gold
                                2 -> Color(0xFF94A3B8)
                                3 -> Color(0xFFCD7F32)
                                else -> MaterialTheme.colorScheme.surfaceVariant
                            }
                            Surface(
                                shape = RoundedCornerShape(18.dp),
                                color = if (isMe) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f) else MaterialTheme.colorScheme.surface,
                                border = BorderStroke(
                                    width = if (isMe) 2.dp else 1.dp,
                                    color = if (isMe) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
                                ),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(14.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(36.dp)
                                            .clip(CircleShape)
                                            .background(rankColor),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = "#$rank",
                                            style = MaterialTheme.typography.labelLarge,
                                            color = if (rank <= 3) Color.White else MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                    Spacer(Modifier.width(12.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = if (isMe) "${profile.displayName} (You)" else profile.displayName,
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            CefrBadge(profile.cefrLevel)
                                            Text(
                                                text = if (profile.activeCourseId == "french") "French" else "German",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                            Icon(Icons.Default.LocalFireDepartment, contentDescription = null, tint = accents.streak, modifier = Modifier.size(14.dp))
                                            Text("${profile.streakDays}d", style = MaterialTheme.typography.labelSmall, color = accents.streak)
                                        }
                                    }
                                    Text(
                                        text = "${profile.totalXp} XP",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (!account.featureSocial) {
                FeatureLockedCard("Friends & Follow Requests")
                return
            }
            val profiles = (leaderboardState as? UiState.Success)?.data.orEmpty()
            val requests = (friendRequestsState as? UiState.Success)?.data.orEmpty()
            val incoming = requests.filter { it.toUserId == account.userId && it.status == "PENDING" }
            val accepted = requests.filter { it.status == "ACCEPTED" }
            val connectedUids = requests.filter { it.status != "DECLINED" }
                .flatMap { it.participantUids }
                .toSet()
            val discoverable = profiles.filter { it.userId != account.userId && it.userId !in connectedUids }

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                if (incoming.isNotEmpty()) {
                    item {
                        Text("Incoming Follow Requests (${incoming.size})", style = MaterialTheme.typography.titleMedium)
                    }
                    items(incoming, key = { it.id }) { req ->
                        GamifiedCard(
                            modifier = Modifier.fillMaxWidth(),
                            borderColor = MaterialTheme.colorScheme.secondary
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(req.fromDisplayName, style = MaterialTheme.typography.titleSmall)
                                    Text("Wants to follow your CEFR journey", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                    IconButton(onClick = { onRespondFollowRequest(req.id, true) }) {
                                        Icon(Icons.Default.Check, contentDescription = "Accept request", tint = MaterialTheme.colorScheme.primary)
                                    }
                                    IconButton(onClick = { onRespondFollowRequest(req.id, false) }) {
                                        Icon(Icons.Default.Close, contentDescription = "Decline request", tint = MaterialTheme.colorScheme.error)
                                    }
                                }
                            }
                        }
                    }
                }

                item {
                    Text("Your Study Friends (${accepted.size})", style = MaterialTheme.typography.titleMedium)
                }
                if (accepted.isEmpty()) {
                    item {
                        GamifiedCard(modifier = Modifier.fillMaxWidth()) {
                            Text(
                                "No study friends yet! Send a follow request below to stay accountable.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                } else {
                    items(accepted, key = { it.id }) { conn ->
                        val friendName = if (conn.fromUserId == account.userId) conn.toDisplayName else conn.fromDisplayName
                        GamifiedCard(modifier = Modifier.fillMaxWidth()) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column {
                                    Text(friendName, style = MaterialTheme.typography.titleSmall)
                                    Text("Connected Study Partner", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                }
                                IconButton(onClick = { onRemoveConnection(conn.id) }) {
                                    Icon(Icons.Default.PersonRemove, contentDescription = "Unfollow friend", tint = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }
                }

                item {
                    Text("Discover Learners to Follow", style = MaterialTheme.typography.titleMedium)
                }
                if (discoverable.isEmpty()) {
                    item {
                        Text(
                            "Invite more learners to join LingoSprint to grow your circle!",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                } else {
                    items(discoverable, key = { it.userId }) { candidate ->
                        GamifiedCard(modifier = Modifier.fillMaxWidth()) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(candidate.displayName, style = MaterialTheme.typography.titleSmall)
                                    Text("${candidate.totalXp} XP • CEFR ${candidate.cefrLevel}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                Button(onClick = { onSendFollowRequest(candidate) }) {
                                    Icon(Icons.Default.PersonAdd, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text("Follow")
                                }
                            }
                        }
                    }
                }

                val outgoing = requests.filter { it.fromUserId == account.userId && it.status == "PENDING" }
                if (outgoing.isNotEmpty()) {
                    item {
                        Text("Sent Requests (${outgoing.size})", style = MaterialTheme.typography.titleMedium)
                    }
                    items(outgoing, key = { it.id }) { req ->
                        GamifiedCard(modifier = Modifier.fillMaxWidth()) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("Pending: ${req.toDisplayName}", style = MaterialTheme.typography.titleSmall)
                                OutlinedButton(onClick = { onRemoveConnection(req.id) }) {
                                    Text("Cancel")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
