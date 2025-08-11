package com.madhan.lplcodingchallenge.presentation.commentlist

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.madhan.lplcodingchallenge.domain.model.Comment

@Composable
fun CommentItem(comment: Comment) {
    // Holds the selected profile image for this comment
    var profileImageUri by rememberSaveable { mutableStateOf<Uri?>(null) }

    // Opens gallery to select an image
    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        profileImageUri = uri
    }

    // Card container for the comment
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .semantics {
                contentDescription =
                    "Comment by ${comment.name}. Email: ${comment.email}. Tap profile image to update."
                role = Role.Button
            },
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp, top = 16.dp, end = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Profile image or placeholder
            ProfileImage(
                profileImageUri = profileImageUri,
                onClick = { imagePickerLauncher.launch("image/*") },
                modifier = Modifier.semantics {
                    contentDescription = "Profile image of ${comment.name}. Click to change."
                    role = Role.Image
                }
            )

            Spacer(modifier = Modifier.width(16.dp))

            // Name and email
            Column(
                modifier = Modifier
                    .weight(1f)
                    .semantics {
                        contentDescription = "Name: ${comment.name}, Email: ${comment.email}"
                    }
            ) {
                Text(
                    text = comment.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = comment.email,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
        // Comment body
        Row(
            modifier = Modifier
                .padding(16.dp)
                .semantics { contentDescription = "Comment: ${comment.body}" }
        ) {
            Text(
                text = comment.body,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}