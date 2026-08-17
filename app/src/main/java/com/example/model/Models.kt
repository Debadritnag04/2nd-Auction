package com.example.model

import kotlinx.serialization.Serializable

@Serializable
data class Team(
    val id: String,
    val name: String,
    val isHost: Boolean,
    val purseRemaining: Int,
    val playersBought: List<String> = emptyList()
)

@Serializable
data class Room(
    val roomId: String,
    val teams: List<Team>,
    val settings: AuctionSettings
)

@Serializable
data class AuctionSettings(
    val startingPurse: Int,
    val squadLimitMin: Int,
    val squadLimitMax: Int,
    val legendsMax: Int,
    val auctionTimerSeconds: Int,
    val bidIncrement: Int
)

@Serializable
data class AuctionState(
    val roomId: String,
    val currentTurnTeamId: String? = null,
    val currentPlayerId: String? = null,
    val currentHighestBid: Int = 0,
    val currentHighestBidderId: String? = null,
    val timerRemainingSeconds: Int = 0,
    val status: String = "WAITING" // Possible values: "WAITING", "BIDDING", "SOLD", "UNSOLD"
)
