package com.mealcraft.planner.api;

import com.mealcraft.planner.api.dto.DayPlanResponse;
import com.mealcraft.planner.application.usecase.GetDayPlan;
import com.mealcraft.planner.domain.DayPlan;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/planner")
public class PlannerController {

	private final GetDayPlan getDayPlan;

	public PlannerController(GetDayPlan getDayPlan) {
		this.getDayPlan = getDayPlan;
	}

	@GetMapping("/day-plan")
	public DayPlanResponse getDayPlan() {
		DayPlan dayPlan = getDayPlan.execute();
		return DayPlanResponse.from(dayPlan);
	}
}
