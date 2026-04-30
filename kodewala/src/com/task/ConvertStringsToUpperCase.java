package com.task;

public class ConvertStringsToUpperCase {

	public static void main(String[] args) {
			
			String[] cities = {"Banglore" , "Mumbai" , "Delhi", "Pune", "Bhubaneswar", "Bhutan "};
			
			
			for(String city : cities) {
	
					if(city.length() > 5 && city.toUpperCase().startsWith("B")  ) {
						
						System.out.println("Name : " + city.toUpperCase() + "  Len : " + city.length());  
				}	
			}
			}
		
	}

