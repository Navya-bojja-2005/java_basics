package com.basics;

public class Fitness {
	public static void main(String[] args) {
		checkFitness();
	}

	private static void checkFitness() {
		int gymVisits=4;
		double weightLost=0.6;
		if(gymVisits>=3 && weightLost>0.5) {
			System.out.println("Fitness god");
		}else {
			System.out.println("Excuse");
		}
		
	}

}
