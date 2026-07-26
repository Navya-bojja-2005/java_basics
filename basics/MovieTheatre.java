package com.basics;

public class MovieTheatre {
	public static void main(String[] args) {
		printMovie("Prabhas", "Anushka", " in bill movie acted with ");
		printMovie("Mahesh babu", "Anushka", " in Khaleja movie acted with ");
		printMovie("Ramcharan", "Jahnavi", " in Peddi movie acted with ");
		printMovie("Prabhas", "Nidhi Agarwal", " in Rajasaab movie acted with ");
	}

	private static void printMovie(String hero,String heroine,String plot) {
		System.out.println(hero+plot+heroine);
		
		
	}

}
