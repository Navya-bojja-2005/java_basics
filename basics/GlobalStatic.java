package com.basics;

public class GlobalStatic {
	static String leader="Narendra Modi";
	public static void main(String[] args) {
		System.out.println(leader);
		String localleader="KCR";
		System.out.println(localleader);
		meghalaya();
	}
	private static void meghalaya() {
		System.out.println(leader);
//		System.out.println(localleader);
		
	}
       
}
