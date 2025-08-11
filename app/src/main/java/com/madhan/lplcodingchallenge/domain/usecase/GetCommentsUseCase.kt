package com.madhan.lplcodingchallenge.domain.usecase

import com.madhan.lplcodingchallenge.domain.model.Comment
import com.madhan.lplcodingchallenge.domain.repository.CommentRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCommentsUseCase @Inject constructor(
    private val repository: CommentRepository
) {
    // Calls the repository to get comments
    operator fun invoke(): Flow<Result<List<Comment>>> {
        return repository.getComments()
    }
}
