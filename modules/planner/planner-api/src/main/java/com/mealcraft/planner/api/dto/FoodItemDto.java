package com.mealcraft.planner.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.mealcraft.planner.domain.FoodItem;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record FoodItemDto(
    String item,
    String quantity,
    String preparation,
    String notes
) {
    public static FoodItemDto from(FoodItem foodItem) {
        return new FoodItemDto(
            foodItem.item(),
            foodItem.quantity(),
            foodItem.preparation(),
            foodItem.notes()
        );
    }
}
