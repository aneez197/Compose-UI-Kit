package com.composeuikit.core.di

import android.content.Context
import androidx.room.Room
import com.composeuikit.core.data.local.AppDatabase
import com.composeuikit.core.data.repository.AuthRepository
import com.composeuikit.core.data.repository.DashboardRepository
import com.composeuikit.core.data.repository.FakeAuthRepository
import com.composeuikit.core.data.repository.FakeDashboardRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindAuthRepository(impl: FakeAuthRepository): AuthRepository

    @Binds
    @Singleton
    abstract fun bindDashboardRepository(impl: FakeDashboardRepository): DashboardRepository
}

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, "compose_ui_kit.db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides
    fun provideRecentSearchDao(database: AppDatabase) = database.recentSearchDao()
}
