package com.example.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.FormatListBulleted
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.Destination
import com.example.data.model.Tradition
import com.example.ui.components.DestinationCard
import com.example.ui.components.TraditionFilterChips
import com.example.ui.theme.BuddhistMaroon
import com.example.ui.theme.ChristianBlue
import com.example.ui.theme.GoldDark
import com.example.ui.theme.GoldLight
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.HinduSaffron
import com.example.ui.theme.IslamGreen
import com.example.ui.theme.JainYellow
import com.example.ui.theme.JewishIndigo
import com.example.ui.theme.NavyDeep
import com.example.ui.theme.NavySurface
import com.example.ui.theme.SikhGold
import com.example.ui.theme.TealSacred
import com.example.ui.viewmodel.MainViewModel

@Composable
fun DiscoveryScreen(
    viewModel: MainViewModel,
    modifier: Modifier = Modifier
) {
    val destinations by viewModel.destinations.collectAsState()
    val savedIds by viewModel.savedDestinationIds.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val selectedTradition by viewModel.selectedTradition.collectAsState()
    val isMapView by viewModel.isMapView.collectAsState()
    val seniorFriendly by viewModel.seniorFriendlyFilter.collectAsState()
    val familyFriendly by viewModel.familyFriendlyFilter.collectAsState()
    val wheelchairOnly by viewModel.wheelchairFilter.collectAsState()

    var showFiltersSheet by remember { mutableStateOf(false) }

    val filteredList = remember(
        destinations, searchQuery, selectedTradition, seniorFriendly, familyFriendly, wheelchairOnly
    ) {
        viewModel.repository.filterDestinations(
            searchQuery = searchQuery,
            tradition = selectedTradition,
            stateFilter = "All",
            familyFriendlyOnly = familyFriendly,
            seniorFriendlyOnly = seniorFriendly,
            wheelchairAccessibleOnly = wheelchairOnly
        )
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .testTag("discovery_screen")
    ) {
        // Search & Filter Header
        Surface(
            color = MaterialTheme.colorScheme.surface,
            shadowElevation = 2.dp
        ) {
            Column(modifier = Modifier.padding(top = 12.dp, bottom = 6.dp)) {
                // Search Input
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { viewModel.setSearchQuery(it) },
                    placeholder = {
                        Text("Search sacred places, cities, states, or tags...", fontSize = 13.sp)
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Search",
                            tint = GoldPrimary
                        )
                    },
                    trailingIcon = {
                        if (searchQuery.isNotBlank()) {
                            IconButton(onClick = { viewModel.setSearchQuery("") }) {
                                Icon(imageVector = Icons.Default.Clear, contentDescription = "Clear")
                            }
                        }
                    },
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                        unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f),
                        focusedBorderColor = GoldPrimary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .testTag("discovery_search_input"),
                    singleLine = true
                )

                // Tradition Chips
                TraditionFilterChips(
                    selectedTradition = selectedTradition,
                    onSelect = { viewModel.setSelectedTradition(it) }
                )

                // Toggle View and Accessibility Pill Row
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        FilterChip(
                            selected = seniorFriendly,
                            onClick = { viewModel.toggleSeniorFilter() },
                            label = { Text("👴 Senior", fontSize = 11.sp) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = GoldPrimary,
                                selectedLabelColor = Color.White
                            ),
                            shape = RoundedCornerShape(16.dp)
                        )
                        FilterChip(
                            selected = wheelchairOnly,
                            onClick = { viewModel.toggleWheelchairFilter() },
                            label = { Text("♿ Wheelchair", fontSize = 11.sp) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = GoldPrimary,
                                selectedLabelColor = Color.White
                            ),
                            shape = RoundedCornerShape(16.dp)
                        )
                        FilterChip(
                            selected = familyFriendly,
                            onClick = { viewModel.toggleFamilyFilter() },
                            label = { Text("👨‍👩‍👧 Family", fontSize = 11.sp) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = GoldPrimary,
                                selectedLabelColor = Color.White
                            ),
                            shape = RoundedCornerShape(16.dp)
                        )
                    }

                    // View Mode Switcher
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant
                    ) {
                        Row(modifier = Modifier.padding(2.dp)) {
                            IconButton(
                                onClick = { viewModel.toggleMapView(false) },
                                modifier = Modifier
                                    .size(32.dp)
                                    .background(
                                        if (!isMapView) GoldPrimary else Color.Transparent,
                                        CircleShape
                                    )
                            ) {
                                Icon(
                                    imageVector = Icons.Default.FormatListBulleted,
                                    contentDescription = "List View",
                                    tint = if (!isMapView) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                            IconButton(
                                onClick = { viewModel.toggleMapView(true) },
                                modifier = Modifier
                                    .size(32.dp)
                                    .background(
                                        if (isMapView) GoldPrimary else Color.Transparent,
                                        CircleShape
                                    )
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Map,
                                    contentDescription = "Map View",
                                    tint = if (isMapView) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Count Banner
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Showing ${filteredList.size} Sacred Destinations",
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            if (searchQuery.isNotBlank() || selectedTradition != Tradition.ALL || seniorFriendly || wheelchairOnly || familyFriendly) {
                TextButton(
                    onClick = {
                        viewModel.setSearchQuery("")
                        viewModel.setSelectedTradition(Tradition.ALL)
                        if (seniorFriendly) viewModel.toggleSeniorFilter()
                        if (wheelchairOnly) viewModel.toggleWheelchairFilter()
                        if (familyFriendly) viewModel.toggleFamilyFilter()
                    },
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Text("Reset Filters", fontSize = 11.sp, color = GoldPrimary)
                }
            }
        }

        if (isMapView) {
            // Interactive Map View
            InteractiveSacredMap(
                destinations = filteredList,
                onSelectDestination = { viewModel.openDestinationDetail(it) }
            )
        } else {
            // List View
            if (filteredList.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("🕊️", fontSize = 42.sp)
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "No matching sacred places found",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Try adjusting your search keywords or clearing the tradition filters.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center
                        )
                    }
                }
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(filteredList) { dest ->
                        DestinationCard(
                            destination = dest,
                            isSaved = savedIds.contains(dest.id),
                            onCardClick = { viewModel.openDestinationDetail(dest) },
                            onToggleSave = { viewModel.toggleSaveDestination(dest.id) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun InteractiveSacredMap(
    destinations: List<Destination>,
    onSelectDestination: (Destination) -> Unit
) {
    var highlightedDestination by remember { mutableStateOf(destinations.firstOrNull()) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)
    ) {
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = NavyDeep),
            modifier = Modifier.fillMaxSize()
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                // Sacred Visual Map Canvas
                Canvas(
                    modifier = Modifier
                        .fillMaxSize()
                        .pointerInput(destinations) {
                            detectTapGestures { offset ->
                                // Find closest destination pin
                                val w = size.width
                                val h = size.height
                                val minLat = 8.0
                                val maxLat = 34.0
                                val minLng = 68.0
                                val maxLng = 92.0

                                val closest = destinations.minByOrNull { dest ->
                                    val x = ((dest.longitude - minLng) / (maxLng - minLng) * w).toFloat()
                                    val y = ((1.0 - (dest.latitude - minLat) / (maxLat - minLat)) * h).toFloat()
                                    val distSq = (x - offset.x) * (x - offset.x) + (y - offset.y) * (y - offset.y)
                                    distSq
                                }
                                if (closest != null) {
                                    highlightedDestination = closest
                                }
                            }
                        }
                ) {
                    val w = size.width
                    val h = size.height
                    val minLat = 8.0
                    val maxLat = 34.0
                    val minLng = 68.0
                    val maxLng = 92.0

                    // Draw subtle coordinate grid lines
                    val gridColor = Color.White.copy(alpha = 0.08f)
                    for (i in 1..5) {
                        drawLine(
                            color = gridColor,
                            start = Offset(0f, h * i / 6f),
                            end = Offset(w, h * i / 6f),
                            strokeWidth = 1f
                        )
                        drawLine(
                            color = gridColor,
                            start = Offset(w * i / 6f, 0f),
                            end = Offset(w * i / 6f, h),
                            strokeWidth = 1f
                        )
                    }

                    // Draw connecting pilgrimage route trails
                    val path = Path()
                    var first = true
                    destinations.forEach { dest ->
                        val x = ((dest.longitude - minLng) / (maxLng - minLng) * w).toFloat()
                        val y = ((1.0 - (dest.latitude - minLat) / (maxLat - minLat)) * h).toFloat()
                        if (first) {
                            path.moveTo(x, y)
                            first = false
                        } else {
                            path.lineTo(x, y)
                        }
                    }
                    drawPath(
                        path = path,
                        color = GoldPrimary.copy(alpha = 0.25f),
                        style = Stroke(width = 2f)
                    )

                    // Draw Pins
                    destinations.forEach { dest ->
                        val x = ((dest.longitude - minLng) / (maxLng - minLng) * w).toFloat()
                        val y = ((1.0 - (dest.latitude - minLat) / (maxLat - minLat)) * h).toFloat()

                        val isHighlighted = (dest.id == highlightedDestination?.id)
                        val pinColor = when (dest.tradition) {
                            Tradition.HINDUISM -> HinduSaffron
                            Tradition.ISLAM -> IslamGreen
                            Tradition.CHRISTIANITY -> ChristianBlue
                            Tradition.SIKHISM -> SikhGold
                            Tradition.BUDDHISM -> BuddhistMaroon
                            Tradition.JAINISM -> JainYellow
                            Tradition.JUDAISM -> JewishIndigo
                            else -> GoldPrimary
                        }

                        // Outer pulse ring if highlighted
                        if (isHighlighted) {
                            drawCircle(
                                color = pinColor.copy(alpha = 0.35f),
                                radius = 22f,
                                center = Offset(x, y)
                            )
                        }

                        drawCircle(
                            color = pinColor,
                            radius = if (isHighlighted) 12f else 8f,
                            center = Offset(x, y)
                        )
                        drawCircle(
                            color = Color.White,
                            radius = if (isHighlighted) 4f else 2.5f,
                            center = Offset(x, y)
                        )
                    }
                }

                // Map Legend Overlay
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = Color.Black.copy(alpha = 0.7f),
                    modifier = Modifier
                        .padding(12.dp)
                        .align(Alignment.TopStart)
                ) {
                    Column(modifier = Modifier.padding(8.dp)) {
                        Text("🗺️ Sacred Geography Map", color = GoldLight, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        Text("Tap pins to preview holy shrines", color = Color.White.copy(alpha = 0.7f), fontSize = 9.sp)
                    }
                }

                // Selected Destination Bottom Sheet Card
                if (highlightedDestination != null) {
                    val dest = highlightedDestination!!
                    Card(
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp)
                            .align(Alignment.BottomCenter)
                            .clickable { onSelectDestination(dest) }
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = MaterialTheme.colorScheme.primaryContainer,
                                modifier = Modifier.size(50.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(dest.tradition.iconEmoji, fontSize = 24.sp)
                                }
                            }

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = dest.name,
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.onSurface,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = "📍 ${dest.city}, ${dest.state} • ★ ${dest.rating}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = GoldPrimary
                                )
                                Text(
                                    text = dest.shortDescription,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }

                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = GoldPrimary
                            ) {
                                Text(
                                    text = "View",
                                    color = Color.White,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
