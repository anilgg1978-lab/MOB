package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppDatabase
import com.example.data.model.ChatMessage
import com.example.data.model.Destination
import com.example.data.model.FestivalEvent
import com.example.data.model.ItineraryDay
import com.example.data.model.JourneyPlan
import com.example.data.model.MessageSender
import com.example.data.model.PilgrimageRoute
import com.example.data.model.Tradition
import com.example.data.model.UserProfile
import com.example.data.remote.GeminiService
import com.example.data.repository.JourneyRepository
import com.example.data.sample.SampleData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.UUID

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

enum class AppScreen {
    HOME,
    DISCOVER,
    PLANNER,
    ASSISTANT,
    ROUTES,
    FESTIVALS,
    BUDGET,
    MY_JOURNEYS,
    PROFILE,
    ADMIN,
    DESTINATION_DETAIL
}

class MainViewModelFactory(private val application: Application) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
            return MainViewModel(application) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

class MainViewModel(application: Application) : AndroidViewModel(application) {

    val repository: JourneyRepository

    init {
        val db = AppDatabase.getDatabase(application)
        val gemini = GeminiService()
        repository = JourneyRepository(db, gemini)
    }

    // Navigation State
    private val _currentScreen = MutableStateFlow(AppScreen.HOME)
    val currentScreen: StateFlow<AppScreen> = _currentScreen.asStateFlow()

    private val _selectedDestination = MutableStateFlow<Destination?>(null)
    val selectedDestination: StateFlow<Destination?> = _selectedDestination.asStateFlow()

    fun navigateTo(screen: AppScreen) {
        _currentScreen.value = screen
    }

    fun openDestinationDetail(destination: Destination) {
        _selectedDestination.value = destination
        _currentScreen.value = AppScreen.DESTINATION_DETAIL
    }

    // Discovery & Search State
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedTradition = MutableStateFlow(Tradition.ALL)
    val selectedTradition: StateFlow<Tradition> = _selectedTradition.asStateFlow()

    private val _isMapView = MutableStateFlow(false)
    val isMapView: StateFlow<Boolean> = _isMapView.asStateFlow()

    private val _selectedState = MutableStateFlow("All")
    val selectedState: StateFlow<String> = _selectedState.asStateFlow()

    private val _seniorFriendlyFilter = MutableStateFlow(false)
    val seniorFriendlyFilter: StateFlow<Boolean> = _seniorFriendlyFilter.asStateFlow()

    private val _familyFriendlyFilter = MutableStateFlow(false)
    val familyFriendlyFilter: StateFlow<Boolean> = _familyFriendlyFilter.asStateFlow()

    private val _wheelchairFilter = MutableStateFlow(false)
    val wheelchairFilter: StateFlow<Boolean> = _wheelchairFilter.asStateFlow()

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun setSelectedTradition(tradition: Tradition) {
        _selectedTradition.value = tradition
    }

    fun toggleMapView(isMap: Boolean) {
        _isMapView.value = isMap
    }

    fun setSelectedState(state: String) {
        _selectedState.value = state
    }

    fun toggleSeniorFilter() {
        _seniorFriendlyFilter.value = !_seniorFriendlyFilter.value
    }

    fun toggleFamilyFilter() {
        _familyFriendlyFilter.value = !_familyFriendlyFilter.value
    }

    fun toggleWheelchairFilter() {
        _wheelchairFilter.value = !_wheelchairFilter.value
    }

    val destinations: StateFlow<List<Destination>> = MutableStateFlow(repository.allDestinations).asStateFlow()
    val pilgrimageRoutes: List<PilgrimageRoute> = repository.allPilgrimageRoutes
    val festivals: List<FestivalEvent> = repository.allFestivals

    val savedDestinationIds: StateFlow<List<String>> = repository.savedDestinationIds
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    val savedJourneys: StateFlow<List<JourneyPlan>> = repository.savedJourneys
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun toggleSaveDestination(destId: String) {
        viewModelScope.launch {
            val isSaved = savedDestinationIds.value.contains(destId)
            repository.toggleSaveDestination(destId, isSaved)
            _userNotification.value = if (isSaved) "Removed from Saved Places" else "Saved to Wishlist ✨"
        }
    }

