package com.mealcraft.planner.application.usecase;

import com.mealcraft.planner.application.port.DayPlanProvider;
import com.mealcraft.planner.domain.DayPlan;

public class GetDayPlan {
	private final DayPlanProvider provider;

	public GetDayPlan(DayPlanProvider provider) {
		this.provider = provider;
	}

	public DayPlan execute() {
		return provider.getDayPlan();
	}
}
