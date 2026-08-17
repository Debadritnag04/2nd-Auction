package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

@Composable
fun LandingScreen(
    onNavigateToCreateRoom: () -> Unit,
    onNavigateToJoinRoom: () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize().background(GeoBackground)) {
        // Subtle pitch background effect
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(
                    colors = listOf(
                        GeoBackground,
                        GeoBackground,
                        GeoAccentEmerald.copy(alpha = 0.05f),
                        GeoAccentEmerald.copy(alpha = 0.15f)
                    )
                ))
        )
        
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            
            // Top Bar
            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("FOOTBALL", fontSize = 16.sp, fontWeight = FontWeight.Black, color = Color.White, letterSpacing = 2.sp)
                    Text("AUCTION", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = GeoAccentAmber, letterSpacing = 4.sp)
                }
                
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier
                        .background(GeoSurfaceVariant, RoundedCornerShape(50))
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Box(modifier = Modifier.size(6.dp).background(GeoAccentEmerald, CircleShape))
                    Text("ONLINE", fontSize = 9.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp, color = GeoTextSecondary)
                }
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            // Main Hero
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "BUILD YOUR SQUAD.",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Black,
                    color = Color.White,
                    textAlign = TextAlign.Center,
                    lineHeight = 36.sp
                )
                Text(
                    text = "WIN THE AUCTION.",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Black,
                    color = GeoAccentAmber,
                    textAlign = TextAlign.Center,
                    lineHeight = 36.sp
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Text(
                    text = "Create your room, bring your friends together and build your ultimate football squad through a live auction.",
                    fontSize = 14.sp,
                    color = GeoTextSecondary,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 16.dp),
                    lineHeight = 20.sp
                )
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            // CTA Buttons
            Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Button(
                    onClick = onNavigateToCreateRoom,
                    modifier = Modifier.fillMaxWidth().height(64.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = GeoAccentEmerald)
                ) {
                    Text("CREATE ROOM", fontSize = 16.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp, color = Color.White)
                }
                
                OutlinedButton(
                    onClick = onNavigateToJoinRoom,
                    modifier = Modifier.fillMaxWidth().height(64.dp),
                    shape = RoundedCornerShape(16.dp),
                    border = androidx.compose.foundation.BorderStroke(2.dp, GeoSurfaceVariant),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White, containerColor = GeoBackground)
                ) {
                    Text("JOIN ROOM", fontSize = 16.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                }
            }
            
            Spacer(modifier = Modifier.height(48.dp))
            
            // Features Footer
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                FeatureItem("REAL-TIME", "AUCTION")
                Box(modifier = Modifier.width(1.dp).height(24.dp).background(GeoBorder))
                FeatureItem("FC24", "PLAYER POOL")
                Box(modifier = Modifier.width(1.dp).height(24.dp).background(GeoBorder))
                FeatureItem("LIVE", "MULTIPLAYER")
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Text(
                text = "Football Auction • Online Multiplayer",
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                color = GeoBorder,
                letterSpacing = 1.sp
            )
            
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun FeatureItem(title: String, subtitle: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(title, fontSize = 12.sp, fontWeight = FontWeight.Black, color = Color.White)
        Text(subtitle, fontSize = 9.sp, fontWeight = FontWeight.Bold, color = GeoTextSecondary, letterSpacing = 0.5.sp)
    }
}

