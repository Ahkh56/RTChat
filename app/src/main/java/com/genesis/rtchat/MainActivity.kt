package com.genesis.rtchat

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.window.DialogProperties
import androidx.core.content.ContextCompat
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.genesis.core.theme.RTChatTheme
import com.genesis.domain.usecase.IsUserLoggedInUseCase
import com.genesis.feature_auth.login.LoginScreen
import com.genesis.feature_auth.navigation.AuthRoute
import com.genesis.feature_auth.register.RegisterScreen
import com.genesis.feature_home.ChatScreen
import com.genesis.feature_home.HomeScreen
import com.genesis.feature_home.navigation.HomeRoute
import org.koin.android.ext.android.inject

class MainActivity : ComponentActivity() {
    private val isUserLoggedInUseCase: IsUserLoggedInUseCase by inject()

    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        // Handle permission result if needed
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Request notification permission for Android 13+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        }
        
        val networkMonitor = NetworkMonitor(this)

        setContent {
            RTChatTheme {
                val navController = rememberNavController()
                val isOnline by networkMonitor.isOnline.collectAsState(initial = true)
                var showNetworkDialog by remember { mutableStateOf(false) }

                if (!isOnline) {
                    showNetworkDialog = true
                }

                if (showNetworkDialog && !isOnline) {
                    AlertDialog(
                        onDismissRequest = { /* Prevent dismissal if still offline */ },
                        title = { Text("No Internet Connection") },
                        text = { Text("Kindly check your internet and try again.") },
                        confirmButton = {
                            TextButton(
                                onClick = {
                                    // Wait for network monitor to update state,
                                    // or user can try again. If connection is back,
                                    // isOnline will become true and dialog will disappear.
                                    // For "Retry", we rely on the monitor.
                                    // If user clicks Retry and still offline, dialog stays.
                                }
                            ) {
                                Text("Retry")
                            }
                        },
                        properties = DialogProperties(
                            dismissOnBackPress = false,
                            dismissOnClickOutside = false
                        )
                    )
                } else {
                    // Dismiss dialog if online
                    showNetworkDialog = false
                }
                
                val startDestination = if (isUserLoggedInUseCase()) {
                    HomeRoute.Home
                } else {
                    AuthRoute.Login
                }

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = startDestination,
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable<AuthRoute.Login> {
                            LoginScreen(
                                onNavigateToRegister = {
                                    navController.navigate(AuthRoute.Register)
                                },
                                onLoginSuccess = {
                                    navController.navigate(HomeRoute.Home) {
                                        popUpTo(AuthRoute.Login) { inclusive = true }
                                    }
                                }
                            )
                        }
                        composable<AuthRoute.Register> {
                            RegisterScreen(
                                onNavigateToLogin = {
                                    navController.popBackStack()
                                },
                                onRegisterSuccess = {
                                    navController.popBackStack()
                                }
                            )
                        }
                        composable<HomeRoute.Home> {
                            HomeScreen(
                                onLogout = {
                                    navController.navigate(AuthRoute.Login) {
                                        popUpTo(0) { inclusive = true }
                                    }
                                },
                                onNavigateToChat = { user ->
                                    navController.navigate(HomeRoute.Chat(user.id, user.email))
                                }
                            )
                        }
                        composable<HomeRoute.Chat> { backStackEntry ->
                            val route = backStackEntry.toRoute<HomeRoute.Chat>()
                            ChatScreen(
                                otherUserId = route.otherUserId,
                                otherUserEmail = route.otherUserEmail,
                                onNavigateUp = { navController.navigateUp() }
                            )
                        }
                    }
                }
            }
        }
    }
}