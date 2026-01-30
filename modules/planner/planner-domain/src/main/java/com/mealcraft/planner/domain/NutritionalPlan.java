package com.mealcraft.planner.domain;

public record NutritionalPlan(
		String goal,
		int targetDailyCalories,
		String notes
) { }