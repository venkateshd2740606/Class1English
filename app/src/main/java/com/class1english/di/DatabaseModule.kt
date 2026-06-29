package com.class1english.di

import android.content.Context
import androidx.room.Room
import com.class1english.data.local.database.Class1EnglishDatabase
import com.class1english.data.local.database.dao.AchievementDao
import com.class1english.data.local.database.dao.ChallengeDao
import com.class1english.data.local.database.dao.EconomyDao
import com.class1english.data.local.database.dao.GameDao
import com.class1english.data.local.database.dao.ProfileDao
import com.class1english.data.local.database.dao.StatsDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): Class1EnglishDatabase =
        Room.databaseBuilder(context, Class1EnglishDatabase::class.java, "class1english.db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides fun provideGameDao(db: Class1EnglishDatabase): GameDao = db.gameDao()
    @Provides fun provideStatsDao(db: Class1EnglishDatabase): StatsDao = db.statsDao()
    @Provides fun provideAchievementDao(db: Class1EnglishDatabase): AchievementDao = db.achievementDao()
    @Provides fun provideChallengeDao(db: Class1EnglishDatabase): ChallengeDao = db.challengeDao()
    @Provides fun provideEconomyDao(db: Class1EnglishDatabase): EconomyDao = db.economyDao()
    @Provides fun provideProfileDao(db: Class1EnglishDatabase): ProfileDao = db.profileDao()
}