    // AI Journey Planner Form State
    val plannerStartLocation = MutableStateFlow("Pune")
    val plannerDestination = MutableStateFlow("Shirdi & Trimbakeshwar")
    val plannerDays = MutableStateFlow(3)
    val plannerTravelers = MutableStateFlow(2)
    val plannerBudgetInr = MutableStateFlow(18000)
    val plannerPreference = MutableStateFlow("Spiritual Peace & Historical")
    val plannerIsSeniorFriendly = MutableStateFlow(true)
    val plannerIsFamilyFriendly = MutableStateFlow(true)
    val plannerAccessibilityNeeds = MutableStateFlow("Ground floor / minimal stairs")
    val plannerFoodPreference = MutableStateFlow("Pure Vegetarian / Satvik")
    val plannerAccommodationTier = MutableStateFlow("Comfortable Ashram / 3-Star Guest House")
    val plannerNaturalText = MutableStateFlow("")

    private val _isGeneratingPlan = MutableStateFlow(false)
    val isGeneratingPlan: StateFlow<Boolean> = _isGeneratingPlan.asStateFlow()

    private val _generatedPlan = MutableStateFlow<JourneyPlan?>(null)
    val generatedPlan: StateFlow<JourneyPlan?> = _generatedPlan.asStateFlow()

    fun prefillPlanner(destName: String) {
        plannerDestination.value = destName
        _currentScreen.value = AppScreen.PLANNER
    }

    fun generateItinerary() {
        viewModelScope.launch {
            _isGeneratingPlan.value = true
            try {
                val plan = repository.generateItinerary(
                    startLocation = plannerStartLocation.value,
                    destination = plannerDestination.value,
                    daysCount = plannerDays.value,
                    travelers = plannerTravelers.value,
                    budgetInr = plannerBudgetInr.value,
                    preference = plannerPreference.value,
                    isSeniorFriendly = plannerIsSeniorFriendly.value,
                    isFamilyFriendly = plannerIsFamilyFriendly.value,
                    accessibilityNeeds = plannerAccessibilityNeeds.value,
                    foodPreference = plannerFoodPreference.value,
                    accommodationTier = plannerAccommodationTier.value,
                    naturalLanguagePrompt = plannerNaturalText.value
                )
                _generatedPlan.value = plan
                _userNotification.value = "Journey Itinerary Generated! 🌟"
            } catch (e: Exception) {
                _userNotification.value = "Error generating itinerary. Please try again."
            } finally {
                _isGeneratingPlan.value = false
            }
        }
    }

    fun modifyItinerary(modificationType: String) {
        val current = _generatedPlan.value ?: return
        viewModelScope.launch {
            _isGeneratingPlan.value = true
            when (modificationType) {
                "senior" -> {
                    plannerIsSeniorFriendly.value = true
                    plannerAccessibilityNeeds.value = "Wheelchair & Battery buggies"
                    plannerNaturalText.value = "Optimize for senior citizens with spacious rest intervals."
                }
                "family" -> {
                    plannerIsFamilyFriendly.value = true
                    plannerNaturalText.value = "Include kid-friendly dining and relaxed schedules."
                }
                "reduce_budget" -> {
                    plannerBudgetInr.value = (plannerBudgetInr.value * 0.75).toInt()
                    plannerAccommodationTier.value = "Subsidized Trust Guest House / Ashram"
                    plannerNaturalText.value = "Reduce budget using subsidized trust dining and accommodations."
                }
                "route_optimize" -> {
                    plannerNaturalText.value = "Strictly sequence destinations along the fastest direct highway to save driving time."
                }
            }
            generateItinerary()
        }
    }

    fun saveCurrentJourney() {
        val plan = _generatedPlan.value ?: return
        viewModelScope.launch {
            repository.saveJourney(plan)
            _userNotification.value = "Journey saved to My Dashboard! 🧳"
        }
    }

    fun deleteSavedJourney(id: String) {
        viewModelScope.launch {
            repository.deleteJourney(id)
            _userNotification.value = "Journey removed."
        }
    }

    fun toggleChecklistItem(itemId: String) {
        val plan = _generatedPlan.value ?: return
        val updatedChecklist = plan.packingChecklist.map {
            if (it.id == itemId) it.copy(isCompleted = !it.isCompleted) else it
        }
        val updatedPlan = plan.copy(packingChecklist = updatedChecklist)
        _generatedPlan.value = updatedPlan
        viewModelScope.launch {
            repository.saveJourney(updatedPlan)
        }
    }

