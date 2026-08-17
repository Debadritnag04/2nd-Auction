package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LobbyScreen(
    onNavigateToCountdown: () -> Unit,
    onNavigateBack: () -> Unit,
    isHost: Boolean = true
) {
    val joinedTeams = listOf(
        TeamLobbyData("RIT FC", true, GeoAccentEmerald),
        TeamLobbyData("THUNDER FC", false, GeoAccentAmber)
    )
    val maxTeams = 4
    val emptySlots = maxTeams - joinedTeams.size

    Scaffold(
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(GeoBackground)
                    .padding(horizontal = 24.dp, vertical = 24.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("FOOTBALL AUCTION", fontSize = 12.sp, fontWeight = FontWeight.Black, color = Color.White, letterSpacing = 1.sp)
                    Text("ROOM LOBBY", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = GeoAccentAmber, letterSpacing = 2.sp)
                }
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Box(modifier = Modifier.background(GeoSurfaceVariant, CircleShape).padding(horizontal = 8.dp, vertical = 4.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            Box(modifier = Modifier.size(6.dp).background(GeoAccentEmerald, CircleShape))
                            Text("LIVE", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = GeoTextSecondary, letterSpacing = 1.sp)
                        }
                    }
                    Icon(Icons.Default.Menu, contentDescription = "Menu", tint = Color.White, modifier = Modifier.size(24.dp))
                }
            }
        },
        bottomBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(GeoSurface)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (isHost) {
                    Text("All teams are ready?", fontSize = 10.sp, color = GeoTextSecondary, modifier = Modifier.padding(bottom = 8.dp))
                    Button(
                        onClick = onNavigateToCountdown,
                        modifier = Modifier.fillMaxWidth().height(64.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = GeoAccentEmerald)
                    ) {
                        Text("START AUCTION", fontSize = 16.sp, fontWeight = FontWeight.Black, letterSpacing = 2.sp, color = Color.White)
                    }
                } else {
                    Text("The host will start the auction when everyone is ready.", fontSize = 10.sp, color = GeoTextSecondary, modifier = Modifier.padding(bottom = 8.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(64.dp)
                            .background(GeoSurfaceVariant, RoundedCornerShape(16.dp))
                            .border(1.dp, GeoBorder, RoundedCornerShape(16.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("WAITING FOR HOST...", fontSize = 14.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp, color = GeoTextSecondary)
                    }
                }
            }
        },
        containerColor = GeoBackground
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding)) {
            // Subtle pitch background
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Brush.verticalGradient(listOf(GeoBackground, GeoAccentEmerald.copy(alpha=0.03f), GeoBackground)))
            )
            
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 24.dp, vertical = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Room Code Hero
                item {
                    Text("ROOM CODE", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = GeoTextSecondary, letterSpacing = 2.sp)
                    Spacer(modifier = Modifier.height(12.dp))
                    Card(
                        modifier = Modifier.fillMaxWidth().shadow(12.dp, RoundedCornerShape(24.dp)),
                        colors = CardDefaults.cardColors(containerColor = GeoSurfaceVariant),
                        shape = RoundedCornerShape(24.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, GeoBorder)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(32.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text("F7K29X", fontSize = 48.sp, fontFamily = FontFamily.Monospace, fontWeight = FontWeight.Black, color = Color.White, letterSpacing = 8.sp)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("Share this code with your teams to join the auction.", fontSize = 10.sp, color = GeoTextSecondary, textAlign = TextAlign.Center)
                            Spacer(modifier = Modifier.height(24.dp))
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                OutlinedButton(
                                    onClick = { },
                                    modifier = Modifier.weight(1f).height(48.dp),
                                    shape = RoundedCornerShape(12.dp),
                                    border = androidx.compose.foundation.BorderStroke(1.dp, GeoBorder),
                                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White)
                                ) {
                                    Icon(Icons.Default.ContentCopy, contentDescription = "Copy", modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("COPY", fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                                }
                                OutlinedButton(
                                    onClick = { },
                                    modifier = Modifier.weight(1f).height(48.dp),
                                    shape = RoundedCornerShape(12.dp),
                                    border = androidx.compose.foundation.BorderStroke(1.dp, GeoBorder),
                                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White)
                                ) {
                                    Icon(Icons.Default.Share, contentDescription = "Share", modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("SHARE", fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                                }
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(48.dp))
                }
                
                // Teams In Room
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        Text("TEAMS IN ROOM", fontSize = 14.sp, fontWeight = FontWeight.Black, color = Color.White, letterSpacing = 1.sp)
                        Text("${joinedTeams.size} / $maxTeams TEAMS", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = GeoTextSecondary, letterSpacing = 1.sp)
                    }
                }
                
                items(joinedTeams) { team ->
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
                        colors = CardDefaults.cardColors(containerColor = GeoSurface),
                        shape = RoundedCornerShape(16.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, if (team.isHost) GeoAccentAmber.copy(alpha=0.3f) else GeoBorder)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                                Box(modifier = Modifier.size(40.dp).background(GeoSurfaceVariant, CircleShape).border(2.dp, team.color, CircleShape), contentAlignment = Alignment.Center) {
                                    Text(team.name.take(1), fontSize = 16.sp, fontWeight = FontWeight.Black, color = Color.White)
                                }
                                Column {
                                    Text(team.name, fontSize = 14.sp, fontWeight = FontWeight.Black, color = Color.White, letterSpacing = 1.sp)
                                    if (team.isHost) {
                                        Text("👑 HOST", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = GeoAccentAmber, letterSpacing = 1.sp)
                                    } else {
                                        Text("READY", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = GeoAccentEmerald, letterSpacing = 1.sp)
                                    }
                                }
                            }
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Box(modifier = Modifier.size(6.dp).background(GeoAccentEmerald, CircleShape))
                                Text("ONLINE", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = GeoTextSecondary)
                            }
                        }
                    }
                }
                
                items(emptySlots) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 12.dp)
                            .height(72.dp)
                            .background(GeoSurfaceVariant.copy(alpha = 0.5f), RoundedCornerShape(16.dp))
                            .border(1.dp, GeoBorder, RoundedCornerShape(16.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("+", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = GeoTextSecondary)
                            Text("WAITING FOR TEAM", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = GeoTextSecondary, letterSpacing = 2.sp)
                        }
                    }
                }
                
                item { Spacer(modifier = Modifier.height(32.dp)) }
                
                // Room Settings Summary
                item {
                    Text("AUCTION SETTINGS", fontSize = 12.sp, fontWeight = FontWeight.Black, color = Color.White, letterSpacing = 1.sp, modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp))
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = GeoSurfaceVariant),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                SettingItem("STARTING PURSE", "200 Cr")
                                SettingItem("SQUAD", "12 - 20 PLAYERS")
                                SettingItem("LEGENDS", "8 MAX")
                            }
                            Spacer(modifier = Modifier.height(16.dp))
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                SettingItem("AUCTION TIMER", "10 SEC")
                                SettingItem("BID INCREMENT", "1 Cr")
                                SettingItem("", "") // Spacer for grid alignment
                            }
                            Spacer(modifier = Modifier.height(16.dp))
                            HorizontalDivider(color = GeoBorder)
                            Spacer(modifier = Modifier.height(12.dp))
                            Text("POSITION LIMITS", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = GeoTextSecondary, letterSpacing = 1.sp, modifier = Modifier.padding(bottom = 8.dp))
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("GK 1-3", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.White)
                                Text("DEF 4-8", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.White)
                                Text("MID 4-8", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.White)
                                Text("ATT 2-5", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.White)
                            }
                        }
                    }
                }
                
                item { Spacer(modifier = Modifier.height(24.dp)) }
                
                item {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Box(modifier = Modifier.size(6.dp).background(GeoAccentEmerald, CircleShape))
                        Text("CONNECTED TO SERVER", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = GeoTextSecondary, letterSpacing = 1.sp)
                    }
                }
                
                item { Spacer(modifier = Modifier.height(48.dp)) }
            }
        }
    }
}

@Composable
fun SettingItem(label: String, value: String) {
    if (label.isNotEmpty()) {
        Column {
            Text(label, fontSize = 9.sp, fontWeight = FontWeight.Bold, color = GeoTextSecondary, letterSpacing = 1.sp)
            Text(value, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.White, modifier = Modifier.padding(top = 4.dp))
        }
    } else {
        Spacer(modifier = Modifier.width(60.dp))
    }
}

data class TeamLobbyData(val name: String, val isHost: Boolean, val color: Color)

