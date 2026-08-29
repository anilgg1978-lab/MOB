package com.example.data.remote

import android.util.Log
import com.example.BuildConfig
import com.example.data.model.ActivityItem
import com.example.data.model.BudgetBreakdown
import com.example.data.model.ChecklistItem
import com.example.data.model.ItineraryDay
import com.example.data.model.JourneyPlan
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID
import java.util.concurrent.TimeUnit

class GeminiService {

    private val client = OkHttpClient.Builder()
        .connectTimeout(60, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .writeTimeout(60, TimeUnit.SECONDS)
        .build()

    private val jsonMediaType = "application/json; charset=utf-8".toMediaType()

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
        naturalLanguagePrompt: String = ""
    ): JourneyPlan = withContext(Dispatchers.IO) {
        val apiKey = BuildConfig.GEMINI_API_KEY
        if (apiKey.isBlank() || apiKey == "MY_GEMINI_API_KEY") {
            Log.d("GeminiService", "No custom API key, using smart spiritual planner engine")
            return@withContext buildSmartOfflineItinerary(
                startLocation, destination, daysCount, travelers, budgetInr,
                preference, isSeniorFriendly, isFamilyFriendly, accessibilityNeeds,
                foodPreference, accommodationTier, naturalLanguagePrompt
            )
        }

        val systemPrompt = """
            You are FaithJourney AI, a respectful, culturally inclusive religious tourism planner.
            Generate a detailed $daysCount-day spiritual itinerary from $startLocation to $destination.
            Travelers: $travelers, Total Budget: INR $budgetInr, Style: $preference.
            Senior Friendly: $isSeniorFriendly, Family Friendly: $isFamilyFriendly, Accessibility: $accessibilityNeeds, Food: $foodPreference, Stay: $accommodationTier.
            Additional notes: $naturalLanguagePrompt.

            Format ONLY as a valid JSON object matching this schema:
            {
              "title": "Itinerary Title",
              "routeOptimizationNotes": "Notes on sequence and transport",
              "days": [
                {
                  "dayNumber": 1,
                  "title": "Arrival & Sacred Darshan",
                  "fromLocation": "...",
                  "toLocation": "...",
                  "travelDistanceKm": 120,
                  "travelTime": "2.5 hours",
                  "activities": [
                    {
                      "timeSlot": "Morning",
                      "title": "...",
                      "locationName": "...",
                      "description": "...",
                      "suggestedDuration": "2 hours",
                      "travelTip": "..."
                    }
                  ],
                  "stayRecommendation": "...",
                  "mealSuggestion": "...",
                  "estimatedDayCostInr": 2500
                }
              ],
              "budget": {
                "transportCost": 5000,
                "accommodationCost": 6000,
                "mealsCost": 4000,
                "activitiesAndPoojaCost": 2000,
                "bufferAndEmergency": 3000
              },
              "culturalGuidelines": ["...", "..."],
              "packingChecklist": [
                {"task": "Head scarf / rumal", "category": "Clothing"}
              ]
            }
        """.trimIndent()

        try {
            val requestBodyJson = JSONObject().apply {
                val contents = JSONArray().apply {
                    put(JSONObject().apply {
                        val parts = JSONArray().apply {
                            put(JSONObject().put("text", systemPrompt))
                        }
                        put("parts", parts)
                    })
                }
                put("contents", contents)
                put("generationConfig", JSONObject().apply {
                    put("temperature", 0.3)
                    put("responseMimeType", "application/json")
                })
            }

            val request = Request.Builder()
                .url("https://generativelanguage.googleapis.com/v1beta/models/gemini-3.5-flash:generateContent?key=$apiKey")
                .post(requestBodyJson.toString().toRequestBody(jsonMediaType))
                .build()

            val response = client.newCall(request).execute()
            val respBody = response.body?.string() ?: ""
            if (response.isSuccessful && respBody.isNotBlank()) {
                val parsed = parseGeminiItineraryResponse(
                    respBody, startLocation, destination, daysCount,
                    travelers, budgetInr, preference, isSeniorFriendly,
                    isFamilyFriendly, accessibilityNeeds, foodPreference, accommodationTier
                )
                if (parsed != null) return@withContext parsed
            }
        } catch (e: Exception) {
            Log.e("GeminiService", "API error during itinerary generation", e)
        }

        // Fallback to rich offline planner
        return@withContext buildSmartOfflineItinerary(
            startLocation, destination, daysCount, travelers, budgetInr,
            preference, isSeniorFriendly, isFamilyFriendly, accessibilityNeeds,
            foodPreference, accommodationTier, naturalLanguagePrompt
        )
    }

