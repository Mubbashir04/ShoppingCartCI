package com.qalabs.shoppingcart;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ShoppingCartTest {

	private final ShoppingCart cart = new ShoppingCart();

	@Test
	public void testSubtotalCalculation() {

		double result = cart.calculateSubtotal(500, 2);
		Assert.assertEquals(result, 1000.0);
	}

	@Test
	public void testDiscountCalculation() {

		double result = cart.calculateDiscount(1000, 10);
		Assert.assertEquals(result, 100.0);
	}

	@Test
	public void testFinalAmountCalculation() {

		double result = cart.calculateFinalAmount(1000, 100);
		Assert.assertEquals(result, 900.0);
	}

	@Test(expectedExceptions = IllegalArgumentException.class)
	public void testNegativePrice() {

		cart.calculateSubtotal(-500, 2);
	}

	@Test(expectedExceptions = IllegalArgumentException.class)
	public void testInvalidQuantity() {

		cart.calculateSubtotal(500, 0);
	}

	@Test(expectedExceptions = IllegalArgumentException.class)
	public void testInvalidDiscountPercentage() {

		cart.calculateDiscount(1000, 110);
	}

	@Test(expectedExceptions = IllegalArgumentException.class)
	public void testNegativeDiscountPercentage() {

		cart.calculateDiscount(1000, -10);
	}

	@Test(expectedExceptions = IllegalArgumentException.class)
	public void testNegativeSubtotalForDiscount() {

		cart.calculateDiscount(-1000, 10);
	}

	@Test(expectedExceptions = IllegalArgumentException.class)
	public void testNegativeSubtotalForFinalAmount() {

		cart.calculateFinalAmount(-1000, 100);
	}

	@Test(expectedExceptions = IllegalArgumentException.class)
	public void testNegativeDiscountAmount() {

		cart.calculateFinalAmount(1000, -100);
	}

	@Test(expectedExceptions = IllegalArgumentException.class)
	public void testDiscountGreaterThanSubtotal() {

		cart.calculateFinalAmount(1000, 1500);
	}

	@Test(expectedExceptions = IllegalArgumentException.class)
	public void testNegativeQuantity() {

		cart.calculateSubtotal(500, -2);
	}
}