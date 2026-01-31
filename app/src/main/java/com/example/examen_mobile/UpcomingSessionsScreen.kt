package com.example.examen_mobile


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import androidx.compose.ui.graphics.graphicsLayer
import com.example.examen_mobile.ui.theme.EpilogueFontFamily
import com.example.examen_mobile.ui.theme.RubikFontFamily
import mg.example.examen_mobile.R
import com.example.examen_mobile.ui.theme.EpilogueFontFamily
import com.example.examen_mobile.ui.theme.RubikFontFamily

@Composable
fun UpcomingSessionsScreen(
    userName: String,
    userImageResId: Int,
    onNavigate: (String) -> Unit,
    currentRoute: String = "screen1"
) {
    var showAllSessions by remember { mutableStateOf(false) }


    val sessions = listOf(
        SessionInfo("Sahana V", "Msc in Clinical Psychology", "31st March '22", "7:30 PM - 8:30 PM"),
        SessionInfo("Louis D", "Therapist", "15th May '22", "6:00 PM - 7:00 PM"),
        SessionInfo("Aina K", "Psychologist", "10th June '22", "5:00 PM - 6:00 PM")
    )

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
                .padding(top = 90.dp, bottom = 80.dp, start = 16.dp, end = 16.dp)
        ) {
            //Session à venir
            UpcomingSessionCard()

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .clickable { showAllSessions = !showAllSessions },
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "All Sessions",
                        fontWeight = FontWeight.Medium,
                        fontSize = 18.sp,
                        fontFamily = EpilogueFontFamily
                    )
                    Spacer(modifier = Modifier.width(6.dp))

                    // Flèche qui pivote (ex : vers le bas quand ouvert)
                    Image(
                        painter = painterResource(id = R.drawable.arrow_2),
                        contentDescription = "Toggle arrow",
                        modifier = Modifier
                            .size(18.dp)
                            .graphicsLayer {
                                rotationZ = if (showAllSessions) 0f else -90f
                            }
                    )
                }

                // Flèche double haut/bas, placée complètement à droite
                Image(
                    painter = painterResource(id = R.drawable.img_20250716_182534),
                    contentDescription = "Scroll indicator",
                    modifier = Modifier
                        .size(18.dp)
                        .clip(RoundedCornerShape(12.dp))
                )
            }


            Spacer(modifier = Modifier.height(16.dp))

            sessions.forEachIndexed { index, session ->
                if (index == 0 || showAllSessions) {
                    val isFirst = index == 0
                    PastSessionCard(
                        therapistName = session.name,
                        specialization = session.specialization,
                        date = session.date,
                        time = session.time,
                        isFirst = isFirst
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }
        }

        val enhancedNavigate = { route: String ->
            when (route) {
                "accueil" -> onNavigate("accueil/$userName/$userImageResId")
                "screen1" -> onNavigate("screen1/$userName/$userImageResId")
                "screen3" -> onNavigate("community/$userName/$userImageResId")
                else -> onNavigate(route)
            }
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
fun UpcomingSessionCard() {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF4EA)),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                //Image(
                    //painter = painterResource(id = R.drawable.homme__1_),
                    //contentDescription = "Profile",
                   // modifier = Modifier
                        //.size(40.dp)
                        //.clip(CircleShape)
                //)
                //Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text("Upcoming Session",
                        fontWeight = FontWeight.ExtraBold,
                        fontFamily = EpilogueFontFamily,
                        fontSize = 22.sp,
                        color = Color(0xFF573926))
                    Text("Sahana V, Msc in Clinical Psychology",
                        fontSize = 12.sp,
                        fontFamily = RubikFontFamily,
                        color = Color(0xFF573926)
                    )
                    Text("7:30 PM - 8:30 PM",
                        fontSize = 12.sp,
                        fontFamily = RubikFontFamily,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFF573926)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(modifier = Modifier.clickable { }) {
                Text(
                    text = "Join Now",
                    color = Color(0xFFFC8135),
                    fontWeight = FontWeight.Bold,
                    fontFamily = EpilogueFontFamily,
                    fontSize = 16.sp
                )
                Spacer(modifier = Modifier.width(4.dp))
                Image(
                    painter = painterResource(id = R.drawable.join_icon),
                    contentDescription = "Join Icon",
                    modifier = Modifier
                        .size(16.dp)
                        .offset(y = 4.dp)
                )
            }
        }
    }
}

@Composable
fun PastSessionCard(
    therapistName: String,
    specialization: String,
    date: String,
    time: String,
    isFirst: Boolean
) {
    val backgroundColor = if (isFirst) Color(0xFFFBF0E6) else Color(0xFFF4F2F1)

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(id = R.drawable.homme),
                    contentDescription = null,
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(therapistName,
                        fontFamily = RubikFontFamily,
                        fontWeight = FontWeight.Medium,
                        fontSize = 14.sp,
                        color = Color(0xFF573926)
                    )
                    Text(specialization,
                        fontSize = 12.sp,
                        fontFamily = RubikFontFamily,
                        color = Color(0xFF573926)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(painter = painterResource(id = R.drawable.calendar_icon), contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text(date,
                    fontSize = 12.sp,
                    fontFamily = RubikFontFamily,
                    color = Color(0xFFB6B0AA)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Icon(painter = painterResource(id = R.drawable.clock_icon), contentDescription = null, modifier = Modifier.size(16.dp),)
                Spacer(modifier = Modifier.width(4.dp))
                Text(time,
                    fontSize = 12.sp,
                    fontFamily = RubikFontFamily,
                    color = Color(0xFFB6B0AA)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                if (isFirst) {
                    Button(
                        onClick = {},
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF6F3C)),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Reschedule",
                            color = Color.White,
                            fontSize = 14.sp,
                            fontFamily = EpilogueFontFamily,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    TextButton(
                        onClick = {},
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = "Join Now",
                            color = Color(0xFFFC8135),
                            fontWeight = FontWeight.Bold,
                            fontFamily = EpilogueFontFamily,
                            fontSize = 14.sp
                        )
                    }
                } else {
                    Button(
                        onClick = {},
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF6F3C)),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Re-book",
                            color = Color.White,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = EpilogueFontFamily
                        )
                    }

                    TextButton(
                        onClick = {},
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = "View Profile",
                            color = Color(0xFFFC8135),
                            fontWeight = FontWeight.Bold,
                            fontFamily = EpilogueFontFamily,
                            fontSize = 14.sp
                        )
                    }
                }
            }

        }
    }
}

data class SessionInfo(
    val name: String,
    val specialization: String,
    val date: String,
    val time: String
)
