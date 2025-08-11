package com.madhan.lplcodingchallenge.data.mapper

import com.madhan.lplcodingchallenge.data.remote.dto.CommentDto
import com.madhan.lplcodingchallenge.domain.model.Comment

fun CommentDto.toComment(): Comment {
    return Comment(
        id = id,
        name = name,
        email = email,
        body = body,
        postId = postId
    )
}

