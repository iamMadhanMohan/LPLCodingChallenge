package com.madhan.lplcodingchallenge.di

import com.madhan.lplcodingchallenge.data.repository.CommentRepositoryImpl
import com.madhan.lplcodingchallenge.domain.repository.CommentRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindCommentRepository(
        impl: CommentRepositoryImpl
    ): CommentRepository
}
