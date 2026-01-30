package com.mealcraft.planner.domain;

import java.util.List;

public record DayPlan(
		NutritionalPlan nutritionalPlan,
		List<Meal> dailyMeals
) {
}