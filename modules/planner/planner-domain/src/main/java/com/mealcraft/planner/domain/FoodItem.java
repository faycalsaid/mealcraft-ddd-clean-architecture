package com.mealcraft.planner.domain;

public record FoodItem(
		String item,
		String quantity,
		String preparation,
		String notes
) {
	public FoodItem(String item, String quantity) {
		this(item, quantity, null, null);
	}

	public FoodItem(String item, String quantity, String preparation, String notes) {
		this.item = item;
		this.quantity = quantity;
		this.preparation = preparation;
		this.notes = notes;
	}
}