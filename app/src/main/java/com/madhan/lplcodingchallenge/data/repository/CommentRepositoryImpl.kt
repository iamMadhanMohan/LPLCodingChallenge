package com.madhan.lplcodingchallenge.data.repository

import com.madhan.lplcodingchallenge.data.mapper.toComment
import com.madhan.lplcodingchallenge.data.remote.CommentApiService
import com.madhan.lplcodingchallenge.domain.model.Comment
import com.madhan.lplcodingchallenge.domain.repository.CommentRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class CommentRepositoryImpl @Inject constructor(
    private val apiService: CommentApiService
) : CommentRepository {

    // Fetch comments from API and map to domain models
    override fun getComments(): Flow<Result<List<Comment>>> = flow {
        try {
            val comments = apiService.getComments()
            val domainModels = comments.map { it.toComment() }
            emit(Result.success(domainModels))
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
}

