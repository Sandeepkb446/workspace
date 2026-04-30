package com.streamapi;


public class CheackPalindrom {

	public static void main(String[] args) {
		String str = "madam";
//		String res ="";
//		
//		for (int i = str.length()-1;  i>=0 ; i--) {
//			res =res+  str.charAt(i);
//		}
//		if (str.equalsIgnoreCase(res)) {
//			System.out.println("palindrom number");
//		}else {
//			System.out.println("not a palindrom number");
//		}
		Boolean ispalindrom = str.equals(new StringBuilder(str).reverse().toString());
		System.out.println(ispalindrom? "palindrom number " : "Not palindrom");

	}

}
