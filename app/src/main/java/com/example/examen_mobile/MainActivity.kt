package mg.example.examen_mobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.examen_mobile.WelcomeScreen
import com.example.examen_mobile.LoginScreen
import com.example.examen_mobile.AccueilScreen
import com.example.examen_mobile.BookingScreen
import com.example.examen_mobile.CommunityScreen
import com.example.examen_mobile.JournalScreen
import com.example.examen_mobile.LibraryScreen
import com.example.examen_mobile.UpcomingSessionsScreen


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                val navController = rememberNavController()

                NavHost(navController = navController, startDestination = "welcome") {

                    // Écran de bienvenue
                    composable("welcome") {
                        WelcomeScreen(
                            onStartClick = {
                                navController.navigate("login") {
                                    popUpTo("welcome") { inclusive = true }
                                }
                            }
                        )
                    }

                    // Écran de connexion
                    composable("login") {
                        LoginScreen(
                            onUserSelected = { user ->
                                navController.navigate("accueil/${user.name}/${user.imageResId}") {
                                    popUpTo("login") { inclusive = true }
                                }
                            }
                        )
                    }

                    // Accueil avec userName et imageResId
                    composable(
                        "accueil/{userName}/{imageResId}",
                        arguments = listOf(
                            navArgument("userName") { type = NavType.StringType },
                            navArgument("imageResId") { type = NavType.IntType }
                        )
                    ) { backStackEntry ->
                        val userName = backStackEntry.arguments?.getString("userName") ?: "User"
                        val imageResId = backStackEntry.arguments?.getInt("imageResId") ?: R.drawable.avatar3

                        AccueilScreen(
                            userName = userName,
                            userImageResId = imageResId,
                            onNavigate = { route -> navController.navigate(route) },
                            currentRoute = "accueil"
                        )
                    }

                    // Sessions
                    composable(
                        "screen1/{userName}/{imageResId}",
                        arguments = listOf(
                            navArgument("userName") { type = NavType.StringType },
                            navArgument("imageResId") { type = NavType.IntType }
                        )
                    ) { backStackEntry ->
                        val userName = backStackEntry.arguments?.getString("userName") ?: "User"
                        val imageResId = backStackEntry.arguments?.getInt("imageResId") ?: R.drawable.avatar1

                        UpcomingSessionsScreen(
                            userName = userName,
                            userImageResId = imageResId,
                            onNavigate = { route -> navController.navigate(route) },
                            currentRoute = "screen1"
                        )
                    }

                    // Chat ou autre
                    composable("screen2") {
                        ScreenPlaceholder("Écran 2")
                    }

                    composable(
                        "community/{userName}/{imageResId}",
                        arguments = listOf(
                            navArgument("userName") { type = NavType.StringType },
                            navArgument("imageResId") { type = NavType.IntType }
                        )
                    ) { backStackEntry ->
                        val userName = backStackEntry.arguments?.getString("userName") ?: "User"
                        val imageResId = backStackEntry.arguments?.getInt("imageResId") ?: R.drawable.avatar1

                        CommunityScreen(
                            userName = userName,
                            userImageResId = imageResId,
                            onNavigate = { route -> navController.navigate(route) }
                        )
                    }
                    composable("journal") {
                        JournalScreen()
                    }

                    composable("library") {
                        LibraryScreen()
                    }

                    composable("booking") {
                        BookingScreen()
                    }


                }
            }
        }
    }
}

@Composable
fun ScreenPlaceholder(title: String) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(text = title, style = MaterialTheme.typography.headlineMedium)
    }
}
