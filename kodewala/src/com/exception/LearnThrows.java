package com.exception;

public class LearnThrows {

	int bal ;
	
	public void showBalance(String  _bal)  throws NumberFormatException{
		this.bal = Integer.parseInt(_bal);
		System.out.println(bal);
	}
		
	public static void main(String[] args) {
		LearnThrows learnThrows = new LearnThrows();
		learnThrows.showBalance("Sandeep");
	}

}
