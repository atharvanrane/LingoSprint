package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AllInclusive
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Extension
import androidx.compose.material.icons.filled.FactCheck
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.CefrUnit
import com.example.data.CourseLessonNode
import com.example.data.CurriculumCatalog
import com.example.data.LearningPhase
import com.example.data.LessonNodeType
import com.example.data.MilestonePrize
import com.example.data.PracticeMode
import com.example.data.UserAccount
import com.example.ui.components.CefrBadge
import com.example.ui.components.ChunkyButton
import com.example.ui.components.GamifiedCard
import com.example.ui.components.StatBadgePill
import com.example.ui.theme.LocalLingoAccents

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LearnPathScreen(
    account: UserAccount,
    onSwitchCourse: (String) -> Unit,
    onLaunchPractice: (CefrUnit, PracticeMode, CourseLessonNode?) -> Unit,
    onClaimMilestone: (MilestonePrize) -> Unit,
    onRechargeEnergy: () -> Unit,
    onOpenTranslator: () -> Unit
) {
    val accents = LocalLingoAccents.current
    val allUnits = remember(account.activeCourseId) {
        CurriculumCatalog.unitsForCourse(account.activeCourseId)
    }
    var selectedCefrFilter by remember(account.activeCourseId) { mutableStateOf("ALL") }
    val visibleUnits = remember(allUnits, selectedCefrFilter) {
        if (selectedCefrFilter == "ALL") allUnits else allUnits.filter { it.cefrLevel == selectedCefrFilter }
    }

    var guidebookUnit by remember { mutableStateOf<CefrUnit?>(null) }
    var selectedLessonPreview by remember { mutableStateOf<Pair<CefrUnit, CourseLessonNode>?>(null) }
    var showFullSyllabusSheet by remember { mutableStateOf(false) }

    val currentCefr = CurriculumCatalog.computedCefrLevel(account, account.activeCourseId)
    val completedSet = account.completedLessonIds.toSet()
    val totalLessonsInCourse = CurriculumCatalog.allLessonsForCourse(account.activeCourseId).size.coerceAtLeast(1)
    val completedLessonsCount = CurriculumCatalog.completedLessonCountForCourse(account.completedLessonIds, account.activeCourseId)
    val progressFraction = completedLessonsCount.toFloat() / totalLessonsInCourse.toFloat()
    val (nextUnit, nextLesson) = remember(account.completedLessonIds, account.activeCourseId) {
        CurriculumCatalog.nextLessonForCourse(account, account.activeCourseId)
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("learn_path_list"),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // 1. Gamified Top HUD: Streak, XP, Energy (or Unlimited for Admin)
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                StatBadgePill(
                    icon = Icons.Default.LocalFireDepartment,
                    value = "${account.streakDays}d",
                    tint = accents.streak,
                    contentDescription = "Daily streak"
                )
                StatBadgePill(
                    icon = Icons.Default.Stars,
                    value = "${account.totalXp} XP",
                    tint = accents.goldDepth,
                    contentDescription = "Total XP"
                )
                if (account.hasUnlimitedEnergy()) {
                    StatBadgePill(
                        icon = Icons.Default.AllInclusive,
                        value = "Admin ∞",
                        tint = accents.adminIndigo,
                        contentDescription = "Unlimited admin energy"
                    )
                } else {
                    StatBadgePill(
                        icon = Icons.Default.Bolt,
                        value = "${account.energy}/${account.maxEnergy}",
                        tint = if (account.energy <= 1L) accents.danger else accents.energy,
                        contentDescription = "Energy remaining",
                        onClick = onRechargeEnergy
                    )
                }
            }
        }

        // 2. Flagship Certification Tracks (German Goethe/TestDaF A1-C2 vs French DELF/DALF A1-C2)
        item {
            Text(
                text = "Full Certification Tracks (A1 → C2)",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                CourseBannerCard(
                    title = "German",
                    subtitle = "18 Units • Goethe A1–C2",
                    drawableRes = R.drawable.img_course_german_1796553211071,
                    selected = account.activeCourseId == "german",
                    modifier = Modifier
                        .weight(1f)
                        .testTag("course_german_card"),
                    onClick = { onSwitchCourse("german") }
                )
                CourseBannerCard(
                    title = "French",
                    subtitle = "18 Units • DELF & DALF",
                    drawableRes = R.drawable.img_course_french_1796553212132,
                    selected = account.activeCourseId == "french",
                    modifier = Modifier
                        .weight(1f)
                        .testTag("course_french_card"),
                    onClick = { onSwitchCourse("french") }
                )
            }
        }

        // 3. Continue Certification Course Hero Card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.horizontalGradient(
                                listOf(
                                    MaterialTheme.colorScheme.primary,
                                    MaterialTheme.colorScheme.secondary
                                )
                            )
                        )
                        .padding(18.dp)
                ) {
                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                color = Color.White.copy(alpha = 0.22f),
                                shape = RoundedCornerShape(50)
                            ) {
                                Text(
                                    text = "NEXT CERTIFICATION LESSON",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.White,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                            CefrBadge(currentCefr)
                        }
                        Spacer(Modifier.height(10.dp))
                        Text(
                            text = nextLesson.title,
                            style = MaterialTheme.typography.headlineMedium,
                            color = Color.White
                        )
                        Spacer(Modifier.height(3.dp))
                        Text(
                            text = "${nextUnit.examBadge} • $completedLessonsCount/$totalLessonsInCourse lessons mastered (${account.knownWordsFor(account.activeCourseId).size} words)",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.92f)
                        )
                        Spacer(Modifier.height(10.dp))
                        LinearProgressIndicator(
                            progress = { progressFraction.coerceIn(0.06f, 1f) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(50)),
                            color = accents.gold,
                            trackColor = Color.White.copy(alpha = 0.28f)
                        )
                        Spacer(Modifier.height(14.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            ChunkyButton(
                                text = "Continue Course",
                                leadingIcon = Icons.Default.PlayArrow,
                                containerColor = Color.White,
                                depthColor = Color(0xFFD5E6DD),
                                contentColor = MaterialTheme.colorScheme.primary,
                                tag = "start_daily_sprint_button",
                                modifier = Modifier.weight(1f),
                                onClick = { onLaunchPractice(nextUnit, nextLesson.mode, nextLesson) }
                            )
                            if (!account.hasUnlimitedEnergy() && account.energy <= 1L) {
                                ChunkyButton(
                                    text = "+2 ⚡",
                                    leadingIcon = Icons.Default.Bolt,
                                    containerColor = accents.gold,
                                    depthColor = accents.goldDepth,
                                    contentColor = Color(0xFF332200),
                                    tag = "quick_refill_energy_button",
                                    onClick = onRechargeEnergy
                                )
                            }
                        }
                    }
                }
            }
        }

        // 4. Two-Way Live Voice Interpreter Shortcut
        item {
            GamifiedCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onOpenTranslator),
                containerColor = accents.cefrViolet.copy(alpha = 0.1f),
                borderColor = accents.cefrViolet.copy(alpha = 0.35f)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(accents.cefrViolet),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.GraphicEq,
                            contentDescription = "Two-Way Voice Interpreter",
                            tint = Color.White
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Two-Way AI Voice Interpreter & Origin Matcher",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Hear locals, detect tone & regional origin, then speak English aloud in their accent & slang",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        // 5. Milestone Prizes (+Energy)
        item {
            Text(
                text = "Milestone Prizes (+Energy)",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(Modifier.height(8.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                items(CurriculumCatalog.milestones, key = { it.id }) { prize ->
                    val unlocked = prize.predicate(account)
                    val claimed = prize.id in account.claimedMilestones
                    GamifiedCard(
                        modifier = Modifier.width(210.dp),
                        containerColor = when {
                            claimed -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
                            unlocked -> accents.gold.copy(alpha = 0.14f)
                            else -> MaterialTheme.colorScheme.surface
                        },
                        borderColor = if (unlocked && !claimed) accents.gold else MaterialTheme.colorScheme.outline
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "+${prize.energyReward} ⚡  +${prize.xpBonus} XP",
                                style = MaterialTheme.typography.labelMedium,
                                color = accents.goldDepth,
                                fontWeight = FontWeight.Bold
                            )
                            if (claimed) {
                                Icon(
                                    imageVector = Icons.Default.CheckCircle,
                                    contentDescription = "Claimed",
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                        Spacer(Modifier.height(6.dp))
                        Text(prize.title, style = MaterialTheme.typography.titleSmall)
                        Text(prize.requirement, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Spacer(Modifier.height(10.dp))
                        ChunkyButton(
                            text = when {
                                claimed -> "Claimed"
                                unlocked -> "Claim Prize"
                                else -> "Locked"
                            },
                            enabled = unlocked && !claimed,
                            containerColor = accents.gold,
                            depthColor = accents.goldDepth,
                            contentColor = Color(0xFF332200),
                            tag = "claim_milestone_${prize.id}",
                            modifier = Modifier.fillMaxWidth(),
                            onClick = { onClaimMilestone(prize) }
                        )
                    }
                }
            }
        }

        // 6. All Certification Levels Jump Filter (A1, A2, B1, B2, C1, C2) + Full Syllabus Roadmap
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Teach → Practice → Cert Exam Path",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "${allUnits.size} certification units • $totalLessonsInCourse lessons (Basics A1 → Mastery C2)",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.primaryContainer,
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .clickable { showFullSyllabusSheet = true }
                        .testTag("open_full_syllabus_button")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(Icons.Default.FactCheck, contentDescription = "View full syllabus", tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(16.dp))
                        Text("Syllabus", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                    }
                }
            }
            Spacer(Modifier.height(6.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    FilterChip(
                        selected = selectedCefrFilter == "ALL",
                        onClick = { selectedCefrFilter = "ALL" },
                        label = { Text("All A1–C2 (${allUnits.size})") },
                        modifier = Modifier.testTag("cefr_filter_all")
                    )
                }
                items(CurriculumCatalog.allCefrLevels) { level ->
                    val cleared = CurriculumCatalog.isCefrLevelCleared(account.activeCourseId, level, completedSet)
                    val tierCount = allUnits.count { it.cefrLevel == level }
                    FilterChip(
                        selected = selectedCefrFilter == level,
                        onClick = { selectedCefrFilter = level },
                        label = { Text(if (cleared) "$level ✓" else "$level ($tierCount)") },
                        modifier = Modifier.testTag("cefr_filter_$level")
                    )
                }
            }
        }

        // 7. Duolingo-Style Unit Banners + Winding Circular Stepping-Stone Lesson Path
        visibleUnits.forEach { unit ->
            val unitCleared = CurriculumCatalog.isUnitCleared(unit, completedSet)
            val completedInUnit = if (unit.id in completedSet) {
                unit.lessons.size
            } else {
                unit.lessons.count { it.lessonId in completedSet }
            }
            val teachDone = CurriculumCatalog.isPhaseCompleted(unit, LearningPhase.TEACH, completedSet)
            val practiceDone = CurriculumCatalog.isPhaseCompleted(unit, LearningPhase.PRACTICE, completedSet)
            val examDone = CurriculumCatalog.isPhaseCompleted(unit, LearningPhase.TEST, completedSet)

            item(key = "banner_${unit.id}") {
                val unitThemeColor = unitBannerColor(unit.cefrLevel)
                UnitSectionBanner(
                    unit = unit,
                    containerColor = unitThemeColor,
                    completedCount = completedInUnit,
                    isCleared = unitCleared,
                    teachDone = teachDone,
                    practiceDone = practiceDone,
                    examDone = examDone,
                    onOpenGuidebook = { guidebookUnit = unit }
                )
            }

            item(key = "path_${unit.id}") {
                val unitThemeColor = unitBannerColor(unit.cefrLevel)
                val unitDepthColor = unitBannerDepthColor(unit.cefrLevel)
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    val xOffsets = listOf(0.dp, 58.dp, 86.dp, 32.dp, (-34).dp)
                    unit.lessons.forEachIndexed { idx, lesson ->
                        val isLessonDone = unit.id in completedSet || lesson.lessonId in completedSet
                        val isActiveNext = lesson.lessonId == nextLesson.lessonId
                        val offsetX = xOffsets[idx % xOffsets.size]

                        CourseSteppingStoneNode(
                            lesson = lesson,
                            offsetX = offsetX,
                            accentColor = unitThemeColor,
                            depthColor = unitDepthColor,
                            isCompleted = isLessonDone,
                            isActiveNext = isActiveNext,
                            onClick = { selectedLessonPreview = unit to lesson }
                        )
                    }
                }
            }
        }
    }

    // Lesson Launch Popover Sheet
    val previewPair = selectedLessonPreview
    if (previewPair != null) {
        val (unit, lesson) = previewPair
        val isDone = unit.id in completedSet || lesson.lessonId in completedSet
        ModalBottomSheet(onDismissRequest = { selectedLessonPreview = null }) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    CefrBadge(unit.cefrLevel)
                    Text(
                        text = "${lesson.nodeType.badge} • ${lesson.estimatedMinutes} min",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Text(lesson.title, style = MaterialTheme.typography.headlineMedium)
                Text(
                    text = lesson.subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = "Certification Target: ${unit.examBlueprint.officialExamName}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(Modifier.height(2.dp))
                        Text(
                            text = unit.certificationGoal,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                ChunkyButton(
                    text = if (isDone) "Practice Again (+${lesson.xpReward} XP)" else "Start Lesson (+${lesson.xpReward} XP)",
                    leadingIcon = Icons.Default.PlayArrow,
                    tag = "start_node_${lesson.lessonId}",
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {
                        selectedLessonPreview = null
                        onLaunchPractice(unit, lesson.mode, lesson)
                    }
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(14.dp))
                            .clickable {
                                selectedLessonPreview = null
                                onLaunchPractice(unit, PracticeMode.FLASHCARDS, null)
                            },
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant
                    ) {
                        Row(
                            modifier = Modifier.padding(vertical = 12.dp),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Default.Style, contentDescription = null, modifier = Modifier.size(16.dp), tint = MaterialTheme.colorScheme.primary)
                            Spacer(Modifier.width(6.dp))
                            Text("Vocab Deck", style = MaterialTheme.typography.labelMedium)
                        }
                    }
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(14.dp))
                            .clickable {
                                selectedLessonPreview = null
                                onLaunchPractice(unit, PracticeMode.MATCH_GAME, null)
                            },
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant
                    ) {
                        Row(
                            modifier = Modifier.padding(vertical = 12.dp),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Default.Extension, contentDescription = null, modifier = Modifier.size(16.dp), tint = MaterialTheme.colorScheme.secondary)
                            Spacer(Modifier.width(6.dp))
                            Text("Match Game", style = MaterialTheme.typography.labelMedium)
                        }
                    }
                }
                Spacer(Modifier.height(18.dp))
            }
        }
    }

    // Official Certification Guidebook & Exam Blueprint Sheet
    val bookUnit = guidebookUnit
    if (bookUnit != null) {
        ModalBottomSheet(onDismissRequest = { guidebookUnit = null }) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    CefrBadge(bookUnit.cefrLevel)
                    Text(bookUnit.examBlueprint.officialExamName, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                }
                Text(bookUnit.title, style = MaterialTheme.typography.headlineMedium)

                // Official Exam Blueprint Card
                GamifiedCard(
                    modifier = Modifier.fillMaxWidth(),
                    containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f),
                    borderColor = MaterialTheme.colorScheme.primary
                ) {
                    Text("OFFICIAL CERTIFICATION EXAM FORMAT", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = "Duration: ~${bookUnit.examBlueprint.totalDurationMinutes} min • Pass Mark: ${bookUnit.examBlueprint.passThresholdPercent}%",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(6.dp))
                    bookUnit.examBlueprint.examModules.forEach { mod ->
                        Text("• $mod", style = MaterialTheme.typography.bodySmall)
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = "Examiner Tip: ${bookUnit.examBlueprint.examStrategyTip}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                // Grammar Rules
                Text("Key ${bookUnit.cefrLevel} Grammar Rules", style = MaterialTheme.typography.titleMedium)
                bookUnit.grammarNotes.forEach { note ->
                    GamifiedCard(modifier = Modifier.fillMaxWidth()) {
                        Text(note.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(4.dp))
                        Text(note.ruleSummary, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Spacer(Modifier.height(6.dp))
                        Text(note.exampleTarget, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
                        Text(note.exampleEnglish, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }

                // Bonus Quick Practice Links
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    ChunkyButton(
                        text = "Vocab Deck",
                        leadingIcon = Icons.Default.Style,
                        containerColor = MaterialTheme.colorScheme.secondary,
                        depthColor = accents.secondaryDepth,
                        modifier = Modifier.weight(1f),
                        onClick = {
                            guidebookUnit = null
                            onLaunchPractice(bookUnit, PracticeMode.FLASHCARDS, null)
                        }
                    )
                    ChunkyButton(
                        text = "Mock Exam",
                        leadingIcon = Icons.Default.WorkspacePremium,
                        modifier = Modifier.weight(1f),
                        onClick = {
                            guidebookUnit = null
                            val certNode = bookUnit.lessons.lastOrNull()
                            onLaunchPractice(bookUnit, PracticeMode.EXAM_QUIZ, certNode)
                        }
                    )
                }
                Spacer(Modifier.height(20.dp))
            }
        }
    }

    // Full Official Certification Syllabus & Curriculum Roadmap Sheet
    if (showFullSyllabusSheet) {
        ModalBottomSheet(onDismissRequest = { showFullSyllabusSheet = false }) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Official Certification Syllabus",
                    style = MaterialTheme.typography.headlineMedium
                )
                Text(
                    text = "${CurriculumCatalog.courseDisplayName(account.activeCourseId)} • 6 CEFR Tiers • ${allUnits.size} Units • $totalLessonsInCourse Teach → Practice → Exam Lessons",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                CurriculumCatalog.allCefrLevels.forEach { level ->
                    val tierUnits = allUnits.filter { it.cefrLevel == level }
                    val blueprint = tierUnits.firstOrNull()?.examBlueprint
                    val cleared = CurriculumCatalog.isCefrLevelCleared(account.activeCourseId, level, completedSet)

                    GamifiedCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                selectedCefrFilter = level
                                showFullSyllabusSheet = false
                            },
                        borderColor = if (cleared) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                CefrBadge(level)
                                Text(
                                    text = CurriculumCatalog.officialCertificationForLevel(account.activeCourseId, level),
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            if (cleared) {
                                Icon(Icons.Default.CheckCircle, contentDescription = "Level cleared", tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                            }
                        }
                        if (blueprint != null) {
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = "Exam Format: ${blueprint.examModules.joinToString(" • ")} (Pass ≥ ${blueprint.passThresholdPercent}%)",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Spacer(Modifier.height(6.dp))
                        tierUnits.forEach { u ->
                            val uDone = CurriculumCatalog.isUnitCleared(u, completedSet)
                            Text(
                                text = "${if (uDone) "✓" else "•"} ${u.title} — ${u.syllabusDomain}",
                                style = MaterialTheme.typography.bodySmall,
                                color = if (uDone) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
                Spacer(Modifier.height(20.dp))
            }
        }
    }
}

@Composable
private fun UnitSectionBanner(
    unit: CefrUnit,
    containerColor: Color,
    completedCount: Int,
    isCleared: Boolean,
    teachDone: Boolean,
    practiceDone: Boolean,
    examDone: Boolean,
    onOpenGuidebook: () -> Unit
) {
    val textColor = if (unit.cefrLevel == "B2") Color(0xFF2D1E00) else Color.White
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("unit_banner_${unit.id}"),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = textColor.copy(alpha = 0.16f),
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = "CEFR ${unit.cefrLevel} • ${unit.examBadge.uppercase()}",
                        style = MaterialTheme.typography.labelSmall,
                        color = textColor,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
                Surface(
                    color = textColor.copy(alpha = 0.2f),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .clickable(onClick = onOpenGuidebook)
                        .testTag("guidebook_${unit.id}")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(Icons.Default.MenuBook, contentDescription = "Open exam guidebook", tint = textColor, modifier = Modifier.size(16.dp))
                        Text("Syllabus Guide", style = MaterialTheme.typography.labelSmall, color = textColor, fontWeight = FontWeight.Bold)
                    }
                }
            }
            Spacer(Modifier.height(8.dp))
            Text(
                text = unit.title,
                style = MaterialTheme.typography.titleLarge,
                color = textColor,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = unit.subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = textColor.copy(alpha = 0.88f)
            )
            Spacer(Modifier.height(10.dp))
            // 3-Phase Mastery Track: Teach -> Practice -> Cert Exam
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                PhaseBadgePill("1. Teach", teachDone, textColor)
                Text("→", style = MaterialTheme.typography.labelSmall, color = textColor.copy(alpha = 0.7f))
                PhaseBadgePill("2. Practice", practiceDone, textColor)
                Text("→", style = MaterialTheme.typography.labelSmall, color = textColor.copy(alpha = 0.7f))
                PhaseBadgePill("3. Cert Exam", examDone, textColor)
            }
            Spacer(Modifier.height(6.dp))
            Text(
                text = if (isCleared) "CERTIFICATION UNIT CLEARED ✓" else "$completedCount/${unit.lessons.size} lessons done • ${unit.syllabusDomain}",
                style = MaterialTheme.typography.labelSmall,
                color = textColor.copy(alpha = 0.92f),
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
private fun PhaseBadgePill(label: String, done: Boolean, textColor: Color) {
    Surface(
        color = if (done) textColor.copy(alpha = 0.28f) else textColor.copy(alpha = 0.12f),
        shape = RoundedCornerShape(8.dp)
    ) {
        Text(
            text = if (done) "$label ✓" else label,
            style = MaterialTheme.typography.labelSmall,
            color = textColor,
            fontWeight = if (done) FontWeight.ExtraBold else FontWeight.Medium,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
        )
    }
}

@Composable
private fun CourseSteppingStoneNode(
    lesson: CourseLessonNode,
    offsetX: Dp,
    accentColor: Color,
    depthColor: Color,
    isCompleted: Boolean,
    isActiveNext: Boolean,
    onClick: () -> Unit
) {
    val accents = LocalLingoAccents.current
    val nodeIcon: ImageVector = when (lesson.nodeType) {
        LessonNodeType.TEACH_LESSON -> Icons.Default.AutoStories
        LessonNodeType.GUIDED_COURSE -> Icons.Default.School
        LessonNodeType.LISTENING_LAB -> Icons.Default.Headphones
        LessonNodeType.SPEAKING_LAB -> Icons.Default.Mic
        LessonNodeType.GRAMMAR_SPRINT -> Icons.Default.Extension
        LessonNodeType.CERT_CHECKPOINT -> Icons.Default.WorkspacePremium
    }

    val circleBg = when {
        isCompleted -> accents.gold
        isActiveNext -> accentColor
        lesson.nodeType == LessonNodeType.CERT_CHECKPOINT -> accentColor.copy(alpha = 0.85f)
        else -> MaterialTheme.colorScheme.surfaceVariant
    }
    val circleDepth = when {
        isCompleted -> accents.goldDepth
        isActiveNext -> depthColor
        lesson.nodeType == LessonNodeType.CERT_CHECKPOINT -> depthColor
        else -> MaterialTheme.colorScheme.outline
    }
    val iconTint = when {
        isCompleted -> Color(0xFF332200)
        isActiveNext || lesson.nodeType == LessonNodeType.CERT_CHECKPOINT -> Color.White
        else -> MaterialTheme.colorScheme.onSurfaceVariant
    }

    Column(
        modifier = Modifier
            .offset(x = offsetX)
            .clickable(onClick = onClick)
            .testTag("lesson_node_${lesson.lessonId}"),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (isActiveNext) {
            Surface(
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(2.dp, accentColor),
                shadowElevation = 3.dp
            ) {
                Text(
                    text = "START",
                    style = MaterialTheme.typography.labelMedium,
                    color = accentColor,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                )
            }
            Spacer(Modifier.height(4.dp))
        }

        // Tactile 3D circular stepping stone
        Box(
            modifier = Modifier
                .size(if (lesson.nodeType == LessonNodeType.CERT_CHECKPOINT) 80.dp else 72.dp)
                .then(
                    if (isActiveNext) Modifier.border(3.dp, accentColor.copy(alpha = 0.45f), CircleShape)
                    else Modifier
                )
                .padding(3.dp)
                .clip(CircleShape)
                .background(circleDepth)
                .padding(bottom = 6.dp),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(CircleShape)
                    .background(circleBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (isCompleted) Icons.Default.Check else nodeIcon,
                    contentDescription = lesson.title,
                    tint = iconTint,
                    modifier = Modifier.size(30.dp)
                )
            }
        }

        Spacer(Modifier.height(4.dp))
        Text(
            text = lesson.title,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurface,
            fontWeight = if (isActiveNext) FontWeight.Bold else FontWeight.Medium,
            textAlign = TextAlign.Center,
            modifier = Modifier.width(175.dp)
        )
    }
}

@Composable
private fun unitBannerColor(cefrLevel: String): Color {
    val accents = LocalLingoAccents.current
    return when (cefrLevel) {
        "A1" -> MaterialTheme.colorScheme.primary
        "A2" -> MaterialTheme.colorScheme.secondary
        "B1" -> accents.cefrViolet
        "B2" -> accents.gold
        "C1" -> accents.streak
        "C2" -> accents.adminIndigo
        else -> MaterialTheme.colorScheme.primary
    }
}

@Composable
private fun unitBannerDepthColor(cefrLevel: String): Color {
    val accents = LocalLingoAccents.current
    return when (cefrLevel) {
        "A1" -> accents.primaryDepth
        "A2" -> accents.secondaryDepth
        "B1" -> accents.cefrVioletDepth
        "B2" -> accents.goldDepth
        "C1" -> Color(0xFFC2410C)
        "C2" -> Color(0xFF312E81)
        else -> accents.primaryDepth
    }
}

@Composable
private fun CourseBannerCard(
    title: String,
    subtitle: String,
    drawableRes: Int,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .height(112.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(
            width = if (selected) 3.dp else 1.dp,
            color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
        )
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = drawableRes),
                contentDescription = "$title flagship course artwork",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(Color(0x22000000), Color(0xCC0D1B14))
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(12.dp)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = if (selected) "$subtitle • Active" else subtitle,
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White.copy(alpha = 0.9f)
                )
            }
        }
    }
}
