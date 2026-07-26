package com.basics;
import java.util.Scanner;

public class ConditionalStatements {
	public static void main(String[] args) {

		
		
	
		scannerConditionals();
		ifBlockExamples();
		ifElseExamples();
	}

	private static void scannerConditionals() {

		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter the age: ");
		int age = scanner.nextInt();

		System.out.println();
		if (age > 21 && age <= 35) {

			System.out.println("Eligible for marriage");
			System.out.println("Hulala la hulala");
		} else {

			System.out.println("Have some patience");
			System.out.println("Or u have lot of patience");
			System.out.println("Sorry");
		}

	}

	private static void ifElseExamples() {
		System.out.println("ifelse Block: ");

		// Marriage eligibility Threshold range(21 to 35)
		int age = 37;

		if (age > 21 && age <= 35) {

			System.out.println("Eligible for marriage");
			System.out.println("Hulala la hulala");
		} else {

			System.out.println("Have some patience");
			System.out.println("Or u have lot of patience");
			System.out.println("Sorry");
		}
	}

	private static void ifBlockExamples() {
		System.out.println("ifBlock: ");

		// Theatre Example
		int money = 2000;

		if (money >= 300) {
			System.out.println("Enjoy the show");
		}

		
	}


}
