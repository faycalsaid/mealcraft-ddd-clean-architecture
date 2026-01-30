package com.mealcraft.planner.infra;

import com.mealcraft.planner.application.port.DayPlanProvider;
import com.mealcraft.planner.domain.*;

import java.util.List;

public class InMemoryDayPlanProvider implements DayPlanProvider {

	@Override
	public DayPlan getDayPlan() {
		NutritionalPlan nutritionalPlan = new NutritionalPlan(
				"Weight loss (approx. 0.5 kg per week)",
				2100,
				"This meal plan is designed to support a calorie deficit for weight loss while providing adequate nutrition. Ensure all ingredients are Halal certified or inherently Halal. Adjust portion sizes based on hunger, energy levels, and progress. Hydration is key – aim for 2-3 liters of water daily."
		);

		List<Meal> meals = List.of(
				new Meal(
						"Breakfast",
						450,
						new Macros(35, 40, 18),
						List.of(
								new FoodItem("Oatmeal", "50g, dry", "Cooked with water or unsweetened almond milk", null),
								new FoodItem("Whey protein powder", "25g", null, "Mixed into oatmeal (Halal certified)"),
								new FoodItem("Mixed berries", "100g", null, null),
								new FoodItem("Chopped walnuts", "15g", null, null)
						)
				),
				new Meal(
						"Morning Snack",
						180,
						new Macros(20, 15, 5),
						List.of(
								new FoodItem("Plain Greek yogurt", "170g", null, "High protein, Halal certified"),
								new FoodItem("Apple", "1 medium (approx. 150g)", null, null)
						)
				),
				new Meal(
						"Lunch",
						600,
						new Macros(45, 55, 22),
						List.of(
								new FoodItem("Grilled chicken breast", "150g", null, "Halal"),
								new FoodItem("Quinoa", "150g, cooked", null, null),
								new FoodItem("Mixed green salad (spinach, lettuce, cucumber, bell peppers)", "150g", null, null),
								new FoodItem("Olive oil and lemon vinaigrette", "15g", null, null)
						)
				),
				new Meal(
						"Afternoon Snack",
						170,
						new Macros(8, 15, 8),
						List.of(
								new FoodItem("Hard-boiled eggs", "2 large", null, null),
								new FoodItem("Carrot sticks", "100g", null, null)
						)
				),
				new Meal(
						"Dinner",
						700,
						new Macros(50, 60, 28),
						List.of(
								new FoodItem("Baked cod fillet", "180g", null, null),
								new FoodItem("Sweet potato", "200g", "Roasted or mashed", null),
								new FoodItem("Steamed asparagus and green beans", "200g", null, null),
								new FoodItem("Olive oil", "15g", null, "Drizzled over fish and vegetables"),
								new FoodItem("Chickpea salad", "100g", null, "Mixed with light dressing")
						)
				)
		);

		return new DayPlan(nutritionalPlan, meals);
	}
}
