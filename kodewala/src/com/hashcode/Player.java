package com.hashcode;

public class Player {
	
	public String name;
	

	public Player(String name) {
		this.name = name;
	}
	@Override
	public int hashCode() {   // Assigning common hashCode value for all the objects
		return 1234567;
	}


	public static void main(String[] args) {
		Player p1 = new Player("Rahul");
		Player p2 = new Player("Rajesh");
		Player p3 = new Player("Sandeep");
		Player p4 = new Player("Sonu");
		
		System.out.println(p1.hashCode() + "  "+  p2.hashCode());   //same hashCode
		System.out.println(p3.hashCode() + "  "+  p4.hashCode());   //same hashCode
		System.out.println(p1.equals(p2));     //different obj
		System.out.println(p3.equals(p4));     //different obj
		
	}

}

