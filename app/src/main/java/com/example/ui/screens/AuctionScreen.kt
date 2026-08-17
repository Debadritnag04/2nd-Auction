package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.Team
import com.example.ui.theme.*
import kotlinx.coroutines.launch

enum class AuctionOverlay { NONE, TEAM_VIEW, HISTORY, UNSOLD }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AuctionScreen(
    onAuctionEnd: () -> Unit,
    viewModel: AuctionViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    var currentOverlay by remember { mutableStateOf(AuctionOverlay.NONE) }
    
    val auctionState by viewModel.uiState.collectAsState()
    val sortedTeams = viewModel.getSortedTeams()
    val (inc1, inc2) = viewModel.getDynamicIncrements()
    val maxBidAllowed = viewModel.getCurrentUserPurse()
    val isHost = true

    var bidToastMessage by remember { mutableStateOf("") }
    var showBidToast by remember { mutableStateOf(false) }

    LaunchedEffect(auctionState.currentHighestBid) {
        if (auctionState.currentHighestBid > viewModel.startingPrice && auctionState.currentHighestBidderId != null) {
            bidToastMessage = "NEW BID: ${auctionState.currentHighestBidderId} at ${auctionState.currentHighestBid} Cr"
            showBidToast = true
            kotlinx.coroutines.delay(1500)
            showBidToast = false
        }
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = GeoBackground,
                drawerContentColor = Color.White
            ) {
                Spacer(Modifier.height(24.dp))
                Text("MENU", modifier = Modifier.padding(16.dp), fontSize = 14.sp, fontWeight = FontWeight.Black, color = GeoAccentAmber, letterSpacing = 2.sp)
                HorizontalDivider(color = GeoBorder)
                
                DrawerItem("CURRENT POT", currentOverlay == AuctionOverlay.NONE) {
                    currentOverlay = AuctionOverlay.NONE
                    scope.launch { drawerState.close() }
                }
                DrawerItem("TEAM VIEW", currentOverlay == AuctionOverlay.TEAM_VIEW) {
                    currentOverlay = AuctionOverlay.TEAM_VIEW
                    scope.launch { drawerState.close() }
                }
                DrawerItem("AUCTION HISTORY", currentOverlay == AuctionOverlay.HISTORY) {
                    currentOverlay = AuctionOverlay.HISTORY
                    scope.launch { drawerState.close() }
                }
                DrawerItem("UNSOLD PLAYERS", currentOverlay == AuctionOverlay.UNSOLD) {
                    currentOverlay = AuctionOverlay.UNSOLD
                    scope.launch { drawerState.close() }
                }
                DrawerItem("ROOM INFO", false) { scope.launch { drawerState.close() } }
                
                if (isHost) {
                    Spacer(modifier = Modifier.weight(1f))
                    HorizontalDivider(color = GeoBorder)
                    NavigationDrawerItem(
                        label = { Text("END AUCTION", fontWeight = FontWeight.Bold, color = GeoAccentRed) },
                        selected = false,
                        onClick = onAuctionEnd,
                        colors = NavigationDrawerItemDefaults.colors(unselectedContainerColor = Color.Transparent)
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                }
            }
        }
    ) {
        Scaffold(
            topBar = {
                Column {
                    LivePurseStrip(sortedTeams)
                    Box(modifier = Modifier.fillMaxWidth().height(2.dp).background(Brush.horizontalGradient(listOf(Color.Transparent, GeoAccentAmber, Color.Transparent))))
                    Row(
                        modifier = Modifier.fillMaxWidth().background(GeoBackground).padding(horizontal = 16.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("FOOTBALL AUCTION", fontSize = 16.sp, fontWeight = FontWeight.Black, color = Color.White, letterSpacing = 1.sp)
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Box(modifier = Modifier.size(8.dp).background(GeoAccentRed, CircleShape))
                            Text("LIVE AUCTION", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = GeoAccentRed, letterSpacing = 1.sp)
                        }
                        IconButton(onClick = { scope.launch { drawerState.open() } }, modifier = Modifier.size(28.dp)) {
                            Icon(Icons.Default.Menu, contentDescription = "Menu", tint = Color.White)
                        }
                    }
                    HorizontalDivider(color = GeoBorder)
                }
            },
            bottomBar = {
                CompactTeamSummary(onViewTeam = { currentOverlay = AuctionOverlay.TEAM_VIEW })
            },
            containerColor = GeoBackground
        ) { padding ->
            Box(modifier = Modifier.fillMaxSize().padding(padding)) {
                // Main Fixed-Fit Layout (NO SCROLLING)
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("CURRENT POT", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = GeoTextSecondary, letterSpacing = 2.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    // 3. Current Player Card (Weighted to shrink dynamically on small screens)
                    Box(
                        modifier = Modifier.weight(1f).fillMaxWidth().padding(horizontal = 16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        PremiumPlayerCard()
                    }
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    // 4 & 5. Info Row
                    AuctionInfoRow(
                        startingPrice = viewModel.startingPrice,
                        currentBid = auctionState.currentHighestBid,
                        highestBidder = auctionState.currentHighestBidderId ?: "NONE"
                    )
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    // Timer
                    CircularTimer(
                        seconds = auctionState.timerRemainingSeconds
                    )
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    // 6. Bidding Controls
                    BiddingControls(
                        currentBid = auctionState.currentHighestBid,
                        inc1 = inc1,
                        inc2 = inc2,
                        maxBidAllowed = maxBidAllowed,
                        onBid = { amount -> viewModel.placeBid(amount) }
                    )
                    
                    // 7. Host Controls
                    if (isHost) {
                        Spacer(modifier = Modifier.height(12.dp))
                        HostControls()
                    }
                    
                    Spacer(modifier = Modifier.height(8.dp))
                }
                
                // Overlays
                AnimatedVisibility(
                    visible = currentOverlay != AuctionOverlay.NONE,
                    enter = fadeIn() + slideInVertically { it },
                    exit = fadeOut() + slideOutVertically { it }
                ) {
                    Box(modifier = Modifier.fillMaxSize().background(GeoBackground)) {
                        when (currentOverlay) {
                            AuctionOverlay.TEAM_VIEW -> TeamViewOverlay(onClose = { currentOverlay = AuctionOverlay.NONE })
                            AuctionOverlay.HISTORY -> AuctionHistoryOverlay(onClose = { currentOverlay = AuctionOverlay.NONE })
                            AuctionOverlay.UNSOLD -> UnsoldPlayersOverlay(isHost = isHost, onClose = { currentOverlay = AuctionOverlay.NONE })
                            else -> {}
                        }
                    }
                }
                
                // Bid Toast
                AnimatedVisibility(
                    visible = showBidToast,
                    enter = fadeIn() + slideInVertically(initialOffsetY = { -50 }),
                    exit = fadeOut() + slideOutVertically(targetOffsetY = { -50 }),
                    modifier = Modifier.align(Alignment.TopCenter).padding(top = 16.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .background(GeoAccentEmerald, RoundedCornerShape(20.dp))
                            .border(1.dp, GeoAccentAmber.copy(alpha = 0.5f), RoundedCornerShape(20.dp))
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Text(bidToastMessage, fontSize = 12.sp, fontWeight = FontWeight.Black, color = Color.White, letterSpacing = 1.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun DrawerItem(text: String, selected: Boolean, onClick: () -> Unit) {
    NavigationDrawerItem(
        label = { Text(text, fontWeight = FontWeight.Bold, letterSpacing = 1.sp) },
        selected = selected,
        onClick = onClick,
        colors = NavigationDrawerItemDefaults.colors(
            selectedContainerColor = GeoAccentEmerald.copy(alpha = 0.2f),
            unselectedContainerColor = Color.Transparent,
            selectedTextColor = GeoAccentEmerald,
            unselectedTextColor = Color.White
        )
    )
}

@Composable
fun LivePurseStrip(teams: List<Team>) {
    LazyRow(
        modifier = Modifier.fillMaxWidth().background(GeoSurface).padding(vertical = 10.dp, horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(24.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        items(teams) { team ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.size(10.dp).background(GeoAccentAmber, CircleShape))
                Spacer(modifier = Modifier.width(6.dp))
                Text(team.name, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = GeoTextSecondary)
                Spacer(modifier = Modifier.width(8.dp))
                Text("${team.purseRemaining} Cr", fontSize = 14.sp, fontWeight = FontWeight.Black, color = GeoAccentEmerald)
            }
            Spacer(modifier = Modifier.width(24.dp))
            Box(modifier = Modifier.width(1.dp).height(12.dp).background(GeoBorder))
        }
    }
}

@Composable
fun PremiumPlayerCard() {
    Card(
        modifier = Modifier.fillMaxWidth().fillMaxHeight(), // Takes available space dynamically
        shape = RoundedCornerShape(20.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, GeoAccentAmber.copy(alpha = 0.5f)),
        colors = CardDefaults.cardColors(containerColor = GeoCardBg)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Glow effect
            Box(modifier = Modifier.fillMaxSize().background(Brush.radialGradient(listOf(GeoAccentAmber.copy(alpha = 0.2f), Color.Transparent))))
            
            Row(modifier = Modifier.fillMaxSize().padding(16.dp)) {
                // Left Stat Column
                Column(
                    modifier = Modifier.weight(0.35f).fillMaxHeight(),
                    verticalArrangement = Arrangement.Center
                ) {
                    Text("94", fontSize = 48.sp, fontWeight = FontWeight.Black, color = GeoAccentAmber)
                    Text("ATT", fontSize = 18.sp, fontWeight = FontWeight.Black, color = Color.White, letterSpacing = 2.sp)
                    Spacer(modifier = Modifier.height(16.dp))
                    Box(
                        modifier = Modifier.background(GeoBackground.copy(alpha = 0.5f), RoundedCornerShape(6.dp)).border(1.dp, GeoAccentAmber, RoundedCornerShape(6.dp)).padding(horizontal = 8.dp, vertical = 4.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Menu, contentDescription = null, tint = GeoAccentAmber, modifier = Modifier.size(10.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("LEGEND", fontSize = 10.sp, fontWeight = FontWeight.Black, color = GeoAccentAmber, letterSpacing = 1.sp)
                        }
                    }
                }
                
                // Right Details Column
                Column(
                    modifier = Modifier.weight(0.65f).fillMaxHeight(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.End
                ) {
                    Text("RONALDINHO", fontSize = 28.sp, fontWeight = FontWeight.Black, color = Color.White)
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(modifier = Modifier.size(12.dp).background(Color.Green, CircleShape))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("BRAZIL", fontSize = 12.sp, color = GeoTextSecondary, fontWeight = FontWeight.Bold)
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Menu, contentDescription = null, tint = GeoAccentAmber, modifier = Modifier.size(12.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("ICON SERIES", fontSize = 12.sp, color = GeoTextSecondary, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
fun AuctionInfoRow(startingPrice: Int, currentBid: Int, highestBidder: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.weight(1f)) {
            Text("STARTING PRICE", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = GeoTextSecondary, letterSpacing = 1.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text("$startingPrice Cr", fontSize = 18.sp, fontWeight = FontWeight.Black, color = Color.White)
        }
        
        Box(modifier = Modifier.width(1.dp).height(24.dp).background(GeoBorder))
        
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.weight(1.2f)) {
            Text("CURRENT BID", fontSize = 11.sp, fontWeight = FontWeight.Black, color = GeoTextSecondary, letterSpacing = 1.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text("$currentBid Cr", fontSize = 28.sp, fontWeight = FontWeight.Black, color = GeoAccentAmber)
        }
        
        Box(modifier = Modifier.width(1.dp).height(24.dp).background(GeoBorder))
        
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.weight(1f)) {
            Text("HIGHEST BIDDER", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = GeoTextSecondary, letterSpacing = 1.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text(highestBidder, fontSize = 14.sp, fontWeight = FontWeight.Black, color = Color.White)
        }
    }
}

@Composable
fun CircularTimer(seconds: Int) {
    val isWarning = seconds in 1..5
    
    val animatedColor by animateColorAsState(
        targetValue = if (isWarning) GeoAccentRed else GeoAccentAmber,
        animationSpec = tween(500),
        label = "TimerColor"
    )
    
    val infiniteTransition = rememberInfiniteTransition(label = "TimerPulse")
    val scale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = if (isWarning) 1.15f else 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(500, easing = androidx.compose.animation.core.FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "TimerScale"
    )

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .size(90.dp)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawArc(
                color = GeoSurfaceVariant,
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                style = Stroke(width = 6.dp.toPx())
            )
            drawArc(
                color = animatedColor,
                startAngle = -90f,
                sweepAngle = 360f * (seconds / 10f),
                useCenter = false,
                style = Stroke(width = 6.dp.toPx(), cap = StrokeCap.Round)
            )
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(seconds.toString().padStart(2, '0'), fontSize = 32.sp, fontWeight = FontWeight.Black, color = Color.White)
            Text("SEC", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = animatedColor)
        }
    }
}

@Composable
fun BiddingControls(currentBid: Int, inc1: Int, inc2: Int, maxBidAllowed: Int, onBid: (Int) -> Unit) {
    val centerBid = currentBid + inc1
    
    val canBidInc1 = (currentBid + inc1) <= maxBidAllowed
    val canBidInc2 = (currentBid + inc2) <= maxBidAllowed
    
    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
        colors = CardDefaults.cardColors(containerColor = GeoSurfaceVariant),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text("PLACE YOUR BID", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = GeoTextSecondary, letterSpacing = 2.sp)
            Spacer(modifier = Modifier.height(12.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = { onBid(inc1) },
                    enabled = canBidInc1,
                    modifier = Modifier.weight(1f).height(56.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = GeoSurface, disabledContainerColor = GeoSurface.copy(alpha = 0.5f))
                ) {
                    Text("+$inc1 Cr", fontSize = 16.sp, fontWeight = FontWeight.Black, color = if (canBidInc1) Color.White else GeoTextSecondary)
                }
                
                Button(
                    onClick = { onBid(inc1) },
                    enabled = canBidInc1,
                    modifier = Modifier.weight(1.5f).height(56.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = GeoAccentEmerald, disabledContainerColor = GeoAccentEmerald.copy(alpha = 0.3f))
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("BID", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = if (canBidInc1) Color.White.copy(alpha=0.7f) else GeoTextSecondary, letterSpacing = 1.sp)
                        Text("$centerBid Cr", fontSize = 20.sp, fontWeight = FontWeight.Black, color = if (canBidInc1) Color.White else GeoTextSecondary)
                    }
                }
                
                Button(
                    onClick = { onBid(inc2) },
                    enabled = canBidInc2,
                    modifier = Modifier.weight(1f).height(56.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = GeoSurface, disabledContainerColor = GeoSurface.copy(alpha = 0.5f))
                ) {
                    Text("+$inc2 Cr", fontSize = 16.sp, fontWeight = FontWeight.Black, color = if (canBidInc2) Color.White else GeoTextSecondary)
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("BID INCREMENT: ", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = GeoTextSecondary)
                Text("$inc1 Cr", fontSize = 12.sp, fontWeight = FontWeight.Black, color = GeoAccentAmber)
            }
        }
    }
}

@Composable
fun HostControls() {
    Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(bottom = 8.dp)) {
            Box(modifier = Modifier.weight(1f).height(1.dp).background(GeoBorder))
            Text("HOST CONTROLS", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = GeoTextSecondary, letterSpacing = 2.sp, modifier = Modifier.padding(horizontal = 12.dp))
            Box(modifier = Modifier.weight(1f).height(1.dp).background(GeoBorder))
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedButton(
                onClick = {},
                modifier = Modifier.weight(1f).height(48.dp),
                shape = RoundedCornerShape(12.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, GeoBorder)
            ) {
                Text("UNSOLD", fontSize = 12.sp, fontWeight = FontWeight.Black, color = Color.White)
            }
            Button(
                onClick = {},
                modifier = Modifier.weight(1f).height(48.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = GeoAccentRed)
            ) {
                Text("SELL NOW", fontSize = 12.sp, fontWeight = FontWeight.Black, color = Color.White)
            }
        }
    }
}

@Composable
fun CompactTeamSummary(onViewTeam: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(GeoSurface)
            .border(1.dp, GeoBorder)
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("RIT FC", fontSize = 14.sp, fontWeight = FontWeight.Black, color = Color.White)
                Spacer(modifier = Modifier.width(8.dp))
                Text("84 Cr", fontSize = 14.sp, fontWeight = FontWeight.Black, color = GeoAccentEmerald)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Column(horizontalAlignment = Alignment.End) {
                    Text("PLAYERS", fontSize = 8.sp, fontWeight = FontWeight.Bold, color = GeoTextSecondary)
                    Text("11/20", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.White)
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text("LEGENDS", fontSize = 8.sp, fontWeight = FontWeight.Bold, color = GeoTextSecondary)
                    Text("5/8", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = GeoAccentAmber)
                }
                Text("VIEW TEAM", fontSize = 10.sp, fontWeight = FontWeight.Black, color = GeoAccentEmerald, modifier = Modifier.clickable { onViewTeam() })
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("GK 2/3", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = GeoTextSecondary)
            Text("DEF 4/8", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = GeoTextSecondary)
            Text("MID 3/8", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = GeoTextSecondary)
            Text("ATT 2/5", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = GeoTextSecondary)
        }
    }
}

// --- Overlay Components ---

@Composable
fun OverlayHeader(title: String, onClose: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(title, fontSize = 16.sp, fontWeight = FontWeight.Black, color = Color.White, letterSpacing = 2.sp)
        IconButton(onClick = onClose) {
            Icon(Icons.Default.Close, contentDescription = "Close", tint = Color.White)
        }
    }
    HorizontalDivider(color = GeoBorder)
}

@Composable
fun TeamViewOverlay(onClose: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        OverlayHeader("TEAM VIEW", onClose)
        LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            item { TeamSquadSection("RIT FC", 84, 11) }
            item { TeamSquadSection("THUNDER FC", 112, 9) }
        }
    }
}

@Composable
fun TeamSquadSection(teamName: String, purse: Int, players: Int) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = GeoSurfaceVariant),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(teamName, fontSize = 14.sp, fontWeight = FontWeight.Black, color = Color.White)
                Text("$purse Cr", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = GeoAccentEmerald)
            }
            Text("$players/20 PLAYERS", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = GeoTextSecondary)
            
            Spacer(modifier = Modifier.height(12.dp))
            Text("DEF", fontSize = 10.sp, fontWeight = FontWeight.Black, color = GeoTextSecondary)
            Spacer(modifier = Modifier.height(4.dp))
            SquadPlayerRow("Maldini", "94 OVR", "40 Cr")
            SquadPlayerRow("Hakimi", "84 OVR", "18 Cr")
        }
    }
}

