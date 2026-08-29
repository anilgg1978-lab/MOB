package com.example.data.repository

import com.example.data.local.AppDatabase
import com.example.data.local.Converters
import com.example.data.local.SavedDestinationEntity
import com.example.data.model.Destination
import com.example.data.model.FestivalEvent
import com.example.data.model.JourneyPlan
import com.example.data.model.PilgrimageRoute
import com.example.data.model.Tradition
import com.example.data.model.UserProfile
import com.example.data.remote.GeminiService
import com.example.data.sample.SampleData
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class JourneyRepository(
    private val database: AppDatabase,
    private val geminiService: GeminiService
) {
    val allDestinations: List<Destination> = SampleData.destinations
    val allPilgrimageRoutes: List<PilgrimageRoute> = SampleData.pilgrimageRoutes
    val allFestivals: List<FestivalEvent> = SampleData.upcomingFestivals
    val allFaqs = SampleData.faqs

    fun getDestinationById(id: String): Destination? {
        return allDestinations.find { it.id == id }
    }

    fun filterDestinations(
        searchQuery: String = "",
        tradition: Tradition = Tradition.ALL,
        stateFilter: String = "All",
        familyFriendlyOnly: Boolean = false,
        seniorFriendlyOnly: Boolean = false,
        wheelchairAccessibleOnly: Boolean = false
    ): List<Destination> {
        return allDestinations.filter { dest ->
            val matchesQuery = searchQuery.isBlank() ||
                    dest.name.contains(searchQuery, ignoreCase = true) ||
                    dest.city.contains(searchQuery, ignoreCase = true) ||
                    dest.state.contains(searchQuery, ignoreCase = true) ||
                    dest.tags.any { it.contains(searchQuery, ignoreCase = true) }

            val matchesTradition = tradition == Tradition.ALL || dest.tradition == tradition
            val matchesState = stateFilter == "All" || dest.state.equals(stateFilter, ignoreCase = true)
            val matchesFamily = !familyFriendlyOnly || dest.isFamilyFriendly
            val matchesSenior = !seniorFriendlyOnly || dest.isSeniorFriendly
            val matchesWheelchair = !wheelchairAccessibleOnly || dest.isWheelchairAccessible

            matchesQuery && matchesTradition && matchesState && matchesFamily && matchesSenior && matchesWheelchair
        }
    }

    // Local DB Saved Journeys
    val savedJourneys: Flow<List<JourneyPlan>> = database.savedJourneyDao().getAllJourneys().map { entities ->
        entities.map { Converters.entityToJourney(it) }
    }

    suspend fun saveJourney(plan: JourneyPlan) {
        val entity = Converters.journeyToEntity(plan)
        database.savedJourneyDao().insertJourney(entity)
    }

    suspend fun deleteJourney(id: String) {
        database.savedJourneyDao().deleteJourney(id)
    }

    // Bookmarked Destinations
    val savedDestinationIds: Flow<List<String>> = database.savedDestinationDao().getSavedDestinationIds()

    suspend fun toggleSaveDestination(destinationId: String, isCurrentlySaved: Boolean) {
        if (isCurrentlySaved) {
            database.savedDestinationDao().removeSavedDestination(destinationId)
        } else {
            database.savedDestinationDao().saveDestination(SavedDestinationEntity(destinationId))
        }
    }

    suspend fun generateItinerary(
        startLocation: String,
        destination: String,
        daysCount: Int,
        travelers: Int,
        budgetInr: Int,
        preference: String,
        isSeniorFriendly: Boolean,
        isFamilyFriendly: Boolean,
        accessibilityNeeds: String,
        foodPreference: String,
        accommodationTier: String,
        naturalLanguagePrompt: String
    ): JourneyPlan {
        return geminiService.generateItinerary(
            startLocation, destination, daysCount, travelers, budgetInr,
            preference, isSeniorFriendly, isFamilyFriendly, accessibilityNeeds,
            foodPreference, accommodationTier, naturalLanguagePrompt
        )
    }

    suspend fun askAssistant(
        history: List<Pair<String, String>>,
        query: String,
        context: String
    ): String {
        return geminiService.chatWithAssistant(history, query, context)
    }
}
