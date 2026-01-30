package com.mealcraft.planner.domain;

import java.util.List;

public record Meal(
		String mealTime,
		int calories,
		Macros macros,
		List<FoodItem> foods
) {
}