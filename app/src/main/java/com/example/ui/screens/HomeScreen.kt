package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.CompassCalibration
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Route
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.data.model.Destination
import com.example.data.model.Tradition
import com.example.ui.components.DestinationCard
import com.example.ui.components.FestivalCard
import com.example.ui.components.PilgrimageRouteCard
import com.example.ui.components.TraditionFilterChips
import com.example.ui.theme.GoldDark
import com.example.ui.theme.GoldLight
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.IvorySurfaceVariant
import com.example.ui.theme.NavyDeep
import com.example.ui.theme.NavySurface
import com.example.ui.theme.TealSacred
import com.example.ui.viewmodel.AppScreen
import com.example.ui.viewmodel.MainViewModel

@Composable
fun HomeScreen(
    viewModel: MainViewModel,
    modifier: Modifier = Modifier
) {
    val destinations by viewModel.destinations.collectAsState()
    val savedIds by viewModel.savedDestinationIds.collectAsState()
    val selectedTradition by viewModel.selectedTradition.collectAsState()

    var naturalSearchPrompt by remember { mutableStateOf("") }
    var expandedFaqIndex by remember { mutableStateOf<Int?>(null) }

    val filteredDestinations = remember(destinations, selectedTradition) {
        if (selectedTradition == Tradition.ALL) destinations
        else destinations.filter { it.tradition == selectedTradition }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .testTag("home_screen"),
        contentPadding = PaddingValues(bottom = 90.dp)
    ) {
        // Hero Banner Section
        item {
            HeroBanner(
                searchPrompt = naturalSearchPrompt,
                onSearchPromptChange = { naturalSearchPrompt = it },
                onPlanWithPrompt = { prompt ->
                    if (prompt.isNotBlank()) {
                        viewModel.plannerNaturalText.value = prompt
                        viewModel.navigateTo(AppScreen.PLANNER)
                    } else {
                        viewModel.navigateTo(AppScreen.PLANNER)
                    }
                },
                onExploreClick = { viewModel.navigateTo(AppScreen.DISCOVER) }
            )
        }

        // Quick Feature Shortcuts (Routes, Festivals, Budget, Chat)
        item {
            QuickShortcutsRow(
                onNavigate = { viewModel.navigateTo(it) }
            )
        }

        // Filter by Tradition Header & Chips
        item {
            Spacer(modifier = Modifier.height(16.dp))
            SectionHeader(
                title = "Explore by Spiritual Tradition",
                subtitle = "Discover holy places across all world faiths and spiritual heritages",
                actionText = "View All",
                onAction = { viewModel.navigateTo(AppScreen.DISCOVER) }
            )
            TraditionFilterChips(
                selectedTradition = selectedTradition,
                onSelect = { viewModel.setSelectedTradition(it) }
            )
        }

        // Featured Sacred Destinations Carousel
        item {
            Spacer(modifier = Modifier.height(8.dp))
            SectionHeader(
                title = "Sacred & Historic Destinations",
                subtitle = "Revered sanctums, UNESCO heritage sites, and tranquil shrines",
                actionText = "Explore More (${filteredDestinations.size})",
                onAction = { viewModel.navigateTo(AppScreen.DISCOVER) }
            )

            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                modifier = Modifier.padding(vertical = 8.dp)
            ) {
                items(filteredDestinations) { dest ->
                    DestinationCard(
                        destination = dest,
                        isSaved = savedIds.contains(dest.id),
                        onCardClick = { viewModel.openDestinationDetail(dest) },
                        onToggleSave = { viewModel.toggleSaveDestination(dest.id) },
                        modifier = Modifier.width(280.dp)
                    )
                }
            }
        }

        // How FaithJourney AI Works (3-step Guide)
        item {
            Spacer(modifier = Modifier.height(20.dp))
            HowItWorksSection(
                onStartPlanning = { viewModel.navigateTo(AppScreen.PLANNER) }
            )
        }

        // Sacred Pilgrimage Routes Carousel
        item {
            Spacer(modifier = Modifier.height(20.dp))
            SectionHeader(
                title = "Curated Pilgrimage Circuits",
                subtitle = "Multi-day spiritual trails, holy circuits, and historic journeys",
                actionText = "See All Circuits",
                onAction = { viewModel.navigateTo(AppScreen.ROUTES) }
            )

            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                modifier = Modifier.padding(vertical = 8.dp)
            ) {
                items(viewModel.pilgrimageRoutes) { route ->
                    PilgrimageRouteCard(
                        route = route,
                        onClick = {
                            viewModel.plannerDestination.value = route.title
                            viewModel.plannerDays.value = route.recommendedDays
                            viewModel.navigateTo(AppScreen.PLANNER)
                        },
                        modifier = Modifier.width(300.dp)
                    )
                }
            }
        }

        // Upcoming Festivals & Sacred Events
        item {
            Spacer(modifier = Modifier.height(20.dp))
            SectionHeader(
                title = "Sacred Festivals & Congregations",
                subtitle = "Auspicious timings, holy celebrations, and cultural gatherings",
                actionText = "Festival Calendar",
                onAction = { viewModel.navigateTo(AppScreen.FESTIVALS) }
            )

            Column(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                viewModel.festivals.take(3).forEach { festival ->
                    FestivalCard(
                        festival = festival,
                        onPlanTrip = {
                            viewModel.prefillPlanner("${festival.name} at ${festival.location}")
                        }
                    )
                }
            }
        }

        // Inclusivity & Respectful Neutrality Statement
        item {
            Spacer(modifier = Modifier.height(24.dp))
            InclusivityStatementCard()
        }

        // Traveler Testimonials
        item {
            Spacer(modifier = Modifier.height(20.dp))
            SectionHeader(
                title = "Traveler Reflections",
                subtitle = "Voices of pilgrims who discovered peace through FaithJourney AI"
            )
            TestimonialsRow()
        }

        // FAQs Section
        item {
            Spacer(modifier = Modifier.height(20.dp))
            SectionHeader(
                title = "Frequently Asked Questions",
                subtitle = "Common questions about pilgrimage planning and platform ethics"
            )
            Column(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                viewModel.repository.allFaqs.forEachIndexed { index, (q, a) ->
                    val isExpanded = (expandedFaqIndex == index)
                    Card(
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                expandedFaqIndex = if (isExpanded) null else index
                            }
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = q,
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.weight(1f)
                                )
                                Icon(
                                    imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                    contentDescription = null,
                                    tint = GoldPrimary
                                )
                            }
                            AnimatedVisibility(visible = isExpanded) {
                                Column {
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(
                                        text = a,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        lineHeight = 18.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun HeroBanner(
    searchPrompt: String,
    onSearchPromptChange: (String) -> Unit,
    onPlanWithPrompt: (String) -> Unit,
    onExploreClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(340.dp)
    ) {
        // High quality spiritual hero background
        AsyncImage(
            model = "https://images.unsplash.com/photo-1561361513-2d000a50f0dc?w=1200&auto=format&fit=crop&q=80",
            contentDescription = "FaithJourney AI Hero",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // Dark sacred gradient overlay
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            NavyDeep.copy(alpha = 0.82f),
                            NavyDeep.copy(alpha = 0.94f)
                        )
                    )
                )
        )

        // Content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = GoldPrimary.copy(alpha = 0.25f),
                    border = androidx.compose.foundation.BorderStroke(1.dp, GoldLight.copy(alpha = 0.5f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text("✨", fontSize = 12.sp)
                        Text(
                            text = "AI-POWERED SACRED TOURISM PLATFORM",
                            color = GoldLight,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "Discover Sacred Places.\nPlan Meaningful Journeys.",
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontWeight = FontWeight.ExtraBold,
                        lineHeight = 28.sp
                    ),
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Personalized pilgrimage itineraries, route optimization, festival alerts, and verified cultural guidance — neutral and inclusive of all world traditions.",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.85f),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            // Interactive Prompt Field & Actions
            Column {
                OutlinedTextField(
                    value = searchPrompt,
                    onValueChange = onSearchPromptChange,
                    placeholder = {
                        Text(
                            "e.g. 4-day senior-friendly trip to Varanasi with ₹20,000 budget...",
                            color = Color.White.copy(alpha = 0.6f),
                            fontSize = 12.sp
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = null,
                            tint = GoldLight,
                            modifier = Modifier.size(18.dp)
                        )
                    },
                    trailingIcon = {
                        if (searchPrompt.isNotBlank()) {
                            IconButton(onClick = { onPlanWithPrompt(searchPrompt) }) {
                                Icon(
                                    imageVector = Icons.Default.Search,
                                    contentDescription = "Search",
                                    tint = GoldLight
                                )
                            }
                        }
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedContainerColor = Color.Black.copy(alpha = 0.45f),
                        unfocusedContainerColor = Color.Black.copy(alpha = 0.35f),
                        focusedBorderColor = GoldLight,
                        unfocusedBorderColor = Color.White.copy(alpha = 0.3f)
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("hero_prompt_input"),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = { onPlanWithPrompt(searchPrompt) },
                        colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("hero_plan_cta")
                    ) {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            "Plan My Journey",
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            fontSize = 13.sp
                        )
                    }

                    OutlinedButton(
                        onClick = onExploreClick,
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color.White.copy(alpha = 0.6f)),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("hero_explore_cta")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Explore,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Explore Places", fontSize = 13.sp, color = Color.White)
                    }
                }
            }
        }
    }
}

