package com.list;

import java.util.ArrayList;

public class ArrayListExp {

	public static void main(String[] args) {
		
		ArrayList<String > names = new ArrayList<String>(10);
		names.add("Sandeep");
		names.add("Rakesh");
		names.add("Raju");
		names.add("Manoj");
		names.add("Sandeep");
		names.add("Behera");
		names.add("Das");
		names.add("Sahoo");
		names.add("Kumar");
		names.add("Palai");
		names.add("Palai");
		
//		for(String n : names) {
//			System.out.println(n);
//		}
		
		System.out.println("Here is your list  : "  + names);
		

	}

}
