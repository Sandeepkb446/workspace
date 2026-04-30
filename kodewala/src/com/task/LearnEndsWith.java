package com.task;

public class LearnEndsWith {

	public static void main(String[] args) {
		String[] names = {"Kodewala" , "Physicwala" , "Academy", "Chaiwala", "Bhubaneswar", "Bhutan "};
		
		
		for(String name : names) {

				if( name.toUpperCase().endsWith("WALA")  ) {
					
					System.out.println("Name : " + name);  
			}	
		}
		}
	}
