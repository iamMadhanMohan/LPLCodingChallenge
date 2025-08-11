package com.madhan.lplcodingchallenge.data.remote

import com.madhan.lplcodingchallenge.data.remote.dto.CommentDto
import retrofit2.http.GET

interface CommentApiService {
    @GET("posts/1/comments")
    suspend fun getComments(): List<CommentDto>
}