@Composable
fun QuickShortcutsRow(
    onNavigate: (AppScreen) -> Unit
) {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 1.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp, horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            val shortcuts = listOf(
                Triple("AI Planner", Icons.Default.AutoAwesome, AppScreen.PLANNER),
                Triple("Circuits", Icons.Default.Route, AppScreen.ROUTES),
                Triple("Festivals", Icons.Default.CalendarMonth, AppScreen.FESTIVALS),
                Triple("Budget", Icons.Default.MonetizationOn, AppScreen.BUDGET),
                Triple("AI Guide", Icons.Default.Chat, AppScreen.ASSISTANT)
            )

            shortcuts.forEach { (label, icon, screen) ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .clickable { onNavigate(screen) }
                        .padding(horizontal = 6.dp, vertical = 4.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primaryContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = label,
                            tint = GoldPrimary,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 11.sp
                        ),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}

@Composable
fun SectionHeader(
    title: String,
    subtitle: String? = null,
    actionText: String? = null,
    onAction: (() -> Unit)? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface
            )
            if (subtitle != null) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
        if (actionText != null && onAction != null) {
            TextButton(
                onClick = onAction,
                contentPadding = PaddingValues(horizontal = 8.dp)
            ) {
                Text(
                    text = actionText,
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = GoldPrimary
                )
                Icon(
                    imageVector = Icons.Default.ChevronRight,
                    contentDescription = null,
                    tint = GoldPrimary,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}

@Composable
fun HowItWorksSection(
    onStartPlanning: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("🕊️", fontSize = 20.sp)
                Text(
                    text = "How FaithJourney AI Works",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            val steps = listOf(
                Triple("1. Choose Sacred Path", "Select holy places, traditions, festivals, or natural search query.", "🕉️☪️✝️"),
                Triple("2. AI Customizes Itinerary", "Optimizes routes, budget, senior/family needs, and dietary preferences.", "🤖✨"),
                Triple("3. Journey in Peace", "Follow day-by-day darshan timings, cultural etiquette, and offline notes.", "🧳🕊️")
            )

            steps.forEach { (title, desc, emoji) ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier.size(36.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(emoji, fontSize = 16.sp)
                        }
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = title,
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = desc,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
            Button(
                onClick = onStartPlanning,
                colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Start Planning Your Pilgrimage", fontWeight = FontWeight.Bold, color = Color.White)
            }
        }
    }
}

@Composable
fun InclusivityStatementCard() {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = NavySurface),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.VerifiedUser,
                    contentDescription = null,
                    tint = GoldLight,
                    modifier = Modifier.size(20.dp)
                )
                Text(
                    text = "Inclusive & Respectful Neutrality",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "FaithJourney AI is founded on deep reverence for all world religions and spiritual paths. We present verified historical, cultural, and practical travel facts without promoting or favoring any particular faith. Every pilgrim is welcomed with dignity.",
                style = MaterialTheme.typography.bodySmall,
                color = Color.White.copy(alpha = 0.85f),
                lineHeight = 18.sp
            )

            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                listOf("🕉️ Hindu", "☪️ Muslim", "✝️ Christian", "ੴ Sikh", "☸️ Buddhist", "🪷 Jain", "✡️ Jewish", "⭐ Bahá'í").forEach {
                    Text(text = it, fontSize = 11.sp, color = GoldLight, fontWeight = FontWeight.Medium)
                }
            }
        }
    }
}

@Composable
fun TestimonialsRow() {
    val testimonials = listOf(
        Triple(
            "“The senior-friendly itinerary for Varanasi was a blessing for my elderly parents. Ground-floor stays and battery buggy assistance made everything effortless.”",
            "Ananya S., Bengaluru",
            "Trip to Varanasi & Sarnath"
        ),
        Triple(
            "“FaithJourney AI helped our interfaith group discover both the Golden Temple and Ajmer Sharif with complete cultural respect and seamless logistics.”",
            "David & Rahil, London",
            "North India Spiritual Corridor"
        ),
        Triple(
            "“The budget breakdown and pure vegetarian dining recommendations in Mount Abu and Palitana were 100% accurate. Highly recommended!”",
            "Bhavik Shah, Ahmedabad",
            "Jain Tirth Pilgrimage"
        )
    )

    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.padding(vertical = 8.dp)
    ) {
        items(testimonials) { (quote, author, trip) ->
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier.width(260.dp)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = "★★★★★",
                        color = GoldPrimary,
                        fontSize = 14.sp
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = quote,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 4,
                        overflow = TextOverflow.Ellipsis,
                        lineHeight = 16.sp
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = author,
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = GoldPrimary
                    )
                    Text(
                        text = trip,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
