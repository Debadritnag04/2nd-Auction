package com.example.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.model.AuctionState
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
    
    // Config
    val startingPrice = 20
    val bidIncrement = 1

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
