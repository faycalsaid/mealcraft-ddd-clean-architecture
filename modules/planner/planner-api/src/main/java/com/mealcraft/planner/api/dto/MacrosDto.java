package com.mealcraft.planner.api.dto;

import com.mealcraft.planner.domain.Macros;

public record MacrosDto(
		int proteins,
		int carbs,
		int fat
) {
	public static MacrosDto from(Macros macros) {
		return new MacrosDto(
				macros.proteins(),
				macros.carbs(),
				macros.fat()
		);
	}
}
