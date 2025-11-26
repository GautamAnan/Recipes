package com.gautam.recipes.di

import com.gautam.recipes.data.remote.MealApiService
import com.gautam.recipes.data.repository.AuthRepositoryImpl
import com.gautam.recipes.data.repository.MealRepositoryImpl
import com.gautam.recipes.domain.repository.AuthRepository
import com.gautam.recipes.domain.repository.MealRepository
import com.google.firebase.auth.FirebaseAuth
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.realm.kotlin.Realm
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideMealRepository(
        api: MealApiService,
        realm: Realm
    ): MealRepository {
        return MealRepositoryImpl(api, realm)
    }

    @Provides
    @Singleton
    fun provideAuthRepository(
        firebaseAuth: FirebaseAuth
    ): AuthRepository {
        return AuthRepositoryImpl(firebaseAuth)
    }
}