@Composable
fun SquadPlayerRow(name: String, ovr: String, price: String) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(name, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.White)
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Text(ovr, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = GeoAccentAmber)
            Text(price, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = GeoTextSecondary)
        }
    }
}

@Composable
fun AuctionHistoryOverlay(onClose: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        OverlayHeader("AUCTION HISTORY", onClose)
        LazyColumn(contentPadding = PaddingValues(16.dp)) {
            item { HistoryRow("Ronaldinho", "THUNDER FC", "72 Cr") }
            item { HorizontalDivider(color = GeoBorder, modifier = Modifier.padding(vertical = 8.dp)) }
            item { HistoryRow("Modric", "RIT FC", "45 Cr") }
            item { HorizontalDivider(color = GeoBorder, modifier = Modifier.padding(vertical = 8.dp)) }
            item { HistoryRow("Maldini", "MADRID FC", "61 Cr") }
        }
    }
}

@Composable
fun HistoryRow(player: String, team: String, price: String) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        Column {
            Text(player, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Text(team, fontSize = 10.sp, fontWeight = FontWeight.Bold, color = GeoTextSecondary)
        }
        Text(price, fontSize = 14.sp, fontWeight = FontWeight.Black, color = GeoAccentEmerald)
    }
}

@Composable
fun UnsoldPlayersOverlay(isHost: Boolean, onClose: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        OverlayHeader("UNSOLD PLAYERS", onClose)
        LazyColumn(contentPadding = PaddingValues(16.dp)) {
            item { UnsoldPlayerRow("Kroos", "87 OVR", "MID", "42 Cr", isHost) }
            item { HorizontalDivider(color = GeoBorder, modifier = Modifier.padding(vertical = 8.dp)) }
            item { UnsoldPlayerRow("Neymar Jr", "91 OVR", "ATT", "85 Cr", isHost) }
        }
    }
}

@Composable
fun UnsoldPlayerRow(name: String, ovr: String, pos: String, lastValuation: String, isHost: Boolean) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        Column {
            Text(name, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(ovr, fontSize = 10.sp, fontWeight = FontWeight.Bold, color = GeoAccentAmber)
                Text(pos, fontSize = 10.sp, fontWeight = FontWeight.Bold, color = GeoTextSecondary)
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text("LAST VALUATION: $lastValuation", fontSize = 10.sp, fontWeight = FontWeight.Black, color = GeoAccentRed)
        }
        if (isHost) {
            Button(
                onClick = {},
                colors = ButtonDefaults.buttonColors(containerColor = GeoSurfaceVariant),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.height(36.dp)
            ) {
                Text("RE-AUCTION", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color.White)
            }
        }
    }
}
