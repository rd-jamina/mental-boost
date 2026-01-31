package com.example.examen_mobile


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.zIndex
import com.example.examen_mobile.ui.theme.EpilogueFontFamily
import mg.example.examen_mobile.R

@Composable
fun CommunityScreen(
    userName: String,
    userImageResId: Int,
    onNavigate: (String) -> Unit,
    currentRoute: String = "screen3"
) {
    val categories = listOf("Trending", "Relationship", "Self Care")
    var selectedCategory by remember { mutableStateOf("Trending") }

    val posts = remember {
        mutableStateListOf(
            Post("Coal Dingo", "just now", "Is there a therapy which can cure crossdressing & bdsm compulsion?", R.drawable.homme__1_, 3, 1),
            Post("Pigeon Car", "3 hrs ago", "Another post content here", R.drawable.homme, 5, 2)
        )
    }

    var showPostDialog by remember { mutableStateOf(false) }
    var newPostText by remember { mutableStateOf("") }

    val enhancedNavigate = { route: String ->
        when (route) {
            "accueil" -> onNavigate("accueil/$userName/$userImageResId")
            "screen1" -> onNavigate("screen1/$userName/$userImageResId")
            "screen3" -> onNavigate("community/$userName/$userImageResId")
            else -> onNavigate(route)
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        TopBar(
            userImageResId = userImageResId,
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.TopCenter)
                .zIndex(1f)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 90.dp, bottom = 80.dp, start = 16.dp, end = 16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text("Wellness Hub",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = EpilogueFontFamily
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                categories.forEach { category ->
                    val isSelected = category == selectedCategory
                    Button(
                        onClick = { selectedCategory = category },
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isSelected) Color(0xFFFF6F3C) else Color(0xFFF0F0F0),
                            contentColor = if (isSelected) Color.White else Color.Black
                        ),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp)
                    ) {
                        Text(category,
                            fontWeight = FontWeight.SemiBold,
                            fontFamily = EpilogueFontFamily,
                            fontSize = 14.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            posts.forEach { post ->
                PostCard(post)
                Spacer(modifier = Modifier.height(24.dp))
            }
        }

        if (showPostDialog) {
            Dialog(onDismissRequest = { showPostDialog = false }) {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = Color.White,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text("Create a Post", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(8.dp))

                        OutlinedTextField(
                            value = newPostText,
                            onValueChange = { newPostText = it },
                            label = { Text("What's on your mind?") },
                            modifier = Modifier.fillMaxWidth()
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            horizontalArrangement = Arrangement.End,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            TextButton(onClick = { showPostDialog = false }) {
                                Text("Cancel")
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Button(
                                onClick = {
                                    if (newPostText.isNotBlank()) {
                                        posts.add(
                                            0,
                                            Post(
                                                author = userName,
                                                time = "just now",
                                                content = newPostText,
                                                avatarRes = userImageResId
                                            )
                                        )
                                        newPostText = ""
                                        showPostDialog = false
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF6F3C))
                            ) {
                                Text("Post", color = Color.White)
                            }
                        }
                    }
                }
            }
        }

        FloatingActionButton(
            onClick = { showPostDialog = true },
            containerColor = Color(0xFFFF6F3C),
            shape = RoundedCornerShape(50),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 24.dp, bottom = 100.dp)
                .size(60.dp)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.edit_icon),
                contentDescription = "Create Post",
                tint = Color.White,
                modifier = Modifier.size(25.dp)
            )
        }

        BottomNavigationBar(
            currentRoute = currentRoute,
            onNavigate = enhancedNavigate,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .height(80.dp)
                .background(Color.White)
        )
    }
}
