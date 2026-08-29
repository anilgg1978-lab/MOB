package com.example.data.model

enum class Tradition(val displayName: String, val iconEmoji: String) {
    ALL("All Traditions", "✨"),
    HINDUISM("Hinduism", "🕉️"),
    ISLAM("Islam & Sufism", "☪️"),
    CHRISTIANITY("Christianity", "✝️"),
    SIKHISM("Sikhism", "ੴ"),
    BUDDHISM("Buddhism", "☸️"),
    JAINISM("Jainism", "🪷"),
    JUDAISM("Judaism", "✡️"),
    BAHAI("Bahá'í Faith", "⭐"),
    INTERFAITH("Interfaith & Spiritual", "🕊️")
}

data class Destination(
    val id: String,
    val name: String,
    val nativeName: String = "",
    val tradition: Tradition,
    val city: String,
    val state: String,
    val country: String = "India",
    val latitude: Double,
    val longitude: Double,
    val shortDescription: String,
    val about: String,
    val history: String,
    val culturalSignificance: String,
    val architecture: String,
    val visitorGuidelines: String,
    val bestTimeToVisit: String,
    val suggestedDurationHours: Double,
    val rating: Double,
    val reviewCount: Int,
    val imageUrl: String,
    val tags: List<String> = emptyList(),
    val isFamilyFriendly: Boolean = true,
    val isSeniorFriendly: Boolean = true,
    val isWheelchairAccessible: Boolean = true,
    val entryFee: String = "Free / Modest Donation",
    val dressingGuidelines: String = "Modest attire, covered head/shoulders, remove footwear",
    val nearbyHotels: List<NearbyService> = emptyList(),
    val nearbyRestaurants: List<NearbyService> = emptyList(),
    val nearbyServices: List<NearbyService> = emptyList(),
    val faqs: List<Pair<String, String>> = emptyList()
)

data class NearbyService(
    val name: String,
    val type: ServiceType,
    val distance: String,
    val rating: Double,
    val address: String,
    val highlight: String
)

enum class ServiceType(val label: String, val iconEmoji: String) {
    HOTEL("Stay / Dharmashala", "🏨"),
    RESTAURANT("Pure Dining", "🍽️"),
    HOSPITAL("Hospital / Medical", "🏥"),
    ATM("ATM / Banking", "🏧"),
    TRANSIT("Transit Station", "🚆"),
    PARKING("Parking Facility", "🅿️")
}

data class FestivalEvent(
    val id: String,
    val name: String,
    val tradition: Tradition,
    val monthRange: String,
    val specificDate: String,
    val location: String,
    val state: String,
    val description: String,
    val culturalSignificance: String,
    val rituals: List<String>,
    val tips: String,
    val isUpcoming: Boolean = true
)

data class PilgrimageRoute(
    val id: String,
    val title: String,
    val subtitle: String,
    val tradition: Tradition,
    val startingPoint: String,
    val endingPoint: String,
    val totalDistanceKm: Int,
    val recommendedDays: Int,
    val keyStops: List<String>,
    val summary: String,
    val highlight: String,
    val imageUrl: String
)

data class ActivityItem(
    val timeSlot: String, // "Morning", "Afternoon", "Evening"
    val title: String,
    val locationName: String,
    val description: String,
    val suggestedDuration: String,
    val travelTip: String
)

data class ItineraryDay(
    val dayNumber: Int,
    val title: String,
    val fromLocation: String,
    val toLocation: String,
    val travelDistanceKm: Int,
    val travelTime: String,
    val activities: List<ActivityItem>,
    val stayRecommendation: String,
    val mealSuggestion: String,
    val estimatedDayCostInr: Int
)

data class BudgetBreakdown(
    val transportCost: Int,
    val accommodationCost: Int,
    val mealsCost: Int,
    val activitiesAndPoojaCost: Int,
    val bufferAndEmergency: Int
) {
    val totalEstimatedCost: Int get() = transportCost + accommodationCost + mealsCost + activitiesAndPoojaCost + bufferAndEmergency
}

data class ChecklistItem(
    val id: String,
    val task: String,
    val category: String, // "Documents", "Clothing", "Essentials", "Spiritual"
    val isCompleted: Boolean = false
)

data class JourneyPlan(
    val id: String,
    val title: String,
    val startLocation: String,
    val destination: String,
    val numberOfDays: Int,
    val numberOfTravelers: Int,
    val targetBudgetInr: Int,
    val travelPreference: String,
    val isSeniorFriendly: Boolean,
    val isFamilyFriendly: Boolean,
    val accessibilityRequirements: String,
    val foodPreference: String,
    val accommodationTier: String,
    val days: List<ItineraryDay>,
    val budgetBreakdown: BudgetBreakdown,
    val culturalGuidelines: List<String>,
    val packingChecklist: List<ChecklistItem>,
    val routeOptimizationNotes: String,
    val createdAtTimestamp: Long = System.currentTimeMillis()
)

data class ChatMessage(
    val id: String,
    val sender: MessageSender,
    val text: String,
    val timestamp: Long = System.currentTimeMillis(),
    val suggestedPrompts: List<String> = emptyList()
)

enum class MessageSender {
    USER, AI, SYSTEM
}

data class UserProfile(
    val name: String = "Spiritual Pilgrim",
    val email: String = "pilgrim@faithjourney.ai",
    val preferredLanguage: String = "English",
    val travelStyle: String = "Peaceful & Historical",
    val dietaryPreference: String = "Pure Vegetarian / Satvik",
    val accessibilityNeeds: Boolean = false,
    val isProSubscriber: Boolean = false
)