    suspend fun chatWithAssistant(
        conversationHistory: List<Pair<String, String>>, // sender ("user" or "model"), message
        userMessage: String,
        destinationContext: String = ""
    ): String = withContext(Dispatchers.IO) {
        val apiKey = BuildConfig.GEMINI_API_KEY
        if (apiKey.isBlank() || apiKey == "MY_GEMINI_API_KEY") {
            return@withContext getOfflineChatResponse(userMessage, destinationContext)
        }

        val systemInstruction = """
            You are 'FaithJourney AI', an intelligent, respectful, culturally neutral and factual religious tourism guide.
            Your role:
            1. Answer questions about sacred destinations, traditions, festivals, prayer times, dress codes, accessibility, and facilities across ALL world religions (Hinduism, Islam, Christianity, Sikhism, Buddhism, Jainism, Judaism, Sufism, Bahá'í, etc.).
            2. Distinguish historical/cultural facts from spiritual beliefs respectfully.
            3. Provide practical, family-friendly, and senior-friendly travel tips.
            4. Keep responses concise, warm, structured with bullet points where appropriate.
            Current Context: $destinationContext
        """.trimIndent()

        try {
            val contents = JSONArray()
            conversationHistory.takeLast(6).forEach { (sender, text) ->
                contents.put(JSONObject().apply {
                    put("role", if (sender == "user") "user" else "model")
                    put("parts", JSONArray().put(JSONObject().put("text", text)))
                })
            }
            contents.put(JSONObject().apply {
                put("role", "user")
                put("parts", JSONArray().put(JSONObject().put("text", "$userMessage\n(System instructions: $systemInstruction)")))
            })

            val requestJson = JSONObject().apply {
                put("contents", contents)
            }

            val request = Request.Builder()
                .url("https://generativelanguage.googleapis.com/v1beta/models/gemini-3.5-flash:generateContent?key=$apiKey")
                .post(requestJson.toString().toRequestBody(jsonMediaType))
                .build()

            val response = client.newCall(request).execute()
            val respString = response.body?.string() ?: ""
            if (response.isSuccessful) {
                val json = JSONObject(respString)
                val candidates = json.optJSONArray("candidates")
                if (candidates != null && candidates.length() > 0) {
                    val content = candidates.getJSONObject(0).optJSONObject("content")
                    val parts = content?.optJSONArray("parts")
                    if (parts != null && parts.length() > 0) {
                        return@withContext parts.getJSONObject(0).optString("text", "")
                    }
                }
            }
        } catch (e: Exception) {
            Log.e("GeminiService", "Chat call error", e)
        }

        return@withContext getOfflineChatResponse(userMessage, destinationContext)
    }

