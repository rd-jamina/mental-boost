package com.example.examen_mobile


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import androidx.compose.animation.animateColorAsState
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx. compose. animation.core.tween
import com.example.examen_mobile.ui.theme.EpilogueFontFamily
import com.example.examen_mobile.ui.theme.RubikFontFamily
import com.example.examen_mobile.ui.theme.EpilogueFontFamily
import com.example.examen_mobile.ui.theme.RubikFontFamily
import mg.example.examen_mobile.R


@Composable
fun AccueilScreen(
    userName: String = "Sarina",
    userImageResId: Int = R.drawable.avatar1,
    currentRoute: String = "accueil",
    onNavigate: (String) -> Unit,
    onMoodSelected: (String) -> Unit = {}

) {
    val enhancedNavigate = { route: String ->
        when (route) {
            "accueil" -> onNavigate("accueil/$userName/$userImageResId")
            "screen1" -> onNavigate("screen1/$userName/$userImageResId")
            "screen3" -> onNavigate("community/$userName/$userImageResId")
            else -> onNavigate(route)
        }
    }
    var selectedMood by remember { mutableStateOf<String?>(null) }


    Box(modifier = Modifier.fillMaxSize()) {
        TopBar(
            userImageResId = userImageResId,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .background(Color.White)
                .zIndex(1f)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .zIndex(0f)
                .padding(top = 100.dp, bottom = 80.dp, start = 16.dp, end = 16.dp)
        ){
            Text(
                "Good Afternoon,",
                style = MaterialTheme.typography.bodyLarge.copy(fontSize = 26.sp, fontWeight = FontWeight.Medium,fontFamily = EpilogueFontFamily)
            )
            Text(
                text = userName,
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontWeight = FontWeight.Bold,
                    fontFamily = EpilogueFontFamily,
                    fontSize = 26.sp
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text("How are you feeling today ?",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                fontFamily = EpilogueFontFamily,)
            Spacer(modifier = Modifier.height(12.dp))

            val moods = listOf(
                "Happy" to Color(0xFFED5CA7),
                "Calm" to Color(0xFFADAEF5),
                "Manic" to Color(0xFF9FE1E0),
                "Angry" to Color(0xFFEE9D53),
                "Tired" to Color(0xFFC1F0A4),
                "Anxious" to Color(0xFF8E7CA2),
                "Excited" to Color(0xFFFF6F61),
                "Focused" to Color(0xFF2563EB)
            )

            LazyRow(
                contentPadding = PaddingValues(horizontal = 5.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(moods) { (label, color) ->
                    MoodButton(
                        label = label,
                        baseColor = color,
                        isSelected = selectedMood == label,
                        onClick = {
                            selectedMood = label
                            onMoodSelected(label)
                        }
                    )

                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFFCF1E5), RoundedCornerShape(16.dp))
                    .padding(25.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        "1 on 1 Sessions",
                        fontWeight = FontWeight.ExtraBold,
                        fontFamily = EpilogueFontFamily,
                        fontSize = 22.sp,
                        color = Color(0xFF573926)
                    )
                    Text(
                        "Let’s open up to the things that matter the most",
                        fontSize = 12.sp,
                        fontFamily = RubikFontFamily,
                        color = Color(0xFF573926)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.clickable { /* TODO: Book now action */ }
                    ) {
                        Text(
                            "Book Now",
                            color = Color(0xFFFC8135),
                            fontWeight = FontWeight.Bold,
                            fontFamily = EpilogueFontFamily,
                            fontSize = 16.sp
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Image(
                            painter = painterResource(id = R.drawable.book_now),
                            contentDescription = "Book now icon",
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.width(12.dp))

                Image(
                    painter = painterResource(id = R.drawable.session_image),
                    contentDescription = "Session illustration",
                    modifier = Modifier
                        .size(80.dp)
                        .clip(RoundedCornerShape(12.dp))
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                FeatureButton(
                    modifier = Modifier.weight(1f),
                    text = "Journal",
                    iconResId = R.drawable.journal_icon,
                    onClick = { onNavigate("journal") }
                )
                FeatureButton(
                    modifier = Modifier.weight(1f),
                    text = "Library",
                    iconResId = R.drawable.library_icon,
                    onClick = { onNavigate("library") }
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Card(
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF6F4F4)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "\"It is better to conquer yourself than to win a thousand battles\"",
                        modifier = Modifier.weight(1f),
                        fontFamily = RubikFontFamily,
                        fontSize = 14.sp
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Image(
                        painter = painterResource(id = R.drawable.quote),
                        contentDescription = "Quote illustration",
                        modifier = Modifier.size(40.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF529F6D), RoundedCornerShape(16.dp))
                    .padding(30.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        "Plan Expired",
                        fontWeight = FontWeight.ExtraBold,
                        fontFamily = EpilogueFontFamily,
                        fontSize = 22.sp,
                        color = Color.White
                    )
                    Text(
                        "Get back chat access and session credits",
                        color = Color.White,
                        fontSize = 12.sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.clickable { /* TODO: Buy more action */ }
                    ) {
                        Text(
                            "Buy More",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontFamily = EpilogueFontFamily,
                            fontSize = 16.sp
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Image(
                            painter = painterResource(id = R.drawable.arrow),
                            contentDescription = "Arrow",
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.width(12.dp))

                Image(
                    painter = painterResource(id = R.drawable.meditation_icone),
                    contentDescription = "Meditation",
                    modifier = Modifier
                        .size(80.dp)
                        .clip(RoundedCornerShape(12.dp))
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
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

@Composable
fun BottomNavigationBar(
    currentRoute: String,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val items = listOf(
        NavItem("accueil", R.drawable.inactive_home, R.drawable.active_home, "Accueil"),
        NavItem("screen1", R.drawable.inactive_session, R.drawable.active_session, "Écran 1"),
        NavItem("screen2", R.drawable.inactive_chat, R.drawable.arrow, "Écran 2"),
        NavItem("screen3", R.drawable.inactive_community, R.drawable.active_community, "Écran 3"),
    )

    Row(
        modifier = modifier.padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        items.forEach { item ->
            val isActive = currentRoute == item.route
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .clickable { onNavigate(item.route) }
                    .padding(top = if (isActive) 0.dp else 12.dp)
            ) {
                if (isActive) {
                    Image(
                        painter = painterResource(id = R.drawable.ellipse),
                        contentDescription = "Ellipse indicator",
                        modifier = Modifier
                            .size(16.dp)
                            .padding(bottom = 4.dp)
                    )
                }
                Image(
                    painter = painterResource(id = if (isActive) item.iconActive else item.iconInactive),
                    contentDescription = item.label,
                    modifier = Modifier.size(30.dp)
                )
            }
        }
    }
}

data class NavItem(
    val route: String,
    val iconInactive: Int,
    val iconActive: Int,
    val label: String
)

@Composable
fun MoodButton(
    label: String,
    baseColor: Color,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val animatedColor by animateColorAsState(
        targetValue = if (isSelected) baseColor.darken(0.2f) else baseColor,
        animationSpec = tween(durationMillis = 300),
        label = "MoodColorAnimation"
    )

    val iconResId = when (label.lowercase()) {
        "happy" -> R.drawable.icon_happy
        "calm" -> R.drawable.icon_calm
        "manic" -> R.drawable.icon_manic
        "angry" -> R.drawable.icon_angry
        "tired" -> R.drawable.icon_tired
        "anxious" -> R.drawable.icon_anxious
        "excited" -> R.drawable.icon_excited
        "focused" -> R.drawable.icon_focused
        else -> null
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp),
        modifier = Modifier
            .width(85.dp)
            .clickable { onClick() }
    ) {
        Box(
            modifier = Modifier
                .size(if (isSelected) 78.dp else 70.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(animatedColor),
            contentAlignment = Alignment.Center
        ) {
            if (iconResId != null) {
                Image(
                    painter = painterResource(id = iconResId),
                    contentDescription = "$label icon",
                    modifier = Modifier.size(55.dp)
                )
            } else {
                val emoji = when (label.lowercase()) {
                    "excited" -> "🤩"
                    "focused" -> "🎯"
                    else -> "🙂"
                }
                Text(emoji, fontSize = 32.sp)
            }
        }

        Text(
            text = label,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            fontFamily = EpilogueFontFamily,
            maxLines = 1,
            color = if (isSelected) baseColor.darken(0.3f) else Color.Black
        )
    }
}

fun Color.darken(factor: Float): Color {
    return Color(
        red = (red * (1 - factor)).coerceIn(0f, 1f),
        green = (green * (1 - factor)).coerceIn(0f, 1f),
        blue = (blue * (1 - factor)).coerceIn(0f, 1f),
        alpha = alpha
    )
}


@Composable
fun FeatureButton(
    text: String,
    modifier: Modifier = Modifier,
    iconResId: Int? = null,
    onClick: () -> Unit = {}
) {
    Box(
        modifier = modifier
            .height(64.dp)
            .clip(RoundedCornerShape(15.dp))
            .background(Color(0xFFF2F1EF))
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            if (iconResId != null) {
                Image(
                    painter = painterResource(id = iconResId),
                    contentDescription = "$text icon",
                    modifier = Modifier.size(24.dp)
                )
            }
            Text(text,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = EpilogueFontFamily)
        }
    }
}
