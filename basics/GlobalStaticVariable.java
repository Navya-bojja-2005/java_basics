package com.basics;

public class GlobalStaticVariable {
	static String name="Arjun Das";
	static int num=20;
	public static void main(String[] args) {
		System.out.println(name);
		System.out.println(num);
		String localName="Navya";
		System.out.println(localName);
		mumbai();
	}
	public static void mumbai() {
		System.out.println(name);
		System.out.println(localName);//error:localName is a localvariable.
	}

}