    private fun parseGeminiItineraryResponse(
        rawJsonString: String,
        startLoc: String,
        dest: String,
        days: Int,
        travelers: Int,
        budget: Int,
        pref: String,
        senior: Boolean,
        family: Boolean,
        access: String,
        food: String,
        stay: String
    ): JourneyPlan? {
        try {
            val root = JSONObject(rawJsonString)
            val candidates = root.optJSONArray("candidates")
            val candidate = candidates?.optJSONObject(0)
            val content = candidate?.optJSONObject("content")
            val parts = content?.optJSONArray("parts")
            val text = parts?.optJSONObject(0)?.optString("text") ?: return null

            val cleaned = text.trim()
                .removePrefix("```json")
                .removePrefix("```")
                .removeSuffix("```")
                .trim()

            val planObj = JSONObject(cleaned)
            val title = planObj.optString("title", "$days-Day Sacred Journey to $dest")
            val routeNotes = planObj.optString("routeOptimizationNotes", "Optimized for minimal travel fatigue and early morning prayer slots.")

            val daysList = mutableListOf<ItineraryDay>()
            val daysArr = planObj.optJSONArray("days")
            if (daysArr != null) {
                for (i in 0 until daysArr.length()) {
                    val dObj = daysArr.getJSONObject(i)
                    val actList = mutableListOf<ActivityItem>()
                    val actArr = dObj.optJSONArray("activities")
                    if (actArr != null) {
                        for (j in 0 until actArr.length()) {
                            val aObj = actArr.getJSONObject(j)
                            actList.add(
                                ActivityItem(
                                    timeSlot = aObj.optString("timeSlot", "Morning"),
                                    title = aObj.optString("title", "Visit Shrine"),
                                    locationName = aObj.optString("locationName", dest),
                                    description = aObj.optString("description", "Spiritual exploration and peaceful reflection."),
                                    suggestedDuration = aObj.optString("suggestedDuration", "2.5 hours"),
                                    travelTip = aObj.optString("travelTip", "Remove shoes, dress modestly.")
                                )
                            )
                        }
                    }
                    daysList.add(
                        ItineraryDay(
                            dayNumber = dObj.optInt("dayNumber", i + 1),
                            title = dObj.optString("title", "Day ${i + 1}"),
                            fromLocation = dObj.optString("fromLocation", if (i == 0) startLoc else dest),
                            toLocation = dObj.optString("toLocation", dest),
                            travelDistanceKm = dObj.optInt("travelDistanceKm", 150),
                            travelTime = dObj.optString("travelTime", "3 hours"),
                            activities = actList,
                            stayRecommendation = dObj.optString("stayRecommendation", stay),
                            mealSuggestion = dObj.optString("mealSuggestion", food),
                            estimatedDayCostInr = dObj.optInt("estimatedDayCostInr", budget / days)
                        )
                    )
                }
            }

            val bObj = planObj.optJSONObject("budget")
            val budgetBreakdown = if (bObj != null) {
                BudgetBreakdown(
                    transportCost = bObj.optInt("transportCost", (budget * 0.35).toInt()),
                    accommodationCost = bObj.optInt("accommodationCost", (budget * 0.35).toInt()),
                    mealsCost = bObj.optInt("mealsCost", (budget * 0.15).toInt()),
                    activitiesAndPoojaCost = bObj.optInt("activitiesAndPoojaCost", (budget * 0.10).toInt()),
                    bufferAndEmergency = bObj.optInt("bufferAndEmergency", (budget * 0.05).toInt())
                )
            } else {
                BudgetBreakdown(
                    (budget * 0.35).toInt(),
                    (budget * 0.35).toInt(),
                    (budget * 0.15).toInt(),
                    (budget * 0.10).toInt(),
                    (budget * 0.05).toInt()
                )
            }

            val guidelines = mutableListOf<String>()
            val gArr = planObj.optJSONArray("culturalGuidelines")
            if (gArr != null) {
                for (i in 0 until gArr.length()) guidelines.add(gArr.getString(i))
            } else {
                guidelines.add("Wear modest attire covering shoulders and knees.")
                guidelines.add("Remove footwear outside holy sanctums.")
                guidelines.add("Carry a light head covering / scarf.")
            }

            val checklist = mutableListOf<ChecklistItem>()
            val cArr = planObj.optJSONArray("packingChecklist")
            if (cArr != null) {
                for (i in 0 until cArr.length()) {
                    val cObj = cArr.getJSONObject(i)
                    checklist.add(
                        ChecklistItem(
                            id = "c_${UUID.randomUUID()}",
                            task = cObj.optString("task", "Essential item"),
                            category = cObj.optString("category", "General")
                        )
                    )
                }
            }

            if (checklist.isEmpty()) {
                checklist.add(ChecklistItem("c1", "Government Photo ID proof & Darshan pass", "Documents"))
                checklist.add(ChecklistItem("c2", "Modest traditional attire & extra head scarf", "Clothing"))
                checklist.add(ChecklistItem("c3", "Slip-on walking footwear with thick socks", "Essentials"))
                checklist.add(ChecklistItem("c4", "Personal prescribed medications & first aid", "Health"))
                checklist.add(ChecklistItem("c5", "Small cash for offerings and local transport", "Essentials"))
            }

            return JourneyPlan(
                id = UUID.randomUUID().toString(),
                title = title,
                startLocation = startLoc,
                destination = dest,
                numberOfDays = days,
                numberOfTravelers = travelers,
                targetBudgetInr = budget,
                travelPreference = pref,
                isSeniorFriendly = senior,
                isFamilyFriendly = family,
                accessibilityRequirements = access,
                foodPreference = food,
                accommodationTier = stay,
                days = daysList,
                budgetBreakdown = budgetBreakdown,
                culturalGuidelines = guidelines,
                packingChecklist = checklist,
                routeOptimizationNotes = routeNotes
            )
        } catch (e: Exception) {
            Log.e("GeminiService", "Failed to parse Gemini JSON output", e)
            return null
        }
    }

