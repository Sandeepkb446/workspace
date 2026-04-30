package com.practice;

//find non repeating chars in a string

public class FindNonReptChar {

	
	public static void main(String[] args) {
		String name ="swiss";
	//	Character output  = name.chars().mapToObj(c-> (char) c).filter( c-> name.indexOf(c)==name.lastIndexOf(c)).findFirst().orElse(null);
	Character output = 	name.chars().mapToObj(c->(char) c).filter(c->name.indexOf(c)==name.lastIndexOf(c)).findFirst().orElse(null);
		
		System.out.println(output != null ? output : "Not found any repeating chars");

	}

}
