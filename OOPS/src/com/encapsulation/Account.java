package com.encapsulation;

public class Account {
	
	
	public Account(String name , int balance) {
		this.name= name;
		this.balance= balance;
	}

	private String name ;
	private int balance;
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getBalance() {
		return balance;
	}
	public void setBalance(int balance) {
		this.balance = balance;
	}
	
	public int fundTransfer(String  pin , int amt) {
	  
			if (pin.equals("1245") && amt > 0) {
				
				this.balance -=amt;
				return this.balance;
			}else {
				
				System.out.println("Incorrect pin or Insuffcient funds"); 
				return 0;
				
			}
			
	}
	
	
}
