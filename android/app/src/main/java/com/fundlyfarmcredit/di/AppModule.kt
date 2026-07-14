package com.fundlyfarmcredit.di

import android.content.Context
import androidx.work.WorkManager
import com.fundlyfarmcredit.BuildConfig
import com.fundlyfarmcredit.api.ApiClient
import com.fundlyfarmcredit.api.NetworkMonitor
import com.fundlyfarmcredit.api.OfflineCache
import com.fundlyfarmcredit.api.TokenProvider
import com.fundlyfarmcredit.services.CheckInDatabase
import com.fundlyfarmcredit.services.PendingCheckInDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides @Singleton
    fun provideApiClient(
        tokenProvider: TokenProvider,
        networkMonitor: NetworkMonitor,
        offlineCache: OfflineCache
    ): ApiClient = ApiClient(tokenProvider, networkMonitor, offlineCache, BuildConfig.API_BASE_URL)

    @Provides @Singleton
    fun provideCheckInDatabase(@ApplicationContext context: Context): CheckInDatabase =
        CheckInDatabase.create(context)

    @Provides @Singleton
    fun providePendingCheckInDao(db: CheckInDatabase): PendingCheckInDao =
        db.pendingCheckInDao()

    @Provides @Singleton
    fun provideWorkManager(@ApplicationContext context: Context): WorkManager =
        WorkManager.getInstance(context)
}
