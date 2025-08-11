package com.madhan.lplcodingchallenge.domain.repository

import com.madhan.lplcodingchallenge.domain.model.Comment
import kotlinx.coroutines.flow.Flow

interface CommentRepository {
    fun getComments(): Flow<Result<List<Comment>>>
}
