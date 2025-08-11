package com.madhan.lplcodingchallenge.presentation.commentlist

import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter

@Composable
fun ProfileImage(
    profileImageUri: Uri?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Common styling for both image and placeholder
    val commonModifier = modifier
        .size(56.dp)
        .clickable(onClick = onClick)

    if (profileImageUri != null) {
        // Show selected image
        Image(
            painter = rememberAsyncImagePainter(profileImageUri),
            contentDescription = "Profile Image",
            modifier = commonModifier.clip(CircleShape),
            contentScale = ContentScale.Crop
        )
    } else {
        // Show placeholder icon
        Icon(
            imageVector = Icons.Default.AccountCircle,
            contentDescription = "Placeholder Icon",
            modifier = commonModifier,
            tint = Color.Gray
        )
    }
}


