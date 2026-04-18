package org.ratcm;

import org.ratcm.exceptions.RecipeException;

public class CoffeeTestPreparation {

	private CoffeeMaker cm;

	public static void main(String[] args) {
		CoffeeTestPreparation test = new CoffeeTestPreparation();
		test.testCafeAvecArgent();
		test.testCafeSansArgent();
		test.testFaire8cafes();
	}

	private void testCafeAvecArgent() {
		setup();
		int change = cm.makeCoffee(0, 10);
		assert change == 8;
		System.out.println("OK");
	}

	private void testCafeSansArgent() {
		setup();
		int change = cm.makeCoffee(0, 1);
		assert change == 1;
		System.out.println("OK");
	}

	private void testFaire8cafes() {
		setup();
		for (int i = 0; i < 7; i++) {
			assert cm.makeCoffee(0, 10) == 8;
		}
		assert cm.makeCoffee(0, 10) == 10;
		System.out.println("OK");
	}

	private void setup() {
		cm = new CoffeeMaker();
		Recipe r = new Recipe();
		r.setName("cafe");
		try {
			r.setPrice("2");
			r.setAmtCoffee("2");
			r.setAmtSugar("2");
		} catch (RecipeException e) {
			e.printStackTrace();
		}

		cm.addRecipe(r);
	}

}
