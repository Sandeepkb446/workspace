package com.overrideoverloading;

public class Register {

		void verifyUser(String adharId , int otp){
			System.out.println("Verification using Adhar " + adharId);
		}
		void verifyUser(String passport){
			System.out.println("Verification using Passport " + passport);
		}
		void verifyUser(int pancardNo){
			System.out.println("Verification using Pancard" + pancardNo);
		}
		
	
	public static void main(String[] args) {
		
		Register register = new Register();
		 
		register.verifyUser(7652864);
		register.verifyUser("jshgd" , 908);
		register.verifyUser("Sandeep");
	}

}
