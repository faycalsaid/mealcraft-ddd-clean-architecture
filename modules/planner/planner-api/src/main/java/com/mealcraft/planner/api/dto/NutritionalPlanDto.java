package com.mealcraft.planner.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.mealcraft.planner.domain.NutritionalPlan;

public record NutritionalPlanDto(
		String goal,
		@JsonProperty("target_daily_calories") int targetDailyCalories,
		String notes
) {
	public static NutritionalPlanDto from(NutritionalPlan plan) {
		return new NutritionalPlanDto(
				plan.goal(),
				plan.targetDailyCalories(),
				plan.notes()
		);
	}
}
