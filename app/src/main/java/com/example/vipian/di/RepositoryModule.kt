package com.example.vipian.di

import com.example.vipian.data.repository.IpRepositoryImpl
import com.example.vipian.data.repository.SettingsRepositoryImpl
import com.example.vipian.domain.repository.IpRepository
import com.example.vipian.domain.repository.SettingsRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/** Привязывает интерфейсы к реализациям для Hilt. */
@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindSettingsRepository(
        impl: SettingsRepositoryImpl
    ): SettingsRepository

    @Binds
    @Singleton
    abstract fun bindIpRepository(
        impl: IpRepositoryImpl
    ): IpRepository
}
