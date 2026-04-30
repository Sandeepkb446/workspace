package com.interfaces;

interface IBankingStandard{
	void interest();     // this method must be implemented who ever implements it....
	void cheackBalance();
	
	
	default void mutualFundSip() {    // this method is optional...
		System.out.println("BankingStandard.mutualFundSip()");
	}
}

 class Bank  implements IBankingStandard{
	 @Override
		public void interest() {
			System.out.println("Bankingapp.interest()");
			
		}

		@Override
		public void cheackBalance() {
		System.out.println("Bankingapp.cheackBalance()");
			
		}
 }

public class Bankingapp {

	public static void main(String[] args) {
		
		Bank bank = new Bank();
		bank.cheackBalance();
		bank.interest();
		
		
		
		
	}

	

}
