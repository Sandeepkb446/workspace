package com.exception;

public class LearnException {

	public static void main(String[] args) {
		
		System.out.println("Progrrame Starts Here....");
	//	String name = args[0]; // if u dont pass any args then it will show  java.lang.ArrayIndexOutOfBoundsException
	//	System.out.println(name);  
		int num = 10;
		//int val = num/0; // if u try divide any num with 0 then it will show   java.lang.ArithmeticException: / by zero
		//System.out.println(val); 
		
		String value = args[0];
	//	int num2 = Integer.parseInt(value);   // if u try to convert string to int  then it will show  java.lang.NumberFormatException: 
	//	System.out.println(num2);
		
		String person = null ;
		int len = person.length();   // if a object is null and u try to do some opertion with it it show java.lang.NullPointerException:
		System.out.println(len);
		
		System.out.println("Progrrame Ends Here..... ");
	}

}
