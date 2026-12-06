package com.example.data

object CurriculumCatalog {

    val allCefrLevels = listOf("A1", "A2", "B1", "B2", "C1", "C2")

    val starterGermanWords = listOf(
        "Hallo", "Guten Tag", "Danke", "Bitte", "Ja", "Nein", "Wasser", "Kaffee", "Ich heiße"
    )

    val starterFrenchWords = listOf(
        "Bonjour", "Merci", "S'il vous plaît", "Oui", "Non", "Eau", "Café", "Je m'appelle"
    )

    val germanUnits: List<CefrUnit> = GermanCurriculumPart1.units + GermanCurriculumPart2.units

    val frenchUnits: List<CefrUnit> = FrenchCurriculumPart1.units + FrenchCurriculumPart2.units

    fun unitsForCourse(courseId: String): List<CefrUnit> =
        if (courseId == "french") frenchUnits else germanUnits

    fun allUnits(): List<CefrUnit> = germanUnits + frenchUnits

    fun allLessonsForCourse(courseId: String): List<CourseLessonNode> =
        unitsForCourse(courseId).flatMap { it.lessons }

    fun findUnit(unitId: String): CefrUnit? = allUnits().firstOrNull { it.id == unitId }

    fun isUnitCleared(unit: CefrUnit, completedIds: Set<String>): Boolean {
        if (unit.id in completedIds) return true
        if ("${unit.id}_cert" in completedIds) return true
        val doneLessons = unit.lessons.count { it.lessonId in completedIds }
        return doneLessons >= unit.lessons.size
    }

    fun isPhaseCompleted(unit: CefrUnit, phase: LearningPhase, completedIds: Set<String>): Boolean {
        if (unit.id in completedIds) return true
        val phaseLessons = unit.lessons.filter { it.nodeType.phase == phase }
        if (phaseLessons.isEmpty()) return false
        return phaseLessons.all { it.lessonId in completedIds }
    }

    fun isCefrLevelCleared(courseId: String, level: String, completedIds: Set<String>): Boolean {
        val tierUnits = unitsForCourse(courseId).filter { it.cefrLevel == level }
        return tierUnits.isNotEmpty() && tierUnits.all { isUnitCleared(it, completedIds) }
    }

    fun completedLessonCountForCourse(completedIds: List<String>, courseId: String): Int {
        val set = completedIds.toSet()
        return unitsForCourse(courseId).sumOf { unit ->
            if (unit.id in set) {
                unit.lessons.size
            } else {
                unit.lessons.count { it.lessonId in set }
            }
        }
    }

    fun nextLessonForCourse(account: UserAccount, courseId: String): Pair<CefrUnit, CourseLessonNode> {
        val completed = account.completedLessonIds.toSet()
        val units = unitsForCourse(courseId)
        for (unit in units) {
            if (unit.id in completed) continue
            val next = unit.lessons.firstOrNull { it.lessonId !in completed }
            if (next != null) return unit to next
        }
        val firstUnit = units.first()
        return firstUnit to firstUnit.lessons.first()
    }

    fun courseDisplayName(courseId: String): String =
        if (courseId == "french") "French (DELF / DALF)" else "German (Goethe / TestDaF)"

    fun officialCertificationForLevel(courseId: String, cefrLevel: String): String {
        return if (courseId == "french") {
            when (cefrLevel) {
                "A1" -> "DELF A1 • Foundations & Survival"
                "A2" -> "DELF A2 • Everyday Narration & Fluency"
                "B1" -> "DELF B1 • Independent Argument & Citizenship"
                "B2" -> "DELF B2 • Formal Persuasion & University Entry"
                "C1" -> "DALF C1 • Academic Synthèse & Exposé"
                else -> "DALF C2 • Executive Dossier & Maîtrise"
            }
        } else {
            when (cefrLevel) {
                "A1" -> "Goethe A1: Start Deutsch 1 • Foundations"
                "A2" -> "Goethe-Zertifikat A2 • Logistics & Narration"
                "B1" -> "Goethe / telc B1 • Clauses, Passive & Defense"
                "B2" -> "Goethe-Zertifikat B2 • Policy Debate & Business"
                "C1" -> "Goethe C1 / TestDaF • Nominalstil & Research"
                else -> "Goethe C2: GDS • Konjunktiv I & Rhetoric"
            }
        }
    }

    fun computedCefrLevel(account: UserAccount, courseId: String): String {
        val units = unitsForCourse(courseId)
        val completed = account.completedLessonIds.toSet()
        return when {
            units.any { it.cefrLevel == "C2" && isUnitCleared(it, completed) } -> "C2"
            units.any { it.cefrLevel == "C1" && isUnitCleared(it, completed) } -> "C1"
            units.any { it.cefrLevel == "B2" && isUnitCleared(it, completed) } -> "B2"
            units.any { it.cefrLevel == "B1" && isUnitCleared(it, completed) } -> "B1"
            units.any { it.cefrLevel == "A2" && isUnitCleared(it, completed) } -> "A2"
            else -> "A1"
        }
    }

    val milestones: List<MilestonePrize> = listOf(
        MilestonePrize(
            id = "ms_first_sprint",
            title = "First Classroom Done",
            requirement = "Complete 1 Teach or Practice lesson",
            energyReward = 3L,
            xpBonus = 50L,
            predicate = { it.completedLessonIds.isNotEmpty() || it.totalXp >= 50L }
        ),
        MilestonePrize(
            id = "ms_vocab_builder",
            title = "Lexicon Builder",
            requirement = "Master 15+ words in German or French",
            energyReward = 4L,
            xpBonus = 75L,
            predicate = { it.knownWordsGerman.size >= 15 || it.knownWordsFrench.size >= 15 }
        ),
        MilestonePrize(
            id = "ms_streak_spark",
            title = "Streak Igniter",
            requirement = "Reach a 3-day learning streak",
            energyReward = 5L,
            xpBonus = 100L,
            predicate = { it.streakDays >= 3L || it.longestStreak >= 3L }
        ),
        MilestonePrize(
            id = "ms_xp_champion",
            title = "CEFR Speedrunner",
            requirement = "Earn 300+ total XP",
            energyReward = 6L,
            xpBonus = 150L,
            predicate = { it.totalXp >= 300L }
        ),
        MilestonePrize(
            id = "ms_polyglot",
            title = "Bilingual Trailblazer",
            requirement = "Complete lessons in both German & French",
            energyReward = 8L,
            xpBonus = 200L,
            predicate = { acc ->
                acc.completedLessonIds.any { it.startsWith("de_") } &&
                    acc.completedLessonIds.any { it.startsWith("fr_") }
            }
        ),
        MilestonePrize(
            id = "ms_cert_pass",
            title = "Mock Exam Conqueror",
            requirement = "Pass any official CEFR Mock Exam node",
            energyReward = 8L,
            xpBonus = 250L,
            predicate = { acc ->
                acc.completedLessonIds.any { it.endsWith("_cert") }
            }
        ),
        MilestonePrize(
            id = "ms_c_level_scholar",
            title = "C1/C2 Diploma Candidate",
            requirement = "Complete any C1 or C2 unit lesson",
            energyReward = 10L,
            xpBonus = 300L,
            predicate = { acc ->
                acc.completedLessonIds.any { it.contains("_c1_") || it.contains("_c2_") }
            }
        )
    )
}
