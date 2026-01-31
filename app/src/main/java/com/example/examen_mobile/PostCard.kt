package com.example.examen_mobile


import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import mg.example.examen_mobile.R
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.examen_mobile.ui.theme.RubikFontFamily

@Composable
fun PostCard(post: Post) {
    var isLiked by remember { mutableStateOf(false) }
    var likeCount by remember { mutableStateOf(post.initialLikeCount) }

    Row(modifier = Modifier.fillMaxWidth()) {
        Image(
            painter = painterResource(id = post.avatarRes),
            contentDescription = null,
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
        )
        Spacer(modifier = Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    post.author,
                    fontWeight = FontWeight.Medium,
                    fontFamily = RubikFontFamily,
                    fontSize = 14.sp,
                    color = Color(0xFF573926)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    "• ${post.time}",
                    fontSize = 12.sp,
                    color = Color.Gray,
                    fontFamily = RubikFontFamily
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            Text(post.content,
                fontFamily = RubikFontFamily,
                color = Color(0xFF573926)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .clickable {
                            isLiked = !isLiked
                            likeCount += if (isLiked) 1 else -1
                        }
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.like_icon),
                        contentDescription = null,
                        modifier = Modifier.size(20.dp),
                        tint = if (isLiked) Color(0xFFFF6F3C) else Color.Gray
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("$likeCount", fontSize = 12.sp, color = Color.Gray)
                }

                Spacer(modifier = Modifier.width(16.dp))

                IconWithCount(R.drawable.comment_icon, post.commentCount.toString())

                Spacer(modifier = Modifier.weight(1f)) // pousse l'icône de partage à droite

                Icon(
                    painter = painterResource(id = R.drawable.share_icon),
                    contentDescription = "Share",
                    modifier = Modifier.size(20.dp),
                    tint = Color.Gray
                )
            }
        }
    }
}

@Composable
fun IconWithCount(iconRes: Int, count: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            painter = painterResource(id = iconRes),
            contentDescription = null,
            modifier = Modifier.size(20.dp),
            tint = Color.Gray
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(count, fontSize = 12.sp, color = Color.Gray)
    }
}

data class Post(
    val author: String,
    val time: String,
    val content: String,
    val avatarRes: Int,
    val initialLikeCount: Int = 0,
    val commentCount: Int = 0
)
