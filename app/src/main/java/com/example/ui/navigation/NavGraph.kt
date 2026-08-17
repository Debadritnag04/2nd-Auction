package com.example.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.ui.screens.SplashScreen
import com.example.ui.screens.LandingScreen
import com.example.ui.screens.CreateRoomScreen
import com.example.ui.screens.LobbyScreen
import com.example.ui.screens.CountdownScreen
import com.example.ui.screens.AuctionReadyScreen
import com.example.ui.screens.AuctionScreen
import com.example.ui.screens.ResultsScreen

@Composable
fun AuctionNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Splash
    ) {
        composable<Splash> {
            SplashScreen(
                onNavigateToLanding = {
                    navController.navigate(Landing) {
                        popUpTo(Splash) { inclusive = true }
                    }
                }
            )
        }
        composable<Landing> {
            LandingScreen(
                onNavigateToCreateRoom = { navController.navigate(CreateRoom) },
                onNavigateToJoinRoom = { navController.navigate(Lobby("default_room_id")) }
            )
        }
        composable<CreateRoom> {
            CreateRoomScreen(
                onNavigateToLobby = { navController.navigate(Lobby("new_room_id")) },
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable<Lobby> { backStackEntry ->
            // In a full implementation, you can extract backStackEntry.toRoute<Lobby>().roomId
            LobbyScreen(
                onNavigateToCountdown = { navController.navigate(Countdown) },
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable<Countdown> {
            CountdownScreen(
                onCountdownFinished = {
                    navController.navigate(AuctionReady) {
                        popUpTo(Countdown) { inclusive = true }
                    }
                }
            )
        }
        composable<AuctionReady> {
            AuctionReadyScreen(
                onStartAuction = {
                    navController.navigate(Auction("current_room_id")) {
                        popUpTo(Lobby("current_room_id")) { inclusive = true }
                    }
                }
            )
        }
        composable<Auction> { backStackEntry ->
            AuctionScreen(
                onAuctionEnd = {
                    navController.navigate(Results) {
                        popUpTo(Auction("current_room_id")) { inclusive = true }
                    }
                }
            )
        }
        composable<Results> {
            ResultsScreen(
                onExitToMainMenu = {
                    navController.navigate(Landing) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
    }
}
