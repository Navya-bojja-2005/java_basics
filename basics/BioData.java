package com.basics;
import java.util.Scanner;

public class BioData {
	public static void main(String[] args) {
		
	
	Scanner sc=new Scanner(System.in);
	String name=sc.nextLine();
	int age=sc.nextInt();
	double weight=sc.nextDouble();
	System.out.println("Name: "+name);
	System.out.println("Age: "+age);
	System.out.println("Weight: "+weight);
	}
}
