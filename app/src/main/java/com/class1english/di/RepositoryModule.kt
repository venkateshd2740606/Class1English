package com.class1english.di

import com.class1english.data.repository.ChallengeRepositoryImpl
import com.class1english.data.repository.GameRepositoryImpl
import com.class1english.data.repository.PreferencesRepositoryImpl
import com.class1english.data.repository.ProgressionRepositoryImpl
import com.class1english.domain.repository.ChallengeRepository
import com.class1english.domain.repository.GameRepository
import com.class1english.domain.repository.PreferencesRepository
import com.class1english.domain.repository.ProgressionRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds @Singleton abstract fun bindGameRepository(impl: GameRepositoryImpl): GameRepository
    @Binds @Singleton abstract fun bindChallengeRepository(impl: ChallengeRepositoryImpl): ChallengeRepository
    @Binds @Singleton abstract fun bindProgressionRepository(impl: ProgressionRepositoryImpl): ProgressionRepository
    @Binds @Singleton abstract fun bindPreferencesRepository(impl: PreferencesRepositoryImpl): PreferencesRepository
}
