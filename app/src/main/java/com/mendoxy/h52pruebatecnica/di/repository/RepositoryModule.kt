package com.mendoxy.h52pruebatecnica.di.repository

import androidx.work.WorkManager
import com.mendoxy.h52pruebatecnica.data.framework.WorkManagerSyncScheduler
import com.mendoxy.h52pruebatecnica.data.local.dao.FormsDao
import com.mendoxy.h52pruebatecnica.data.local.repository.FormRepositoryImpl
import com.mendoxy.h52pruebatecnica.domain.repository.FormRepository
import com.mendoxy.h52pruebatecnica.domain.repository.SyncScheduler
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideFormRepository(formDao: FormsDao): FormRepository {
        return FormRepositoryImpl(formDao)
    }

    @Provides
    @Singleton
    fun provideSyncScheduler(workManager: WorkManager): SyncScheduler {
        return WorkManagerSyncScheduler(workManager)
    }

}