package com.example.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.model.AuctionState
import com.example.model.Team
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AuctionViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(
        AuctionState(
            roomId = "room_1",
            currentTurnTeamId = null,
            currentPlayerId = "p_ronaldinho",
            currentHighestBid = 20, // Starting price
            currentHighestBidderId = null,
            timerRemainingSeconds = 10,
            status = "BIDDING"
        )
    )
    val uiState: StateFlow<AuctionState> = _uiState.asStateFlow()
    
    private val _teams = MutableStateFlow(
        listOf(
            Team("team_1", "RIT FC", true, 84),
            Team("team_2", "THUNDER FC", false, 112),
            Team("team_3", "MADRID FC", false, 137),
            Team("team_4", "CITY FC", false, 91),
            Team("team_5", "UNITED FC", false, 200)
        )
    )
    val teams: StateFlow<List<Team>> = _teams.asStateFlow()

    // Assuming current user is "RIT FC"
    val currentUserTeamId = "team_1"
    
    // Config
    val startingPrice = 20

    init {
        startTimer()
    }

    private fun startTimer() {
        viewModelScope.launch {
            while (_uiState.value.timerRemainingSeconds > 0) {
                delay(1000)
                _uiState.update { 
                    it.copy(timerRemainingSeconds = it.timerRemainingSeconds - 1)
                }
            }
            _uiState.update { it.copy(status = "SOLD") }
        }
    }

    // Utility: Sort teams in the ticker based on remaining budget to show most active/wealthiest
    fun getSortedTeams(): List<Team> {
        return _teams.value.sortedByDescending { it.purseRemaining }
    }

    // Utility: Dynamically adjust increment buttons (+1, +5, +10) based on remaining budget
    fun getDynamicIncrements(): Pair<Int, Int> {
        val userTeam = _teams.value.find { it.id == currentUserTeamId }
        val remainingBudget = userTeam?.purseRemaining ?: 0
        val currentBid = _uiState.value.currentHighestBid
        val availableHeadroom = remainingBudget - currentBid
        
        return when {
            availableHeadroom >= 100 -> Pair(5, 10)
            availableHeadroom >= 50 -> Pair(2, 5)
            else -> Pair(1, 5)
        }
    }
    
    fun getCurrentUserPurse(): Int {
        return _teams.value.find { it.id == currentUserTeamId }?.purseRemaining ?: 0
    }

    fun placeBid(increment: Int, teamName: String = "RIT FC") {
        if (_uiState.value.status != "BIDDING") return
        
        _uiState.update { currentState ->
            val newBid = currentState.currentHighestBid + increment
            currentState.copy(
                currentHighestBid = newBid,
                currentHighestBidderId = teamName,
                // Reset timer when a bid is placed
                timerRemainingSeconds = 10 
            )
        }
        // TODO: In a real implementation, this would emit to WebSockets to sync state
    }
}
