package com.qalabs.shoppingcart;

public class Main {

	public static void main(String[] args) {

		ShoppingCart cart = new ShoppingCart();

		double price = 50000;
		int quantity = 2;
		double discountPercentage = 10;

		double subtotal = cart.calculateSubtotal(price, quantity);

		double discount = cart.calculateDiscount(subtotal, discountPercentage);

		double finalAmount = cart.calculateFinalAmount(subtotal, discount);

		System.out.println("Shopping Cart Summary");
		System.out.println("---------------------");

		System.out.println("Price: " + price);
		System.out.println("Quantity: " + quantity);
		System.out.println("Subtotal: " + subtotal);
		System.out.println("Discount: " + discount);
		System.out.println("Final Amount: " + finalAmount);
	}
}
