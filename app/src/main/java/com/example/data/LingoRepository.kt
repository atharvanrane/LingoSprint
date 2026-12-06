package com.example.data

import android.content.Context
import com.example.R
import com.example.core.OperationType
import com.example.core.handleFirestoreError
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

class LingoRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth
) {
    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private fun requireUserId(): String =
        auth.currentUser?.uid
            ?: throw IllegalStateException("User must be signed in with Google before accessing Firestore.")

    private fun todayIso(): String =
        SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())

    private fun yesterdayIso(): String {
        val cal = Calendar.getInstance()
        cal.add(Calendar.DAY_OF_YEAR, -1)
        return SimpleDateFormat("yyyy-MM-dd", Locale.US).format(cal.time)
    }

    /**
     * Initializes the user's private account, PII-free public profile, and default German & French enrollments
     * on first Google Sign-In. Bootstrap admin email automatically receives ADMIN role + unlimited energy.
     */
    suspend fun ensureUserInitialized(): Result<Unit> {
        val user = auth.currentUser ?: return Result.failure(IllegalStateException("Not signed in"))
        val uid = user.uid
        val userPath = "users/$uid"
        return try {
            val userRef = db.collection("users").document(uid)
            val existing = userRef.get().await()
            val email = user.email?.takeIf { it.length in 3..160 } ?: "$uid@lingosprint.app"
            val displayName = (user.displayName?.takeIf { it.isNotBlank() } ?: email.substringBefore("@")).take(60)
            val isBootstrapAdmin = email.equals(BOOTSTRAP_ADMIN_EMAIL, ignoreCase = true) && user.isEmailVerified

            if (!existing.exists()) {
                val payload = mapOf(
                    "userId" to uid,
                    "email" to email,
                    "displayName" to displayName,
                    "role" to if (isBootstrapAdmin) "ADMIN" else "LEARNER",
                    "banned" to false,
                    "energy" to if (isBootstrapAdmin) 999L else 5L,
                    "maxEnergy" to 5L,
                    "unlimitedEnergy" to isBootstrapAdmin,
                    "streakDays" to 1L,
                    "longestStreak" to 1L,
                    "totalXp" to 0L,
                    "activeCourseId" to "german",
                    "completedLessonIds" to emptyList<String>(),
                    "knownWordsGerman" to CurriculumCatalog.starterGermanWords,
                    "knownWordsFrench" to CurriculumCatalog.starterFrenchWords,
                    "claimedMilestones" to emptyList<String>(),
                    "featureAiTutor" to true,
                    "featureSpeaking" to true,
                    "featureListening" to true,
                    "featureGames" to true,
                    "featureSocial" to true,
                    "featureLeaderboard" to true,
                    "featureTranslator" to true,
                    "remindersEnabled" to true,
                    "reminderHour" to 19L,
                    "lastActiveDate" to todayIso(),
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                userRef.set(payload).await()
            } else if (isBootstrapAdmin) {
                val role = existing.getString("role")
                val unlimited = existing.getBoolean("unlimitedEnergy") ?: false
                if (role != "ADMIN" || !unlimited) {
                    userRef.update(
                        mapOf(
                            "role" to "ADMIN",
                            "unlimitedEnergy" to true,
                            "energy" to 999L,
                            "updatedAt" to FieldValue.serverTimestamp()
                        )
                    ).await()
                }
            }

            // Ensure PII-free public profile exists for leaderboard & friend discovery
            val publicRef = db.collection("public_profiles").document(uid)
            if (!publicRef.get().await().exists()) {
                val pubPayload = mapOf(
                    "userId" to uid,
                    "displayName" to displayName,
                    "activeCourseId" to "german",
                    "cefrLevel" to "A1",
                    "totalXp" to 0L,
                    "streakDays" to 1L,
                    "discoverable" to true,
                    "banned" to false,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                publicRef.set(pubPayload).await()
            }

            // Ensure flagship German enrollment exists by default
            val germanRef = userRef.collection("enrollments").document("german")
            if (!germanRef.get().await().exists()) {
                val defaultExamMillis = System.currentTimeMillis() + 60L * 24L * 60L * 60L * 1000L
                germanRef.set(
                    mapOf(
                        "courseId" to "german",
                        "currentCefr" to "A1",
                        "targetCefr" to "B1",
                        "examDateMillis" to defaultExamMillis,
                        "dailyGoalXp" to 80L,
                        "lessonsCompleted" to 0L,
                        "totalLessons" to CurriculumCatalog.allLessonsForCourse("german").size.toLong(),
                        "accuracyPercent" to 100L,
                        "active" to true,
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }

            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, userPath)
            Result.failure(e)
        }
    }

    fun observeUserAccount(userId: String): Flow<UserAccount?> = flow {
        val path = "users/$userId"
        emitAll(
            db.collection("users").document(userId)
                .snapshots()
                .map { snapshot ->
                    if (snapshot.exists()) {
                        snapshot.toObject(UserAccount::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                    } else null
                }
                .catch { error -> logFlowErrorIfSignedIn(error, OperationType.GET, path, userId); throw error }
        )
    }

    fun observeEnrollments(userId: String): Flow<List<CourseEnrollment>> = flow {
        val path = "users/$userId/enrollments"
        emitAll(
            db.collection("users").document(userId).collection("enrollments")
                .snapshots()
                .map { snap -> snap.toObjects(CourseEnrollment::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE) }
                .catch { error -> logFlowErrorIfSignedIn(error, OperationType.LIST, path, userId); throw error }
        )
    }

    fun observeLeaderboard(userId: String): Flow<List<PublicProfile>> = flow {
        val path = "public_profiles"
        emitAll(
            db.collection(path)
                .whereEqualTo("discoverable", true)
                .whereEqualTo("banned", false)
                .snapshots()
                .map { snap ->
                    snap.toObjects(PublicProfile::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                        .sortedByDescending { it.totalXp }
                }
                .catch { error -> logFlowErrorIfSignedIn(error, OperationType.LIST, path, userId); throw error }
        )
    }

    fun observeFriendRequests(userId: String): Flow<List<FriendRequest>> = flow {
        val path = "friend_requests"
        emitAll(
            db.collection(path)
                .whereArrayContains("participantUids", userId)
                .snapshots()
                .map { snap -> snap.toObjects(FriendRequest::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE) }
                .catch { error -> logFlowErrorIfSignedIn(error, OperationType.LIST, path, userId); throw error }
        )
    }

    fun observeAnnouncements(userId: String): Flow<List<CourseAnnouncement>> = flow {
        val path = "course_announcements"
        emitAll(
            db.collection(path)
                .whereEqualTo("published", true)
                .snapshots()
                .map { snap ->
                    snap.toObjects(CourseAnnouncement::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                        .sortedByDescending { it.createdAt?.seconds ?: 0L }
                }
                .catch { error -> logFlowErrorIfSignedIn(error, OperationType.LIST, path, userId); throw error }
        )
    }

    /**
     * Admin-only realtime list of all user accounts.
     */
    fun observeAllUsersForAdmin(adminUid: String): Flow<List<UserAccount>> = flow {
        val path = "users"
        emitAll(
            db.collection(path)
                .snapshots()
                .map { snap ->
                    snap.toObjects(UserAccount::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                        .sortedByDescending { it.totalXp }
                }
                .catch { error -> logFlowErrorIfSignedIn(error, OperationType.LIST, path, adminUid); throw error }
        )
    }

    suspend fun recordSessionCompletion(
        account: UserAccount,
        courseId: String,
        unitId: String?,
        xpEarned: Long,
        accuracyPercent: Int,
        newlyLearnedWords: List<String>,
        energyCost: Long = 1L
    ): Result<Unit> {
        val uid = try { requireUserId() } catch (e: Exception) { return Result.failure(e) }
        val userPath = "users/$uid"
        return try {
            val today = todayIso()
            val newStreak = when (account.lastActiveDate) {
                today -> account.streakDays.coerceAtLeast(1L)
                yesterdayIso() -> account.streakDays + 1L
                else -> 1L
            }
            val newLongest = maxOf(account.longestStreak, newStreak)
            val newXp = (account.totalXp + xpEarned).coerceAtMost(10_000_000L)
            val newEnergy = if (account.hasUnlimitedEnergy()) {
                account.energy
            } else {
                (account.energy - energyCost).coerceAtLeast(0L)
            }
            val completedLessons = if (unitId != null && unitId !in account.completedLessonIds) {
                (account.completedLessonIds + unitId).take(200)
            } else {
                account.completedLessonIds
            }
            val updatedGerman = if (courseId == "german") {
                (account.knownWordsGerman + newlyLearnedWords).distinct().take(500)
            } else account.knownWordsGerman
            val updatedFrench = if (courseId == "french") {
                (account.knownWordsFrench + newlyLearnedWords).distinct().take(500)
            } else account.knownWordsFrench

            db.collection("users").document(uid).update(
                mapOf(
                    "totalXp" to newXp,
                    "streakDays" to newStreak,
                    "longestStreak" to newLongest,
                    "energy" to newEnergy,
                    "completedLessonIds" to completedLessons,
                    "knownWordsGerman" to updatedGerman,
                    "knownWordsFrench" to updatedFrench,
                    "lastActiveDate" to today,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()

            val updatedAccountPreview = account.copy(completedLessonIds = completedLessons)
            val newCefr = CurriculumCatalog.computedCefrLevel(updatedAccountPreview, courseId)

            db.collection("public_profiles").document(uid).update(
                mapOf(
                    "totalXp" to newXp,
                    "streakDays" to newStreak,
                    "activeCourseId" to courseId,
                    "cefrLevel" to newCefr,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()

            val totalCourseLessons = CurriculumCatalog.allLessonsForCourse(courseId).size.toLong()
            val completedInCourse = CurriculumCatalog.completedLessonCountForCourse(completedLessons, courseId).toLong()
            val enrollRef = db.collection("users").document(uid).collection("enrollments").document(courseId)
            if (enrollRef.get().await().exists()) {
                enrollRef.update(
                    mapOf(
                        "currentCefr" to newCefr,
                        "lessonsCompleted" to completedInCourse,
                        "totalLessons" to totalCourseLessons,
                        "accuracyPercent" to accuracyPercent.coerceIn(0, 100).toLong(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }

            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, userPath)
            Result.failure(e)
        }
    }

    suspend fun spendEnergyForAiTurn(account: UserAccount): Result<Unit> {
        if (account.hasUnlimitedEnergy()) return Result.success(Unit)
        val uid = try { requireUserId() } catch (e: Exception) { return Result.failure(e) }
        val newEnergy = (account.energy - 1L).coerceAtLeast(0L)
        return try {
            db.collection("users").document(uid).update(
                mapOf(
                    "energy" to newEnergy,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, "users/$uid")
            Result.failure(e)
        }
    }

    suspend fun claimMilestonePrize(account: UserAccount, prize: MilestonePrize): Result<Unit> {
        val uid = try { requireUserId() } catch (e: Exception) { return Result.failure(e) }
        if (prize.id in account.claimedMilestones) return Result.success(Unit)
        return try {
            val newEnergy = if (account.hasUnlimitedEnergy()) {
                account.energy
            } else {
                (account.energy + prize.energyReward).coerceAtMost(999L)
            }
            val newXp = (account.totalXp + prize.xpBonus).coerceAtMost(10_000_000L)
            val claimed = (account.claimedMilestones + prize.id).distinct().take(100)
            db.collection("users").document(uid).update(
                mapOf(
                    "energy" to newEnergy,
                    "totalXp" to newXp,
                    "claimedMilestones" to claimed,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            db.collection("public_profiles").document(uid).update(
                mapOf(
                    "totalXp" to newXp,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, "users/$uid")
            Result.failure(e)
        }
    }

    suspend fun practiceEnergyRecharge(account: UserAccount): Result<Unit> {
        val uid = try { requireUserId() } catch (e: Exception) { return Result.failure(e) }
        if (account.hasUnlimitedEnergy()) return Result.success(Unit)
        return try {
            val refilled = (account.energy + 2L).coerceAtMost(account.maxEnergy.coerceAtLeast(5L))
            db.collection("users").document(uid).update(
                mapOf(
                    "energy" to refilled,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, "users/$uid")
            Result.failure(e)
        }
    }

    suspend fun switchActiveCourse(account: UserAccount, courseId: String): Result<Unit> {
        require(courseId == "german" || courseId == "french")
        val uid = try { requireUserId() } catch (e: Exception) { return Result.failure(e) }
        return try {
            db.collection("users").document(uid).update(
                mapOf(
                    "activeCourseId" to courseId,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            val cefr = CurriculumCatalog.computedCefrLevel(account, courseId)
            db.collection("public_profiles").document(uid).update(
                mapOf(
                    "activeCourseId" to courseId,
                    "cefrLevel" to cefr,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            ensureEnrollment(uid, courseId, cefr)
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, "users/$uid")
            Result.failure(e)
        }
    }

    suspend fun upsertCourseEnrollment(
        courseId: String,
        targetCefr: String,
        examDateMillis: Long,
        dailyGoalXp: Long,
        active: Boolean
    ): Result<Unit> {
        val uid = try { requireUserId() } catch (e: Exception) { return Result.failure(e) }
        val path = "users/$uid/enrollments/$courseId"
        return try {
            val ref = db.collection("users").document(uid).collection("enrollments").document(courseId)
            val snap = ref.get().await()
            val totalLessons = CurriculumCatalog.allLessonsForCourse(courseId).size.toLong()
            if (snap.exists()) {
                ref.update(
                    mapOf(
                        "targetCefr" to targetCefr,
                        "examDateMillis" to examDateMillis.coerceIn(0L, 4102444800000L),
                        "dailyGoalXp" to dailyGoalXp.coerceIn(10L, 1000L),
                        "active" to active,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                ref.set(
                    mapOf(
                        "courseId" to courseId,
                        "currentCefr" to "A1",
                        "targetCefr" to targetCefr,
                        "examDateMillis" to examDateMillis.coerceIn(0L, 4102444800000L),
                        "dailyGoalXp" to dailyGoalXp.coerceIn(10L, 1000L),
                        "lessonsCompleted" to 0L,
                        "totalLessons" to totalLessons,
                        "accuracyPercent" to 100L,
                        "active" to active,
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    private suspend fun ensureEnrollment(uid: String, courseId: String, currentCefr: String) {
        val ref = db.collection("users").document(uid).collection("enrollments").document(courseId)
        if (!ref.get().await().exists()) {
            val defaultExam = System.currentTimeMillis() + 75L * 24L * 60L * 60L * 1000L
            ref.set(
                mapOf(
                    "courseId" to courseId,
                    "currentCefr" to currentCefr,
                    "targetCefr" to "B1",
                    "examDateMillis" to defaultExam,
                    "dailyGoalXp" to 80L,
                    "lessonsCompleted" to 0L,
                    "totalLessons" to CurriculumCatalog.allLessonsForCourse(courseId).size.toLong(),
                    "accuracyPercent" to 100L,
                    "active" to true,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
        }
    }

    suspend fun updateReminderSettings(enabled: Boolean, hour: Int): Result<Unit> {
        val uid = try { requireUserId() } catch (e: Exception) { return Result.failure(e) }
        return try {
            db.collection("users").document(uid).update(
                mapOf(
                    "remindersEnabled" to enabled,
                    "reminderHour" to hour.coerceIn(0, 23).toLong(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, "users/$uid")
            Result.failure(e)
        }
    }

    // --- SOCIAL: FRIENDS & FOLLOW REQUESTS ---
    suspend fun sendFollowRequest(fromAccount: UserAccount, target: PublicProfile): Result<Unit> {
        val uid = try { requireUserId() } catch (e: Exception) { return Result.failure(e) }
        if (uid == target.userId) return Result.failure(IllegalArgumentException("Cannot follow yourself"))
        val requestId = "${uid}_${target.userId}"
        val path = "friend_requests/$requestId"
        return try {
            val payload = mapOf(
                "fromUserId" to uid,
                "fromDisplayName" to fromAccount.displayName.take(60).ifBlank { "Learner" },
                "toUserId" to target.userId,
                "toDisplayName" to target.displayName.take(60).ifBlank { "Learner" },
                "participantUids" to listOf(uid, target.userId),
                "status" to "PENDING",
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            db.collection("friend_requests").document(requestId).set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, path)
            Result.failure(e)
        }
    }

    suspend fun respondToFollowRequest(requestId: String, accept: Boolean): Result<Unit> {
        try { requireUserId() } catch (e: Exception) { return Result.failure(e) }
        val path = "friend_requests/$requestId"
        return try {
            db.collection("friend_requests").document(requestId).update(
                mapOf(
                    "status" to if (accept) "ACCEPTED" else "DECLINED",
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    suspend fun removeFriendRequest(requestId: String): Result<Unit> {
        try { requireUserId() } catch (e: Exception) { return Result.failure(e) }
        val path = "friend_requests/$requestId"
        return try {
            db.collection("friend_requests").document(requestId).delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, path)
            Result.failure(e)
        }
    }

    suspend fun saveLearnedWords(account: UserAccount, courseId: String, words: List<String>): Result<Unit> {
        val uid = try { requireUserId() } catch (e: Exception) { return Result.failure(e) }
        val clean = words.map { it.trim() }.filter { it.isNotBlank() }
        if (clean.isEmpty()) return Result.success(Unit)
        return try {
            val field = if (courseId == "french") "knownWordsFrench" else "knownWordsGerman"
            val merged = (account.knownWordsFor(courseId) + clean).distinct().take(500)
            db.collection("users").document(uid).update(
                mapOf(
                    field to merged,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, "users/$uid")
            Result.failure(e)
        }
    }

    // --- ADMIN ACCOUNT MANAGEMENT ---
    suspend fun adminUpdateFeatureFlag(targetUid: String, fieldName: String, enabled: Boolean): Result<Unit> {
        try { requireUserId() } catch (e: Exception) { return Result.failure(e) }
        val allowed = setOf(
            "featureAiTutor", "featureSpeaking", "featureListening",
            "featureGames", "featureSocial", "featureLeaderboard", "featureTranslator", "unlimitedEnergy"
        )
        if (fieldName !in allowed) return Result.failure(IllegalArgumentException("Unsupported flag $fieldName"))
        val path = "users/$targetUid"
        return try {
            db.collection("users").document(targetUid).update(
                mapOf(
                    fieldName to enabled,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    suspend fun adminSetBanStatus(targetUid: String, banned: Boolean, reason: String): Result<Unit> {
        try { requireUserId() } catch (e: Exception) { return Result.failure(e) }
        val path = "users/$targetUid"
        return try {
            val cleanReason = reason.trim().take(240)
            db.collection("users").document(targetUid).update(
                mapOf(
                    "banned" to banned,
                    "banReason" to if (banned) cleanReason.ifBlank { "Violation of community guidelines" } else "",
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            val pubRef = db.collection("public_profiles").document(targetUid)
            if (pubRef.get().await().exists()) {
                pubRef.update(
                    mapOf(
                        "banned" to banned,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    suspend fun adminGrantEnergy(targetUid: String, currentEnergy: Long, delta: Long): Result<Unit> {
        try { requireUserId() } catch (e: Exception) { return Result.failure(e) }
        val path = "users/$targetUid"
        return try {
            val next = (currentEnergy + delta).coerceIn(0L, 999L)
            db.collection("users").document(targetUid).update(
                mapOf(
                    "energy" to next,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    suspend fun adminPublishAnnouncement(
        courseId: String,
        title: String,
        message: String,
        category: String
    ): Result<Unit> {
        val adminUid = try { requireUserId() } catch (e: Exception) { return Result.failure(e) }
        val cleanTitle = title.trim().take(100)
        val cleanMessage = message.trim().take(600)
        if (cleanTitle.isBlank() || cleanMessage.isBlank()) {
            return Result.failure(IllegalArgumentException("Title and message are required."))
        }
        val docRef = db.collection("course_announcements").document()
        return try {
            docRef.set(
                mapOf(
                    "courseId" to courseId,
                    "title" to cleanTitle,
                    "message" to cleanMessage,
                    "category" to category,
                    "published" to true,
                    "createdBy" to adminUid,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docRef.path)
            Result.failure(e)
        }
    }

    private fun logFlowErrorIfSignedIn(
        error: Throwable,
        op: OperationType,
        path: String,
        uid: String
    ) {
        val firestoreError = generateSequence(error) { it.cause }
            .filterIsInstance<FirebaseFirestoreException>()
            .firstOrNull()
        if (firestoreError == null && error is CancellationException) return
        val exceptionToLog = firestoreError ?: (error as? Exception)
        if (exceptionToLog != null && auth.currentUser?.uid == uid) {
            handleFirestoreError(exceptionToLog, op, path)
        }
    }
}
