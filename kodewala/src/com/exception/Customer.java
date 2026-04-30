package com.exception;

public class Customer {

	public void cheakBal(String  balance) {
		int bal = Integer.parseInt(balance);
	
		if(bal >= 1000 ) {
			throw new MinimumBalanceReq("Here is your Balance .. " + bal);
		}
		else {
			System.out.println("incorrect pin");
		}
	}
	
	
	public static void main(String[] args) {
		Customer c = new Customer();
		c.cheakBal("120");
	}

}
