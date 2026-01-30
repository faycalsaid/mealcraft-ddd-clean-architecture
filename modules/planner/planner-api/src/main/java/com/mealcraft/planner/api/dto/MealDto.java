package com.mealcraft.planner.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.mealcraft.planner.domain.Meal;

import java.util.List;

public record MealDto(
    @JsonProperty("meal_time") String mealTime,
    int calories,
    MacrosDto macros,
    List<FoodItemDto> foods
) {
    public static MealDto from(Meal meal) {
        return new MealDto(
            meal.mealTime(),
            meal.calories(),
            MacrosDto.from(meal.macros()),
            meal.foods().stream().map(FoodItemDto::from).toList()
        );
    }
}
