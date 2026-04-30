package com.string;

public class CompareTwoStrings {

	public static void main(String[] args) {
	String s1 = "Sandeep";
	String s2 = "Sandeep";
	String s3 = new String("Sandeep");
	
	System.out.println(s1.hashCode());
	System.out.println(s3.hashCode());
	System.out.println(s1==s2);	//true
	System.out.println(s1.equals(s3));  //true
	}

}