    private fun buildSmartOfflineItinerary(
        startLoc: String,
        dest: String,
        days: Int,
        travelers: Int,
        budget: Int,
        pref: String,
        senior: Boolean,
        family: Boolean,
        access: String,
        food: String,
        stay: String,
        notes: String
    ): JourneyPlan {
        val daysList = mutableListOf<ItineraryDay>()
        val startName = if (startLoc.isBlank()) "Your City" else startLoc
        val targetName = if (dest.isBlank()) "Sacred Hub" else dest

        for (d in 1..days) {
            val isFirstDay = (d == 1)
            val isLastDay = (d == days)
            val acts = mutableListOf<ActivityItem>()

            if (isFirstDay) {
                acts.add(
                    ActivityItem(
                        timeSlot = "Morning",
                        title = "Sacred Departure & Journey Onset",
                        locationName = "$startName → $targetName",
                        description = "Depart in comfortable morning hours. Planned rest stop for refreshments and tea.",
                        suggestedDuration = "3.5 hours transit",
                        travelTip = if (senior) "Take frequent 15-min stretch breaks for senior passengers." else "Keep digital boarding/booking passes handy."
                    )
                )
                acts.add(
                    ActivityItem(
                        timeSlot = "Afternoon",
                        title = "Check-in & Rest Period",
                        locationName = "$stay ($targetName)",
                        description = "Settle into your accommodation. Enjoy a clean $food lunch and refresh.",
                        suggestedDuration = "2 hours",
                        travelTip = "Ask reception for temple queue timings and battery cart vouchers."
                    )
                )
                acts.add(
                    ActivityItem(
                        timeSlot = "Evening",
                        title = "Sunset Prayer / Evening Aarti & Orientation Walk",
                        locationName = "$targetName Main Sanctum",
                        description = "Experience the tranquil evening hymns, light offerings, and soak in the spiritual ambiance.",
                        suggestedDuration = "2.5 hours",
                        travelTip = "Arrive 45 minutes before the main prayer ritual for peaceful seating."
                    )
                )
            } else if (isLastDay) {
                acts.add(
                    ActivityItem(
                        timeSlot = "Morning",
                        title = "Auspicious Dawn Darshan & Meditation",
                        locationName = "$targetName Sacred Sanctum",
                        description = "Quiet early morning meditation and final prayers in the serene dawn light.",
                        suggestedDuration = "2.5 hours",
                        travelTip = "Best time for photography of historic architecture from exterior viewpoints."
                    )
                )
                acts.add(
                    ActivityItem(
                        timeSlot = "Afternoon",
                        title = "Sacred Prasadam & Local Heritage Souvenirs",
                        locationName = "$targetName Heritage Market",
                        description = "Purchase authentic blessed offerings (Prasad), traditional handicrafts, and pure herbal incense.",
                        suggestedDuration = "2 hours",
                        travelTip = "Ensure prasad sweets are hygienically sealed for travel."
                    )
                )
                acts.add(
                    ActivityItem(
                        timeSlot = "Evening",
                        title = "Return Journey & Journey Reflection",
                        locationName = "$targetName → $startName",
                        description = "Comfortable return transit with cherished memories and spiritual rejuvenation.",
                        suggestedDuration = "3.5 hours transit",
                        travelTip = "Reflect on spiritual insights gathered during the pilgrimage."
                    )
                )
            } else {
                acts.add(
                    ActivityItem(
                        timeSlot = "Morning",
                        title = "Deep Heritage & Historical Exploration",
                        locationName = "$targetName Ancient Shrines & Monasteries",
                        description = "Guided exploration of historical stone inscriptions, sacred ponds, and ancient architectural carvings.",
                        suggestedDuration = "3 hours",
                        travelTip = if (access.isNotBlank()) "Wheelchair accessible ramps and electric buggies available at Gate 2." else "Wear comfortable slip-on socks for walking on stone courtyards."
                    )
                )
                acts.add(
                    ActivityItem(
                        timeSlot = "Afternoon",
                        title = "Community Service (Langar/Annadanam) & Peaceful Study",
                        locationName = "Community Dining Hall & Spiritual Library",
                        description = "Participate in or partake of wholesome community meals served with selfless devotion.",
                        suggestedDuration = "2 hours",
                        travelTip = "Experience the humility and universal equality of community dining."
                    )
                )
                acts.add(
                    ActivityItem(
                        timeSlot = "Evening",
                        title = "Devotional Music, Qawwali or Chanting Session",
                        locationName = "Cultural Pavilion / Sacred Courtyard",
                        description = "Immerse in soul-stirring devotional music, meditative flute melodies, or sacred scripture recitations.",
                        suggestedDuration = "2.5 hours",
                        travelTip = "Maintain silent reverence; sitting cushions provided."
                    )
                )
            }

            daysList.add(
                ItineraryDay(
                    dayNumber = d,
                    title = if (d == 1) "Day 1: Arrival & Spiritual Orientation" else if (d == days) "Day $d: Farewell & Dawn Reflection" else "Day $d: Heritage, Rituals & Deep Peace",
                    fromLocation = if (d == 1) startName else targetName,
                    toLocation = if (d == days) startName else targetName,
                    travelDistanceKm = if (d == 1 || d == days) 160 else 30,
                    travelTime = if (d == 1 || d == days) "3.5 hours" else "45 mins",
                    activities = acts,
                    stayRecommendation = "$stay near $targetName",
                    mealSuggestion = "$food authentic local pilgrim meals",
                    estimatedDayCostInr = budget / days
                )
            )
        }

        val transport = (budget * 0.35).toInt()
        val accommodation = (budget * 0.35).toInt()
        val meals = (budget * 0.15).toInt()
        val activities = (budget * 0.08).toInt()
        val buffer = budget - (transport + accommodation + meals + activities)

        val checklist = listOf(
            ChecklistItem("c1", "Official Government Photo ID (Aadhaar / Passport)", "Documents"),
            ChecklistItem("c2", "Confirmed Darshan / Entry e-passes", "Documents"),
            ChecklistItem("c3", "Modest traditional cotton clothing & extra head coverings", "Clothing"),
            ChecklistItem("c4", "Easy slip-on walking shoes + thick cotton socks", "Essentials"),
            ChecklistItem("c5", "Prescribed medications & basic first aid kit", "Health"),
            ChecklistItem("c6", "Refillable insulated water bottle & oral rehydration packets", "Health"),
            ChecklistItem("c7", "Power bank, mobile charger & compact flashlight", "Essentials"),
            ChecklistItem("c8", "Sacred prayer bead (Mala / Tasbih / Rosary) if desired", "Spiritual")
        )

        val guidelines = listOf(
            "Maintain silence and reverent behavior inside sanctum sanctuaries.",
            "Dress modestly with shoulders, chest, and knees fully covered.",
            "Remove shoes and leather items before entering sacred precincts.",
            "Follow non-intrusive photography etiquette; respect signposted restrictions.",
            "Support local artisans and ethical pilgrim community shops."
        )

        val routeNotes = if (senior) {
            "Senior-Friendly Optimized: Minimal daily walking, early morning low-crowd darshan slots, verified ground-floor elevator stays, and frequent transit rest pauses."
        } else if (family) {
            "Family-Friendly Optimized: Balanced pacing for children and elders, certified clean dining stops, and engaging historical narratives."
        } else {
            "Optimized Route: Streamlined sequence reducing backtrack transit, with dedicated periods for quiet contemplation."
        }

        return JourneyPlan(
            id = UUID.randomUUID().toString(),
            title = "$days-Day Meaningful Spiritual Journey to $targetName",
            startLocation = startName,
            destination = targetName,
            numberOfDays = days,
            numberOfTravelers = travelers,
            targetBudgetInr = budget,
            travelPreference = pref,
            isSeniorFriendly = senior,
            isFamilyFriendly = family,
            accessibilityRequirements = access,
            foodPreference = food,
            accommodationTier = stay,
            days = daysList,
            budgetBreakdown = BudgetBreakdown(transport, accommodation, meals, activities, buffer),
            culturalGuidelines = guidelines,
            packingChecklist = checklist,
            routeOptimizationNotes = routeNotes
        )
    }