    // AI Assistant Chatbot State
    private val _chatMessages = MutableStateFlow<List<ChatMessage>>(
        listOf(
            ChatMessage(
                id = "m1",
                sender = MessageSender.AI,
                text = "Peace be upon you! I am **FaithJourney AI**, your respectful spiritual travel assistant.\n\nI can help you explore sacred destinations across all traditions, understand dress codes and historical significance, suggest nearby guest houses, or tailor your pilgrimage itinerary. How can I guide you today?",
                suggestedPrompts = listOf(
                    "What is the dress code at Golden Temple?",
                    "Plan a 3-day spiritual trip from Pune",
                    "Wheelchair accessibility at Kashi Vishwanath",
                    "Best time to visit Bodh Gaya"
                )
            )
        )
    )
    val chatMessages: StateFlow<List<ChatMessage>> = _chatMessages.asStateFlow()

    private val _isAssistantThinking = MutableStateFlow(false)
    val isAssistantThinking: StateFlow<Boolean> = _isAssistantThinking.asStateFlow()

    fun sendChatMessage(text: String) {
        if (text.isBlank()) return
        val userMsg = ChatMessage(UUID.randomUUID().toString(), MessageSender.USER, text)
        _chatMessages.value = _chatMessages.value + userMsg

        viewModelScope.launch {
            _isAssistantThinking.value = true
            val history = _chatMessages.value.map {
                (if (it.sender == MessageSender.USER) "user" else "model") to it.text
            }
            val context = _selectedDestination.value?.name ?: "FaithJourney Travel Platform"
            val aiResponseText = repository.askAssistant(history, text, context)

            val aiMsg = ChatMessage(
                id = UUID.randomUUID().toString(),
                sender = MessageSender.AI,
                text = aiResponseText,
                suggestedPrompts = listOf(
                    "Show nearby vegetarian dining",
                    "Optimize route for seniors",
                    "What festivals are coming up?"
                )
            )
            _chatMessages.value = _chatMessages.value + aiMsg
            _isAssistantThinking.value = false
        }
    }

    // User Profile & Preferences
    private val _userProfile = MutableStateFlow(UserProfile())
    val userProfile: StateFlow<UserProfile> = _userProfile.asStateFlow()

    fun updateProfile(profile: UserProfile) {
        _userProfile.value = profile
        _userNotification.value = "Profile preferences updated!"
    }

    // Currency selection for budget
    val selectedCurrency = MutableStateFlow("INR (₹)")
    val currencyRate = MutableStateFlow(1.0) // 1.0 for INR, 0.012 for USD, 0.011 for EUR

    fun setCurrency(currency: String) {
        selectedCurrency.value = currency
        currencyRate.value = when (currency) {
            "USD ($)" -> 0.012
            "EUR (€)" -> 0.011
            "GBP (£)" -> 0.0095
            else -> 1.0
        }
    }

    // Notification / Toast banner
    private val _userNotification = MutableStateFlow<String?>(null)
    val userNotification: StateFlow<String?> = _userNotification.asStateFlow()

    fun clearNotification() {
        _userNotification.value = null
    }

    // Admin Stats & Simulated Actions
    val adminTotalUsers = MutableStateFlow(18420)
    val adminActiveUsers = MutableStateFlow(3240)
    val adminItinerariesGenerated = MutableStateFlow(12890)
    val adminPopularSearches = MutableStateFlow(listOf("Varanasi Ganga Aarti", "Amritsar Langar", "Ajmer Urs 2027", "Bodh Gaya Meditation", "Shirdi Samadhi"))

    init {
        // Create an initial sample plan so the user can immediately explore rich itineraries
        generateInitialSamplePlan()
    }

    private fun generateInitialSamplePlan() {
        viewModelScope.launch {
            val sample = repository.generateItinerary(
                startLocation = "Pune",
                destination = "Shirdi & Trimbakeshwar",
                daysCount = 3,
                travelers = 2,
                budgetInr = 18000,
                preference = "Spiritual Peace & Historical",
                isSeniorFriendly = true,
                isFamilyFriendly = true,
                accessibilityNeeds = "Elevator & minimal walking",
                foodPreference = "Pure Vegetarian / Satvik",
                accommodationTier = "Comfortable Trust Guest House",
                naturalLanguagePrompt = "Include Darshan and local satvik prasad dining"
            )
            _generatedPlan.value = sample
        }
    }
}
