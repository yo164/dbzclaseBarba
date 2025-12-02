package com.example.dragonballapiandroid.di

import com.example.dragonballapiandroid.data.local.CharacterLocalDataSource
import com.example.dragonballapiandroid.data.remote.CharacterDataSource
import com.example.dragonballapiandroid.data.remote.CharacterRemoteDataSource
import com.example.dragonballapiandroid.data.repository.CharacterRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Qualifier
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    @Binds
    @Singleton
    @RemoteDataSource
    abstract fun bindsRemotePokemonDataSource(dataSource: CharacterRemoteDataSource): CharacterDataSource

    @Binds
    @Singleton
    @LocalDataSource
    abstract fun bindPokemonRepository(dataSource: CharacterLocalDataSource): CharacterDataSource

    @Binds
    @Singleton
    abstract fun bindPokemonRepository(repository: CharacterRepositoryImpl)


    //abstract fun bindCharacterRepository(repository: CharacterFakeRemoteRepository): CharacterRepository
    //abstract fun bindCharacterRepository(repository: CharacterInMemoryRepository): CharacterRepository
}

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class LocalDataSource

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class RemoteDataSource