    private fun getOfflineChatResponse(query: String, context: String): String {
        val q = query.lowercase()
        return when {
            q.contains("dress") || q.contains("wear") || q.contains("cloth") -> {
                "**Sacred Dress Code Guidelines:**\n\n• **All Traditions:** Modesty is universally respected across temples, mosques, churches, gurdwaras, and monasteries. Ensure shoulders, chest, and knees are covered.\n• **Sikh Gurudwaras (e.g. Golden Temple):** Covering the head with a scarf or rumal is mandatory for everyone. Remove shoes and socks, and wash feet before entry.\n• **Hindu Temples (e.g. Tirupati, Kashi Vishwanath):** Traditional Indian clothing (Dhoti/Kurta for men, Saree/Salwar for women) is preferred or required in inner sanctums.\n• **Mosques & Sufi Shrines (e.g. Ajmer Sharif):** Head covering (cap/scarf) and modest full-length clothing are customary.\n• **Jain Temples (e.g. Dilwara, Palitana):** Leather accessories (belts, wallets, bags) are strictly forbidden."
            }
            q.contains("senior") || q.contains("elderly") || q.contains("old") || q.contains("wheelchair") -> {
                "**Senior & Accessibility Accommodations:**\n\n1. **Wheelchair Access & Battery Buggies:** Most major pilgrimage complexes like Kashi Vishwanath Corridor, Golden Temple, and Shirdi Sansthan offer free battery-operated carts and dedicated wheelchair assistance at entrance gates.\n2. **Special Fast-Track Queues:** Senior citizens (above 60-65) can access special priority queues at Tirupati Balaji, Shirdi, and Vaishno Devi.\n3. **Palanquin (Doli) Services:** Mountain shrines like Palitana (Shatrunjaya Hill) and Hemkund Sahib have registered Doli bearers with regulated rates.\n4. **Recommended Advice:** Schedule temple visits during early morning (6:00 AM - 8:00 AM) to avoid midday heat and heavy crowds."
            }
            q.contains("food") || q.contains("langar") || q.contains("veg") || q.contains("diet") -> {
                "**Spiritual Dining & Dietary Options:**\n\n• **Langar at Gurudwaras:** Free, freshly cooked wholesome vegetarian meals (Guru Ka Langar) are served 24/7 to everyone regardless of faith.\n• **Satvik & Temple Prasad:** Consecrated meals (Nitya Annadanam at Tirupati, Shirdi Solar Prasadalaya, Kashi temple) are cooked with pure ingredients without onion and garlic.\n• **Jain Bhojanalayas:** Available in places like Mount Abu and Palitana, serving meals strictly prepared before sunset according to Jain culinary traditions.\n• **Halal & Kosher:** Major cities and Sufi corridors offer certified Halal dining, while heritage spots like Mattancherry Jew Town in Kochi offer vegetarian and heritage options."
            }
            q.contains("budget") || q.contains("cost") || q.contains("money") || q.contains("inr") -> {
                "**Pilgrimage Budgeting Tips:**\n\n• **Subsidized Pilgrim Dharmashalas:** Trust-run accommodations (e.g. TTD Srinivasam, SGPC Sarai, Shirdi Bhakta Niwas) offer clean rooms from ₹300 to ₹1,200 per night.\n• **Free & Modest Meals:** Most sacred sites offer subsidized or free sanctified meals (Langar/Annadanam).\n• **Average 3-Day Budget (per person):**\n  - Budget/Ashram Style: ₹3,500 – ₹6,000\n  - Comfortable Heritage: ₹9,000 – ₹15,000\n  - Luxury Spiritual Retreat: ₹20,000+"
            }
            q.contains("festival") || q.contains("event") -> {
                "**Major Sacred Festivals across Traditions:**\n\n• **Dev Deepawali (Varanasi):** 1 million glowing lamps along the Ganges during Kartik Purnima (Nov).\n• **Urs of Gharib Nawaz (Ajmer):** Spiritual Sufi celebration with Qawwali poetry in Rajab (Jan/Feb).\n• **Gurpurab (Amritsar):** Sacred illumination of the Golden Temple and grand Langar during full moon.\n• **Buddha Purnima (Bodh Gaya):** Global peace chanting under the Bodhi Tree in May.\n• **Feast of Our Lady of Good Health (Velankanni):** 10-day coastal chariot festival (Aug-Sep)."
            }
            else -> {
                "FaithJourney AI is here to assist your sacred journey! Whether you need information on **historical significance**, **nearby holy sites**, **dress codes**, **family-friendly routes**, or **budget optimization**, feel free to ask. How may I assist your pilgrimage planning today?"
            }
        }
    }
}
