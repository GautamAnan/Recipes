package com.gautam.recipes.di

import com.gautam.recipes.data.local.entity.FavoriteMealEntity
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.realm.kotlin.Realm
import io.realm.kotlin.RealmConfiguration
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideRealm(): Realm {
        val config = RealmConfiguration.Builder(
            schema = setOf(FavoriteMealEntity::class)
        )
            .name("recipes.realm")
            .schemaVersion(1)
            .build()

        return Realm.open(config)
    }
}

