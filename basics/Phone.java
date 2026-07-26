package com.basics;

public class Phone {
	public static void main(String[] args) {
		phoneStatus();
	}

	private static void phoneStatus() {
		int battery=70;
		double data=1.5;
		boolean charger=true;
		if(battery>20 && (data>1||charger)){
			System.out.println("phone is safe");
			System.out.println("Time to watch reels");
		}else {
			System.out.println("phone is dead");
			System.out.println("Go to bed");
		}
		
	}

}
