package com.exception;

public class ExceptionTypes {

	public static void main(String[] args) {
	String name = "Sandeep";
	System.out.println(name.charAt(51));    // runtime exception
	
	try {
		Class.forName("com.exception.ExceptionTypes");
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}   // complile time exception
	

	}

}
