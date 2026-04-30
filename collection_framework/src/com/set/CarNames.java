package com.set;

import java.util.HashSet;

public class CarNames {

	public static void main(String[] args) {
		HashSet<String > cars = new HashSet<String>();
		 
		cars.add("Alto 800");
		cars.add("Tata Safari");
		cars.add("Maruti Swift");
		cars.add("Audi r8");
		cars.add("Hundai Creta");
		cars.add("BMW M5");  
		cars.add("BMW M5");  
	System.out.println(cars);	
	
//		for (String car : cars) {
//			System.out.println("Name : "+  car  + "  HashCode is : " +  car.hashCode() );
//		}
		
	}

}
