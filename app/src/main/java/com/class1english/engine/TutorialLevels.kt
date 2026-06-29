package com.class1english.engine

import com.class1english.domain.model.Class1EnglishLevel
import com.class1english.domain.model.Difficulty
import com.class1english.domain.model.EngineMode
import com.class1english.domain.model.EnglishLessonType

object TutorialLevels {

    val all: List<Class1EnglishLevel> = listOf(
        level1AlphabetFlashcard(),
        level2PhonicsFlashcard(),
        level3PhonicsSpell(),
        level4SentencesRead(),
        level5ComprehensionQuiz()
    )

    fun getTutorialLevel(index: Int): Class1EnglishLevel? = all.getOrNull(index)

    private fun level1AlphabetFlashcard(): Class1EnglishLevel = Class1EnglishLevel(
        seed = 1,
        levelNumber = 1,
        difficulty = Difficulty.BEGINNER,
        lessonType = EnglishLessonType.ALPHABET,
        mode = EngineMode.FLASHCARD,
        isTutorial = true,
        items = EnglishLessonBank.alphabetFlashcards.take(5)
    )

    private fun level2PhonicsFlashcard(): Class1EnglishLevel = Class1EnglishLevel(
        seed = 2,
        levelNumber = 2,
        difficulty = Difficulty.BEGINNER,
        lessonType = EnglishLessonType.PHONICS,
        mode = EngineMode.FLASHCARD,
        isTutorial = true,
        items = EnglishLessonBank.phonicsFlashcards.take(4)
    )

    private fun level3PhonicsSpell(): Class1EnglishLevel = Class1EnglishLevel(
        seed = 3,
        levelNumber = 3,
        difficulty = Difficulty.EASY,
        lessonType = EnglishLessonType.PHONICS,
        mode = EngineMode.SPELL,
        isTutorial = true,
        items = EnglishLessonBank.phonicsSpellItems.take(4)
    )

    private fun level4SentencesRead(): Class1EnglishLevel = Class1EnglishLevel(
        seed = 4,
        levelNumber = 4,
        difficulty = Difficulty.EASY,
        lessonType = EnglishLessonType.SENTENCES,
        mode = EngineMode.READ,
        isTutorial = true,
        items = EnglishLessonBank.sentenceReadItems.take(4)
    )

    private fun level5ComprehensionQuiz(): Class1EnglishLevel = Class1EnglishLevel(
        seed = 5,
        levelNumber = 5,
        difficulty = Difficulty.MEDIUM,
        lessonType = EnglishLessonType.SENTENCES,
        mode = EngineMode.QUIZ,
        isTutorial = true,
        items = EnglishLessonBank.sentenceQuiz.take(5)
    )
}
