package com.mealcraft.config;

import com.mealcraft.planner.application.usecase.GetDayPlan;
import com.mealcraft.planner.application.port.DayPlanProvider;
import com.mealcraft.planner.infra.InMemoryDayPlanProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PlannerConfig {

	@Bean
	public DayPlanProvider dayPlanProvider() {
		return new InMemoryDayPlanProvider();
	}

	@Bean
	public GetDayPlan getDayPlan(DayPlanProvider dayPlanProvider) {
		return new GetDayPlan(dayPlanProvider);
	}
}