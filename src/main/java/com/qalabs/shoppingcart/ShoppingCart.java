package com.qalabs.shoppingcart;

public class ShoppingCart {

	public double calculateSubtotal(double price, int quantity) {

		if (price < 0) {
			throw new IllegalArgumentException("Price cannot be negative");
		}

		if (quantity <= 0) {
			throw new IllegalArgumentException("Quantity must be greater than zero");
		}

		return price * quantity;
	}

	public double calculateDiscount(double subtotal, double discountPercentage) {

		if (subtotal < 0) {
			throw new IllegalArgumentException("Subtotal cannot be negative");
		}

		if (discountPercentage < 0 || discountPercentage > 100) {
			throw new IllegalArgumentException("Discount must be between 0 and 100");
		}

		return subtotal * discountPercentage / 100;
	}

	public double calculateFinalAmount(double subtotal, double discount) {

		if (subtotal < 0 || discount < 0 || discount > subtotal) {
			throw new IllegalArgumentException("Invalid subtotal or discount");
		}

		return subtotal - discount;
	}
}