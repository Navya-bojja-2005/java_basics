package com.basics;

public class Grocery {
	public static void main(String[] args) {
		shoppingSpree();
	}

	private static void shoppingSpree() {
		int cart=3;
		int wallet=10;
		boolean coupon=false;
		if(cart>5 && (wallet>20 || coupon==true)) {
			System.out.println("Spree");
		}else {
			System.out.println("Broke");
		}
		
	}

}
