package com.basics;

public class OperatorsExamples {
	public static void main(String[] args) {
		arithmeticOperators();
		typeCastWidening();
		typeCastNarrowing();
		relationalOperators();
		logicalOperators();
	}

	private static void logicalOperators() {
		System.out.println("Logical Operators");
		System.out.println(true&&false);
		System.out.println(true||false);
		
		
	}

	private static void relationalOperators() {
		System.out.println("Realational Operators");
		System.out.println(8>9);
		System.out.println(2<3);
		System.out.println(2==2);
		System.out.println(4>=5);
		System.out.println(3<=4);
		System.out.println(3!=2);
		
	}

	private static void typeCastWidening() {
		System.out.println("Typecast Widening");
		int n=2345;
		long l=n;
		System.out.println("LongValue: "+l);
		
	}

	private static void typeCastNarrowing() {
		System.out.println("Typecast Narrowing");
		int n=2345;
		byte b=(byte)n;
		System.out.println("ByteValue: "+b);
		
	}

	

	private static void arithmeticOperators() {
		System.out.println("Arithmetic Operators");
		System.out.println("+,-,*,/,%");
		System.out.println(2+3);
		System.out.println(5-2);
		System.out.println(5*2);
		System.out.println(8/5);
		System.out.println(5/7);
	    System.out.println(8%3);
	    System.out.println(12*3);
		
	}

}
