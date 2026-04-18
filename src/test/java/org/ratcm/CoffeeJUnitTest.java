package org.ratcm;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CoffeeJUnitTest {

	private CoffeeMaker cm;

	@BeforeEach
	void setUp() throws Exception {
		cm = new CoffeeMaker();
		Recipe r = new Recipe();
		r.setName("cafe");
		r.setPrice("2");
		r.setAmtCoffee("2");
		r.setAmtSugar("2");
		cm.addRecipe(r);
	}

	@Test
	void testCafeAvecArgent() {
		int change = cm.makeCoffee(0, 10);
		assert change == 8;
		System.out.println("OK");
	}

	@Test
	void testCafeSansArgent() {
		int change = cm.makeCoffee(0, 1);
		assert change == 1;
		System.out.println("OK");
	}

	@Test
	void testFaire8cafes() {
		for (int i = 0; i < 7; i++) {
			assert cm.makeCoffee(0, 10) == 8;
		}
		assert cm.makeCoffee(0, 10) == 10;
		System.out.println("OK");
	}

}
