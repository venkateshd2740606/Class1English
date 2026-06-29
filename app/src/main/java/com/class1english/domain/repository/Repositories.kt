package com.class1english.domain.repository

import com.class1english.domain.model.Achievement
import com.class1english.domain.model.ChallengeRecord
import com.class1english.domain.model.ChallengeType
import com.class1english.domain.model.Class1EnglishGame
import com.class1english.domain.model.Class1EnglishLevel
import com.class1english.domain.model.Difficulty
import com.class1english.domain.model.EconomyState
import com.class1english.domain.model.PuzzleProfile
import com.class1english.domain.model.UserStats
import kotlinx.coroutines.flow.Flow

interface GameRepository {
    suspend fun createNewGame(difficulty: Difficulty, levelNumber: Int): Class1EnglishGame
    suspend fun createGameFromSeed(seed: Long, levelNumber: Int, difficulty: Difficulty): Class1EnglishGame
    suspend fun createTutorialGame(tutorialIndex: Int): Class1EnglishGame?
    suspend fun createEndlessGame(wave: Int): Class1EnglishGame
    suspend fun saveGame(game: Class1EnglishGame): Long
    suspend fun getGame(gameId: Long): Class1EnglishGame?
    suspend fun getInProgressGame(): Class1EnglishGame?
    fun observeInProgressGame(): Flow<Class1EnglishGame?>
    suspend fun completeGame(game: Class1EnglishGame): Class1EnglishGame
    suspend fun abandonGame(gameId: Long)
    suspend fun getLevel(seed: Long, levelNumber: Int, difficulty: Difficulty): Class1EnglishLevel
}

interface ChallengeRepository {
    suspend fun getChallenge(type: ChallengeType, key: String): ChallengeRecord?
    suspend fun createChallenge(type: ChallengeType, key: String, difficulty: Difficulty): ChallengeRecord
    suspend fun resolveActiveChallenge(type: ChallengeType): ChallengeRecord
    fun observeActiveChallenge(type: ChallengeType): Flow<ChallengeRecord?>
    suspend fun completeChallenge(record: ChallengeRecord, timeSeconds: Long, moves: Int): ChallengeRecord
    fun observeChallengeHistory(type: ChallengeType): Flow<List<ChallengeRecord>>
    suspend fun getCurrentStreak(type: ChallengeType): Int
    suspend fun getChallengeGame(record: ChallengeRecord): Class1EnglishGame
}

interface ProgressionRepository {
    fun observeStats(): Flow<UserStats>
    suspend fun getStats(): UserStats
    suspend fun updateStatsAfterGame(game: Class1EnglishGame)
    suspend fun grantChallengeRewards(rewardCoins: Int, rewardXp: Int)
    fun observePuzzleProfile(): Flow<PuzzleProfile>
    suspend fun getPuzzleProfile(): PuzzleProfile
    fun observeAchievements(): Flow<List<Achievement>>
    suspend fun checkAndUnlockAchievements(
        game: Class1EnglishGame,
        sameDevicePlayed: Boolean = false
    ): List<Achievement>
    fun observeEconomy(): Flow<EconomyState>
    suspend fun getEconomy(): EconomyState
    suspend fun spendCoins(amount: Int): Boolean
    suspend fun earnCoins(amount: Int)
    suspend fun unlockTheme(themeId: String): Boolean
}

interface PreferencesRepository {
    fun getUserPreferences(): Flow<com.class1english.domain.model.UserPreferences>
    suspend fun updatePreferences(transform: (com.class1english.domain.model.UserPreferences) -> com.class1english.domain.model.UserPreferences)
    suspend fun getCampaignLevel(difficulty: Difficulty): Int
    suspend fun advanceCampaignLevel(difficulty: Difficulty): Int
}
