package com.class1english.engine

import com.class1english.domain.model.Class1EnglishLevel
import com.class1english.domain.model.Difficulty
import com.class1english.domain.model.EngineMode
import com.class1english.domain.model.EnglishLessonItem
import com.class1english.domain.model.EnglishLessonType
import com.class1english.domain.model.GenerationProfile
import kotlin.random.Random

object Class1EnglishGenerator {

    private data class LevelSpec(
        val lessonType: EnglishLessonType,
        val mode: EngineMode
    )

    private val campaignSchedule: List<LevelSpec> = listOf(
        LevelSpec(EnglishLessonType.ALPHABET, EngineMode.FLASHCARD),
        LevelSpec(EnglishLessonType.PHONICS, EngineMode.FLASHCARD),
        LevelSpec(EnglishLessonType.PHONICS, EngineMode.SPELL),
        LevelSpec(EnglishLessonType.SIGHT_WORDS, EngineMode.FLASHCARD),
        LevelSpec(EnglishLessonType.SENTENCES, EngineMode.READ),
        LevelSpec(EnglishLessonType.PHONICS, EngineMode.QUIZ),
        LevelSpec(EnglishLessonType.ALPHABET, EngineMode.QUIZ),
        LevelSpec(EnglishLessonType.SIGHT_WORDS, EngineMode.QUIZ),
        LevelSpec(EnglishLessonType.PHONICS, EngineMode.SPELL),
        LevelSpec(EnglishLessonType.SENTENCES, EngineMode.READ),
        LevelSpec(EnglishLessonType.PICTURE_MATCH, EngineMode.QUIZ),
        LevelSpec(EnglishLessonType.SIGHT_WORDS, EngineMode.READ),
        LevelSpec(EnglishLessonType.PHONICS, EngineMode.FLASHCARD),
        LevelSpec(EnglishLessonType.SENTENCES, EngineMode.QUIZ),
        LevelSpec(EnglishLessonType.ALPHABET, EngineMode.READ),
        LevelSpec(EnglishLessonType.SIGHT_WORDS, EngineMode.QUIZ),
        LevelSpec(EnglishLessonType.PHONICS, EngineMode.QUIZ),
        LevelSpec(EnglishLessonType.SENTENCES, EngineMode.READ),
        LevelSpec(EnglishLessonType.PHONICS, EngineMode.SPELL),
        LevelSpec(EnglishLessonType.SIGHT_WORDS, EngineMode.FLASHCARD),
        LevelSpec(EnglishLessonType.ALPHABET, EngineMode.QUIZ),
        LevelSpec(EnglishLessonType.SENTENCES, EngineMode.QUIZ),
        LevelSpec(EnglishLessonType.PICTURE_MATCH, EngineMode.QUIZ),
        LevelSpec(EnglishLessonType.SIGHT_WORDS, EngineMode.QUIZ)
    )

    fun generate(
        seed: Long,
        levelNumber: Int,
        difficulty: Difficulty,
        generationProfile: GenerationProfile = GenerationProfile()
    ): Class1EnglishLevel {
        val random = Random(seed)
        val specIndex = (levelNumber - 1 + generationProfile.lessonSpreadModifier)
            .mod(campaignSchedule.size)
            .let { if (it < 0) it + campaignSchedule.size else it }
        val spec = campaignSchedule[specIndex]
        val itemCount = itemCountFor(difficulty, spec.mode)
        val items = selectItems(seed, spec.lessonType, spec.mode, itemCount, random)
        return Class1EnglishLevel(
            seed = seed,
            levelNumber = levelNumber,
            difficulty = difficulty,
            lessonType = spec.lessonType,
            mode = spec.mode,
            items = items,
            isEndless = difficulty == Difficulty.ENDLESS
        )
    }

    fun generateForChallenge(
        seed: Long,
        levelNumber: Int,
        difficulty: Difficulty
    ): Class1EnglishLevel = generate(seed, levelNumber, difficulty)

    fun generateMultiplayer(
        seed: Long,
        levelNumber: Int,
        difficulty: Difficulty
    ): Class1EnglishLevel {
        val quizSpecs = campaignSchedule.filter { it.mode == EngineMode.QUIZ || it.mode == EngineMode.SPELL }
        val random = Random(seed)
        val spec = quizSpecs[random.nextInt(quizSpecs.size)]
        val items = selectItems(seed, spec.lessonType, spec.mode, Class1EnglishLevel.CAMPAIGN_ITEMS, random)
        return Class1EnglishLevel(
            seed = seed,
            levelNumber = levelNumber,
            difficulty = difficulty,
            lessonType = spec.lessonType,
            mode = if (spec.mode == EngineMode.SPELL) EngineMode.QUIZ else spec.mode,
            items = items
        )
    }

    fun seedFromLevelNumber(levelNumber: Int, difficulty: Difficulty): Long {
        val difficultyOffset = difficulty.ordinal * 100_000L
        return levelNumber.toLong() * 9973L + difficultyOffset + 42L
    }

    fun formatShareText(seed: Long, levelNumber: Int, difficulty: Difficulty): String =
        "Class 1 English\nSeed: $seed\nLevel: $levelNumber\nDifficulty: ${difficulty.name}"

    fun selectItems(
        seed: Long,
        lessonType: EnglishLessonType,
        mode: EngineMode,
        count: Int,
        random: Random = Random(seed)
    ): List<EnglishLessonItem> {
        val pool = EnglishLessonBank.itemsFor(lessonType, mode)
        if (pool.isEmpty()) return emptyList()
        val shuffled = pool.shuffled(random)
        val selected = shuffled.take(count.coerceAtMost(shuffled.size))
        return selected.map { shuffleOptions(it, random.nextLong()) }
    }

    fun shuffleOptions(item: EnglishLessonItem, shuffleSeed: Long): EnglishLessonItem {
        if (item.options.size != Class1EnglishLevel.OPTIONS_PER_QUESTION) return item
        val random = Random(shuffleSeed)
        val indices = item.options.indices.shuffled(random)
        val shuffledOptions = indices.map { item.options[it] }
        val newCorrectIndex = indices.indexOf(item.correctIndex)
        return item.copy(options = shuffledOptions, correctIndex = newCorrectIndex)
    }

    private fun itemCountFor(difficulty: Difficulty, mode: EngineMode): Int = when (mode) {
        EngineMode.FLASHCARD, EngineMode.READ -> when (difficulty) {
            Difficulty.BEGINNER -> 4
            Difficulty.EASY -> 5
            Difficulty.MEDIUM, Difficulty.HARD -> 6
            else -> 5
        }
        EngineMode.SPELL, EngineMode.QUIZ -> Class1EnglishLevel.CAMPAIGN_ITEMS
    }
}
