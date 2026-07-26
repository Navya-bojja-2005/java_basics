package com.basics;

public class Debugging {
	public static void main(String[] args) {
		checkMode();
		
	}

	private static void checkMode() {
		int bugCount=19;
		int coffee=1;
		boolean isFriday=true;
		if(bugCount>20 || (coffee<2 && isFriday!=true)) {
			System.out.println("Panic");
		}else {
			System.out.println("Genius");
		}
		
	}

}
