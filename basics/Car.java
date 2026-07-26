package com.basics;

public class Car {
	String color="grey";
	public static void main(String[] args) {
		Car c1=new Car();
		c1.color="red";
		System.out.println(c1.color);
		Car c2=new Car();
		c2.color="pink";
		System.out.println(c2.color);
	}

}
