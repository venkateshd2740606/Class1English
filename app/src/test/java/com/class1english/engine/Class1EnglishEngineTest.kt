package com.class1english.engine

import com.class1english.domain.model.Difficulty
import com.class1english.domain.model.EngineMode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class Class1EnglishEngineTest {

    @Test
    fun tutorialLevel_isValid() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        assertTrue(Class1EnglishEngine.validateLevel(level))
    }

    @Test
    fun submitAnswer_correctAnswer_increasesScoreAndStreak() {
        val level = TutorialLevels.getTutorialLevel(2)!!
        val game = Class1EnglishEngine.createInitialGame(level)
        val item = game.currentItem!!
        val updated = Class1EnglishEngine.submitAnswer(game, item.correctIndex)
        assertEquals(1, updated.score)
        assertEquals(1, updated.streak)
        assertEquals(1, updated.moves)
    }

    @Test
    fun submitAnswer_wrongAnswer_resetsStreak() {
        val level = TutorialLevels.getTutorialLevel(2)!!
        val game = Class1EnglishEngine.createInitialGame(level)
        val item = game.currentItem!!
        val wrongOption = (0 until 4).first { it != item.correctIndex }
        val updated = Class1EnglishEngine.submitAnswer(game, wrongOption)
        assertEquals(0, updated.score)
        assertEquals(0, updated.streak)
    }

    @Test
    fun completeQuiz_marksGameCompleted() {
        val level = TutorialLevels.getTutorialLevel(4)!!
        var game = Class1EnglishEngine.createInitialGame(level)
        repeat(level.items.size) {
            val item = game.currentItem!!
            game = Class1EnglishEngine.submitAnswer(game, item.correctIndex)
            game = Class1EnglishEngine.advanceQuiz(game)
        }
        assertTrue(game.isCompleted)
        assertEquals(level.items.size, game.score)
    }

    @Test
    fun generatedLevel_isValid() {
        val level = Class1EnglishGenerator.generate(12345L, 1, Difficulty.EASY)
        assertTrue(Class1EnglishEngine.validateLevel(level))
        assertTrue(level.items.isNotEmpty())
    }

    @Test
    fun generator_sameSeed_producesSameItems() {
        val a = Class1EnglishGenerator.generate(999L, 5, Difficulty.MEDIUM)
        val b = Class1EnglishGenerator.generate(999L, 5, Difficulty.MEDIUM)
        assertEquals(a.items.map { it.id }, b.items.map { it.id })
    }

    @Test
    fun applyHint_eliminatesWrongOption() {
        val level = Class1EnglishGenerator.generate(42L, 1, Difficulty.EASY)
        if (level.mode != EngineMode.QUIZ && level.mode != EngineMode.SPELL) return
        val game = Class1EnglishEngine.createInitialGame(level)
        assertTrue(Class1EnglishEngine.canApplyHint(game))
        val updated = Class1EnglishEngine.applyHint(game)
        assertEquals(1, updated.hintsUsed)
        val eliminated = updated.eliminatedOptions[updated.currentItemIndex]
        assertEquals(1, eliminated.size)
        val item = updated.currentItem!!
        assertFalse(eliminated.contains(item.correctIndex))
    }

    @Test
    fun flashcardMode_completesAfterViewingAll() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        assertEquals(EngineMode.FLASHCARD, level.mode)
        var game = Class1EnglishEngine.createInitialGame(level)
        repeat(level.items.size - 1) {
            game = Class1EnglishEngine.nextItem(game)
        }
        game = Class1EnglishEngine.nextItem(game)
        assertTrue(game.isCompleted)
    }

    @Test
    fun readMode_completesAfterViewingAll() {
        val level = TutorialLevels.getTutorialLevel(3)!!
        assertEquals(EngineMode.READ, level.mode)
        var game = Class1EnglishEngine.createInitialGame(level)
        repeat(level.items.size - 1) {
            game = Class1EnglishEngine.nextItem(game)
        }
        game = Class1EnglishEngine.nextItem(game)
        assertTrue(game.isCompleted)
    }

    @Test
    fun p2pMoveFormat_roundTrips() {
        val payload = Class1EnglishEngine.formatP2PMove(2, 3)
        assertEquals("answer:2:3", payload)
        val parsed = Class1EnglishEngine.parseP2PMove(payload)
        assertNotNull(parsed)
        assertEquals(2, parsed!!.first)
        assertEquals(3, parsed.second)
    }

    @Test
    fun lessonBank_hasTwentyPlusItems() {
        assertTrue(EnglishLessonBank.allItems().size >= 20)
    }

    @Test
    fun campaign_has24Levels() {
        assertTrue(Class1EnglishGenerator.generate(1L, 1, Difficulty.EASY).levelNumber == 1)
        assertTrue(Class1EnglishGenerator.generate(1L, 24, Difficulty.EASY).levelNumber == 24)
    }

    @Test
    fun tutorial_hasFiveLevels() {
        assertEquals(5, TutorialLevels.all.size)
    }
}
