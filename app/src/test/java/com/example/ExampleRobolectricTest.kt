package com.example

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.local.AppDatabase
import com.example.data.model.Tradition
import com.example.data.remote.GeminiService
import com.example.data.repository.JourneyRepository
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class ExampleRobolectricTest {

    private lateinit var database: AppDatabase
    private lateinit var repository: JourneyRepository

    @Before
    fun setup() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        database = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        val gemini = GeminiService()
        repository = JourneyRepository(database, gemini)
    }

    @After
    fun tearDown() {
        database.close()
    }

    @Test
    fun testAppNameString() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("FaithJourney AI", appName)
    }

    @Test
    fun testMultiTraditionDestinationsLoaded() {
        val destinations = repository.allDestinations
        assertTrue(destinations.isNotEmpty())

        // Verify representation of major world traditions
        val traditionsPresent = destinations.map { it.tradition }.toSet()
        assertTrue(traditionsPresent.contains(Tradition.HINDUISM))
        assertTrue(traditionsPresent.contains(Tradition.ISLAM))
        assertTrue(traditionsPresent.contains(Tradition.CHRISTIANITY))
        assertTrue(traditionsPresent.contains(Tradition.SIKHISM))
        assertTrue(traditionsPresent.contains(Tradition.BUDDHISM))
        assertTrue(traditionsPresent.contains(Tradition.JAINISM))
    }

    @Test
    fun testDestinationFilteringByTraditionAndSeniorFriendly() {
        val hinduDestinations = repository.filterDestinations(
            tradition = Tradition.HINDUISM
        )
        assertTrue(hinduDestinations.all { it.tradition == Tradition.HINDUISM })

        val seniorFriendlyDestinations = repository.filterDestinations(
            seniorFriendlyOnly = true
        )
        assertTrue(seniorFriendlyDestinations.all { it.isSeniorFriendly })
    }

    @Test
    fun testGenerateItineraryAndRoomPersistence() = runBlocking {
        val itinerary = repository.generateItinerary(
            startLocation = "Pune",
            destination = "Shirdi & Trimbakeshwar",
            daysCount = 3,
            travelers = 2,
            budgetInr = 18000,
            preference = "Spiritual Peace & Historical",
            isSeniorFriendly = true,
            isFamilyFriendly = true,
            accessibilityNeeds = "Elevators and minimal steps",
            foodPreference = "Pure Vegetarian / Satvik",
            accommodationTier = "Comfortable Guest House",
            naturalLanguagePrompt = "Include morning prasad and senior rest time"
        )

        assertNotNull(itinerary)
        assertEquals(3, itinerary.days.size)
        assertTrue(itinerary.budgetBreakdown.totalEstimatedCost > 0)
        assertTrue(itinerary.packingChecklist.isNotEmpty())

        // Save to Room DB
        repository.saveJourney(itinerary)
        val saved = database.savedJourneyDao().getJourneyById(itinerary.id)
        assertNotNull(saved)
        assertEquals(itinerary.title, saved?.title)

        // Delete from Room DB
        repository.deleteJourney(itinerary.id)
        val deleted = database.savedJourneyDao().getJourneyById(itinerary.id)
        assertEquals(null, deleted)
    }

    @Test
    fun testDestinationBookmarkToggle() = runBlocking {
        val destId = "varanasi_kashi"
        // Initially not saved
        assertFalse(database.savedDestinationDao().isDestinationSaved(destId))

        // Save
        repository.toggleSaveDestination(destId, isCurrentlySaved = false)
        assertTrue(database.savedDestinationDao().isDestinationSaved(destId))

        // Remove
        repository.toggleSaveDestination(destId, isCurrentlySaved = true)
        assertFalse(database.savedDestinationDao().isDestinationSaved(destId))
    }
}
