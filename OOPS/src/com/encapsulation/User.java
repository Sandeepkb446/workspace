package com.encapsulation;

public class User {

	public static void main(String[] args) {
		
		Account acc = new Account("Sandeep",1000);
		
		System.out.println("Your balance is : " + acc.getBalance()); 	
		
		acc.fundTransfer("12458", 400);
		
		System.out.println("Your balance is : " +acc.getBalance()); 	
	}

}
