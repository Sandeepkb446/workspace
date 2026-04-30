package com.string;

public class CompareStrings {

	public static void main(String args[]) {
		String s1 = "Sandeep";
		String s2 = s1;
		String s3 =new String("Sandeep");
	 
		
		
		System.out.println(s1.equals(s2));  //true
		System.out.println(s1==s3); //false 44
		
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
		System.out.println(s3.hashCode());
		
		s1 = "Kumar";
		
		System.out.println(s1==s2);    //false
		System.out.println(s1.equals(s2)); //false
		System.out.println(s1.hashCode());
	}
}
