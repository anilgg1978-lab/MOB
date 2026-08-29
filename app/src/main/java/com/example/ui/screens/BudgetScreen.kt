package com.example.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.GoldLight
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.NavyDeep
import com.example.ui.theme.NavySurface
import com.example.ui.theme.TealSacred
import com.example.ui.viewmodel.AppScreen
import com.example.ui.viewmodel.MainViewModel

@Composable
fun BudgetScreen(
    viewModel: MainViewModel,
    modifier: Modifier = Modifier
) {
    val currency by viewModel.selectedCurrency.collectAsState()
    val rate by viewModel.currencyRate.collectAsState()

    var days by remember { mutableIntStateOf(4) }
    var pilgrims by remember { mutableIntStateOf(2) }
    var accommodationTierIndex by remember { mutableIntStateOf(1) } // 0: Ashram (₹600), 1: 3-Star (₹2200), 2: Heritage (₹5000)
    var transportTierIndex by remember { mutableIntStateOf(1) } // 0: Train (₹800/p), 1: Cab (₹2000/p), 2: Flight (₹6000/p)
    var foodPerDayPerPerson by remember { mutableFloatStateOf(600f) }
    var ritualOfferings by remember { mutableFloatStateOf(1500f) }

    val hotelCostPerNight = when (accommodationTierIndex) {
        0 -> 600
        1 -> 2200
        else -> 5000
    }
    val transportCostPerPerson = when (transportTierIndex) {
        0 -> 1000
        1 -> 2500
        else -> 7000
    }

    val totalStayInr = hotelCostPerNight * (days - 1).coerceAtLeast(1) * ((pilgrims + 1) / 2)
    val totalTransportInr = transportCostPerPerson * pilgrims
    val totalFoodInr = (foodPerDayPerPerson * days * pilgrims).toInt()
    val totalRitualsInr = ritualOfferings.toInt()
    val bufferInr = ((totalStayInr + totalTransportInr + totalFoodInr + totalRitualsInr) * 0.10).toInt()
    val totalBudgetInr = totalStayInr + totalTransportInr + totalFoodInr + totalRitualsInr + bufferInr

    val currencySymbol = currency.split(" ").lastOrNull()?.replace("(", "")?.replace(")", "") ?: "₹"

    fun formatCost(inrVal: Int): String {
        val converted = inrVal * rate
        return if (rate == 1.0) "$currencySymbol${"%,d".format(inrVal)}" else "$currencySymbol${"%,.1f".format(converted)}"
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .testTag("budget_screen"),
        contentPadding = PaddingValues(bottom = 90.dp)
    ) {
        // Header
        item {
            Surface(
                color = MaterialTheme.colorScheme.surface,
                shadowElevation = 2.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier.size(38.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Default.MonetizationOn, contentDescription = null, tint = GoldPrimary)
                        }
                    }
                    Column {
                        Text(
                            text = "Pilgrimage Budget Estimator",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Itemized cost calculator & transparent expense planning",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        // Currency Selector
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Currency:", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                listOf("INR (₹)", "USD ($)", "EUR (€)", "GBP (£)").forEach { cur ->
                    FilterChip(
                        selected = (cur == currency),
                        onClick = { viewModel.setCurrency(cur) },
                        label = { Text(cur, fontSize = 11.sp) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = GoldPrimary,
                            selectedLabelColor = Color.White
                        )
                    )
                }
            }
        }

        // Summary Card
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = NavyDeep),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text(
                        text = "ESTIMATED TOTAL PILGRIMAGE COST",
                        color = GoldLight,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = formatCost(totalBudgetInr),
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold),
                        color = Color.White
                    )
                    Text(
                        text = "Approx. ${formatCost(totalBudgetInr / pilgrims)} per person for $days days ($pilgrims travelers)",
                        color = Color.White.copy(alpha = 0.8f),
                        fontSize = 12.sp
                    )
                }
            }
        }

        // Interactive Sliders & Options Card
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Trip Dimensions", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onSurface)
                    Spacer(modifier = Modifier.height(8.dp))

                    // Days Slider
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Duration", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface)
                        Text("$days Days", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = GoldPrimary)
                    }
                    Slider(
                        value = days.toFloat(),
                        onValueChange = { days = it.toInt() },
                        valueRange = 1f..14f,
                        steps = 12,
                        colors = SliderDefaults.colors(thumbColor = GoldPrimary, activeTrackColor = GoldPrimary)
                    )

                    // Pilgrims Slider
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Pilgrims / Travelers", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface)
                        Text("$pilgrims Persons", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = GoldPrimary)
                    }
                    Slider(
                        value = pilgrims.toFloat(),
                        onValueChange = { pilgrims = it.toInt() },
                        valueRange = 1f..8f,
                        steps = 6,
                        colors = SliderDefaults.colors(thumbColor = GoldPrimary, activeTrackColor = GoldPrimary)
                    )

                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Stay Style", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onSurface)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        listOf("Ashram (~₹600)", "3-Star (~₹2,200)", "Heritage (~₹5,000)").forEachIndexed { index, label ->
                            FilterChip(
                                selected = (accommodationTierIndex == index),
                                onClick = { accommodationTierIndex = index },
                                label = { Text(label, fontSize = 10.sp) },
                                colors = FilterChipDefaults.filterChipColors(selectedContainerColor = GoldPrimary, selectedLabelColor = Color.White)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Transit Mode", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onSurface)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        listOf("Train/Bus", "Private Cab", "Flight/Fast").forEachIndexed { index, label ->
                            FilterChip(
                                selected = (transportTierIndex == index),
                                onClick = { transportTierIndex = index },
                                label = { Text(label, fontSize = 10.sp) },
                                colors = FilterChipDefaults.filterChipColors(selectedContainerColor = GoldPrimary, selectedLabelColor = Color.White)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = {
                            viewModel.plannerDays.value = days
                            viewModel.plannerTravelers.value = pilgrims
                            viewModel.plannerBudgetInr.value = totalBudgetInr
                            viewModel.navigateTo(AppScreen.PLANNER)
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Apply Budget & Plan Pilgrimage", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        // Breakdown Card
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Itemized Category Breakdown", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onSurface)
                    Spacer(modifier = Modifier.height(8.dp))

                    val breakdown = listOf(
                        Triple("🏨 Accommodation (${days - 1} Nights)", formatCost(totalStayInr), "Clean rooms / verified trust dharmashala"),
                        Triple("🚗 Transit & Local Cabs", formatCost(totalTransportInr), "Intercity travel & inner sanctum auto fares"),
                        Triple("🍽️ Meals & Satvik Dining", formatCost(totalFoodInr), "3 wholesome vegetarian meals daily"),
                        Triple("🪔 Rituals, Passes & Donations", formatCost(totalRitualsInr), "Suggested modest darshan & aarti offerings"),
                        Triple("🛡️ 10% Emergency Contingency", formatCost(bufferInr), "Safety reserve for unforeseen transit delays")
                    )

                    breakdown.forEach { (label, cost, desc) ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(label, style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onSurface)
                                Text(desc, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            Text(cost, style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold), color = GoldPrimary)
                        }
                    }
                }
            }
        }
    }
}
