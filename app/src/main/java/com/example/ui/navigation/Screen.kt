package com.example.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
object Splash

@Serializable
object Landing

@Serializable
object CreateRoom

@Serializable
data class Lobby(val roomId: String = "")

@Serializable
object Countdown

@Serializable
object AuctionReady

@Serializable
data class Auction(val roomId: String = "")

@Serializable
object Results
