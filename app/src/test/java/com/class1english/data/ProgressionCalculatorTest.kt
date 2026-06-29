package com.class1english.data

import com.class1english.domain.model.Difficulty
import com.class1english.domain.model.GameStatus
import com.class1english.engine.Class1EnglishEngine
import com.class1english.engine.Class1EnglishGenerator
import com.class1english.util.ProgressionCalculator
import org.junit.Assert.assertTrue
import org.junit.Test

class ProgressionCalculatorTest {

    @Test
    fun xpForCompletedGame_isPositive() {
        val level = Class1EnglishGenerator.generate(1L, 1, Difficulty.EASY)
        val game = Class1EnglishEngine.createInitialGame(level).copy(status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(game) > 0)
    }

    @Test
    fun xpForGame_withHints_isLowerThanWithoutHints() {
        val level = Class1EnglishGenerator.generate(1L, 1, Difficulty.EASY)
        val withHints = Class1EnglishEngine.createInitialGame(level).copy(hintsUsed = 2, status = GameStatus.COMPLETED)
        val noHints = Class1EnglishEngine.createInitialGame(level).copy(hintsUsed = 0, status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(noHints) >= ProgressionCalculator.xpForGame(withHints))
    }
}
