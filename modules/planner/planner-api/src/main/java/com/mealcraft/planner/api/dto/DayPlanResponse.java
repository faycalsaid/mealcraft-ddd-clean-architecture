package com.mealcraft.planner.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.mealcraft.planner.domain.DayPlan;

import java.util.List;

public record DayPlanResponse(
		@JsonProperty("nutritional_plan") NutritionalPlanDto nutritionalPlan,
		@JsonProperty("daily_meals") List<MealDto> dailyMeals
) {
	public static DayPlanResponse from(DayPlan dayPlan) {
		return new DayPlanResponse(
				NutritionalPlanDto.from(dayPlan.nutritionalPlan()),
				dayPlan.dailyMeals().stream().map(MealDto::from).toList()
		);
	}
}
