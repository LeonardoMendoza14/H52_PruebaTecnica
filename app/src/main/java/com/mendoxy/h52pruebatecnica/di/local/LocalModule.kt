package com.mendoxy.h52pruebatecnica.di.local

import android.content.Context
import androidx.room.Room
import com.mendoxy.h52pruebatecnica.data.local.FormsDatabase
import com.mendoxy.h52pruebatecnica.data.local.dao.FormsDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object LocalModule {

    private const val DATABASE_NAME = "forms_database"

    @Singleton
    @Provides
    fun provideRoom(@ApplicationContext context: Context): FormsDatabase =
        Room.databaseBuilder(context, FormsDatabase::class.java, DATABASE_NAME).build()

    @Singleton
    @Provides
    fun provideFormsDao(database: FormsDatabase) = database.formsDao()

    /*@Singleton
    @Provides
    fun provideFavCharacterDao(database: FormsDatabase) = database.getFavCharacterDao()*/

}