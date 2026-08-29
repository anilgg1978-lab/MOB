package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverter
import com.example.data.model.ActivityItem
import com.example.data.model.BudgetBreakdown
import com.example.data.model.ChecklistItem
import com.example.data.model.ItineraryDay
import com.example.data.model.JourneyPlan
import org.json.JSONArray
import org.json.JSONObject

@Entity(tableName = "saved_journeys")
data class SavedJourneyEntity(
    @PrimaryKey val id: String,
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
    val daysJson: String,
    val budgetJson: String,
    val guidelinesJson: String,
    val checklistJson: String,
    val routeNotes: String,
    val createdAt: Long
)

@Entity(tableName = "saved_destinations")
data class SavedDestinationEntity(
    @PrimaryKey val destinationId: String,
    val savedAt: Long = System.currentTimeMillis()
)

class Converters {
    companion object {
        fun journeyToEntity(plan: JourneyPlan): SavedJourneyEntity {
            val daysArr = JSONArray()
            plan.days.forEach { day ->
                val dayObj = JSONObject().apply {
                    put("dayNumber", day.dayNumber)
                    put("title", day.title)
                    put("fromLocation", day.fromLocation)
                    put("toLocation", day.toLocation)
                    put("travelDistanceKm", day.travelDistanceKm)
                    put("travelTime", day.travelTime)
                    put("stayRecommendation", day.stayRecommendation)
                    put("mealSuggestion", day.mealSuggestion)
                    put("estimatedDayCostInr", day.estimatedDayCostInr)

                    val actArr = JSONArray()
                    day.activities.forEach { act ->
                        actArr.put(JSONObject().apply {
                            put("timeSlot", act.timeSlot)
                            put("title", act.title)
                            put("locationName", act.locationName)
                            put("description", act.description)
                            put("suggestedDuration", act.suggestedDuration)
                            put("travelTip", act.travelTip)
                        })
                    }
                    put("activities", actArr)
                }
                daysArr.put(dayObj)
            }

            val budgetObj = JSONObject().apply {
                put("transportCost", plan.budgetBreakdown.transportCost)
                put("accommodationCost", plan.budgetBreakdown.accommodationCost)
                put("mealsCost", plan.budgetBreakdown.mealsCost)
                put("activitiesAndPoojaCost", plan.budgetBreakdown.activitiesAndPoojaCost)
                put("bufferAndEmergency", plan.budgetBreakdown.bufferAndEmergency)
            }

            val guideArr = JSONArray(plan.culturalGuidelines)

            val checkArr = JSONArray()
            plan.packingChecklist.forEach { item ->
                checkArr.put(JSONObject().apply {
                    put("id", item.id)
                    put("task", item.task)
                    put("category", item.category)
                    put("isCompleted", item.isCompleted)
                })
            }

            return SavedJourneyEntity(
                id = plan.id,
                title = plan.title,
                startLocation = plan.startLocation,
                destination = plan.destination,
                numberOfDays = plan.numberOfDays,
                numberOfTravelers = plan.numberOfTravelers,
                targetBudgetInr = plan.targetBudgetInr,
                travelPreference = plan.travelPreference,
                isSeniorFriendly = plan.isSeniorFriendly,
                isFamilyFriendly = plan.isFamilyFriendly,
                accessibilityRequirements = plan.accessibilityRequirements,
                foodPreference = plan.foodPreference,
                accommodationTier = plan.accommodationTier,
                daysJson = daysArr.toString(),
                budgetJson = budgetObj.toString(),
                guidelinesJson = guideArr.toString(),
                checklistJson = checkArr.toString(),
                routeNotes = plan.routeOptimizationNotes,
                createdAt = plan.createdAtTimestamp
            )
        }

        fun entityToJourney(entity: SavedJourneyEntity): JourneyPlan {
            val daysList = mutableListOf<ItineraryDay>()
            try {
                val daysArr = JSONArray(entity.daysJson)
                for (i in 0 until daysArr.length()) {
                    val dObj = daysArr.getJSONObject(i)
                    val actList = mutableListOf<ActivityItem>()
                    val actArr = dObj.optJSONArray("activities")
                    if (actArr != null) {
                        for (j in 0 until actArr.length()) {
                            val aObj = actArr.getJSONObject(j)
                            actList.add(
                                ActivityItem(
                                    timeSlot = aObj.optString("timeSlot", "Daytime"),
                                    title = aObj.optString("title", ""),
                                    locationName = aObj.optString("locationName", ""),
                                    description = aObj.optString("description", ""),
                                    suggestedDuration = aObj.optString("suggestedDuration", "2 hours"),
                                    travelTip = aObj.optString("travelTip", "")
                                )
                            )
                        }
                    }
                    daysList.add(
                        ItineraryDay(
                            dayNumber = dObj.optInt("dayNumber", i + 1),
                            title = dObj.optString("title", "Day ${i + 1}"),
                            fromLocation = dObj.optString("fromLocation", ""),
                            toLocation = dObj.optString("toLocation", ""),
                            travelDistanceKm = dObj.optInt("travelDistanceKm", 0),
                            travelTime = dObj.optString("travelTime", ""),
                            activities = actList,
                            stayRecommendation = dObj.optString("stayRecommendation", "Standard Ashram/Hotel"),
                            mealSuggestion = dObj.optString("mealSuggestion", "Vegetarian dining"),
                            estimatedDayCostInr = dObj.optInt("estimatedDayCostInr", 2000)
                        )
                    )
                }
            } catch (_: Exception) {}

            var budget = BudgetBreakdown(3000, 4000, 2500, 1500, 1000)
            try {
                val bObj = JSONObject(entity.budgetJson)
                budget = BudgetBreakdown(
                    transportCost = bObj.optInt("transportCost", 3000),
                    accommodationCost = bObj.optInt("accommodationCost", 4000),
                    mealsCost = bObj.optInt("mealsCost", 2500),
                    activitiesAndPoojaCost = bObj.optInt("activitiesAndPoojaCost", 1500),
                    bufferAndEmergency = bObj.optInt("bufferAndEmergency", 1000)
                )
            } catch (_: Exception) {}

            val guidelines = mutableListOf<String>()
            try {
                val gArr = JSONArray(entity.guidelinesJson)
                for (i in 0 until gArr.length()) {
                    guidelines.add(gArr.getString(i))
                }
            } catch (_: Exception) {}

            val checklist = mutableListOf<ChecklistItem>()
            try {
                val cArr = JSONArray(entity.checklistJson)
                for (i in 0 until cArr.length()) {
                    val cObj = cArr.getJSONObject(i)
                    checklist.add(
                        ChecklistItem(
                            id = cObj.optString("id", "c_$i"),
                            task = cObj.optString("task", ""),
                            category = cObj.optString("category", "General"),
                            isCompleted = cObj.optBoolean("isCompleted", false)
                        )
                    )
                }
            } catch (_: Exception) {}

            return JourneyPlan(
                id = entity.id,
                title = entity.title,
                startLocation = entity.startLocation,
                destination = entity.destination,
                numberOfDays = entity.numberOfDays,
                numberOfTravelers = entity.numberOfTravelers,
                targetBudgetInr = entity.targetBudgetInr,
                travelPreference = entity.travelPreference,
                isSeniorFriendly = entity.isSeniorFriendly,
                isFamilyFriendly = entity.isFamilyFriendly,
                accessibilityRequirements = entity.accessibilityRequirements,
                foodPreference = entity.foodPreference,
                accommodationTier = entity.accommodationTier,
                days = daysList,
                budgetBreakdown = budget,
                culturalGuidelines = guidelines,
                packingChecklist = checklist,
                routeOptimizationNotes = entity.routeNotes,
                createdAtTimestamp = entity.createdAt
            )
        }
    }
}
