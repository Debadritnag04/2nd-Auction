package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateRoomScreen(
    onNavigateToLobby: () -> Unit,
    onNavigateBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Column {
                        Text("CREATE ROOM", fontSize = 16.sp, fontWeight = FontWeight.Black, letterSpacing = 2.sp, color = Color.White)
                        Text("Configure your auction before inviting your teams.", fontSize = 10.sp, color = GeoTextSecondary)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = GeoBackground)
            )
        },
        bottomBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(GeoSurface)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "You can invite other teams after creating the room.",
                    fontSize = 10.sp,
                    color = GeoTextSecondary,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                Button(
                    onClick = onNavigateToLobby,
                    modifier = Modifier.fillMaxWidth().height(64.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = GeoAccentEmerald)
                ) {
                    Text("SAVE & PROCEED TO LOBBY", fontSize = 14.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp, color = Color.White)
                }
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(GeoBackground)
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            
            // SECTION 1: ROOM DETAILS
            item {
                GeoSectionCard(title = "ROOM DETAILS") {
                    GeoTextField(label = "TEAM NAME", placeholder = "Enter team name")
                    Spacer(modifier = Modifier.height(12.dp))
                    GeoTextField(label = "TEAM COLOUR", placeholder = "Select Colour")
                    Spacer(modifier = Modifier.height(12.dp))
                    GeoTextField(label = "TEAM BADGE", placeholder = "Select Badge")
                }
            }
            
            // SECTION 2: AUCTION SETTINGS
            item {
                GeoSectionCard(title = "AUCTION SETTINGS") {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        GeoTextField(label = "STARTING PURSE", placeholder = "200 Cr", modifier = Modifier.weight(1f))
                        GeoTextField(label = "AUCTION TIMER", placeholder = "10 sec", modifier = Modifier.weight(1f))
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    GeoTextField(label = "BID INCREMENT", placeholder = "1 Cr")
                }
            }
            
            // SECTION 3: SQUAD RULES
            item {
                GeoSectionCard(title = "SQUAD RULES") {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        GeoTextField(label = "MINIMUM PLAYERS", placeholder = "12", modifier = Modifier.weight(1f))
                        GeoTextField(label = "MAXIMUM PLAYERS", placeholder = "20", modifier = Modifier.weight(1f))
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    Text("POSITION LIMITS", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = GeoTextSecondary, letterSpacing = 1.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        GeoRangeField(label = "GOALKEEPERS", min = "1", max = "3", modifier = Modifier.weight(1f))
                        GeoRangeField(label = "DEFENDERS", min = "4", max = "8", modifier = Modifier.weight(1f))
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        GeoRangeField(label = "MIDFIELDERS", min = "4", max = "8", modifier = Modifier.weight(1f))
                        GeoRangeField(label = "ATTACKERS", min = "2", max = "5", modifier = Modifier.weight(1f))
                    }
                }
            }
            
            // SECTION 4: LEGENDS
            item {
                GeoSectionCard(title = "LEGENDS") {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("LEGENDS", fontSize = 12.sp, fontWeight = FontWeight.Black, color = GeoAccentAmber)
                            Text("Allow legendary football players in the auction.", fontSize = 10.sp, color = GeoTextSecondary)
                        }
                        Switch(
                            checked = true, 
                            onCheckedChange = { },
                            colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = GeoAccentAmber)
                        )
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    GeoTextField(label = "MAX LEGENDS PER TEAM", placeholder = "8")
                }
            }
            
            // SECTION 5: ADVANCED SETTINGS
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = GeoSurfaceVariant),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("ADVANCED SETTINGS", fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp, color = GeoTextSecondary)
                        Icon(Icons.Default.KeyboardArrowDown, contentDescription = "Expand", tint = GeoTextSecondary)
                    }
                }
            }
        }
    }
}

@Composable
fun GeoSectionCard(title: String, content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = GeoSurface),
        border = androidx.compose.foundation.BorderStroke(1.dp, GeoBorder),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
            Text(
                text = title,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.5.sp,
                color = Color.White,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            content()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GeoTextField(label: String, placeholder: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Text(label, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp, color = GeoTextSecondary, modifier = Modifier.padding(bottom = 4.dp))
        OutlinedTextField(
            value = "",
            onValueChange = {},
            placeholder = { Text(placeholder, color = Color.White.copy(alpha = 0.5f), fontSize = 14.sp) },
            modifier = Modifier.fillMaxWidth().height(52.dp),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = GeoSurfaceVariant,
                unfocusedContainerColor = GeoSurfaceVariant,
                focusedBorderColor = GeoAccentEmerald,
                unfocusedBorderColor = GeoBorder,
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White
            )
        )
    }
}

@Composable
fun GeoRangeField(label: String, min: String, max: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Text(label, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp, color = GeoTextSecondary, modifier = Modifier.padding(bottom = 4.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .background(GeoSurfaceVariant, RoundedCornerShape(12.dp))
                .border(1.dp, GeoBorder, RoundedCornerShape(12.dp))
                .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(min, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Box(modifier = Modifier.width(12.dp).height(2.dp).background(GeoTextSecondary))
            Text(max, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.White)
        }
    }
}

