package com.exception;

public class UserRegistation {

	public void registerUser(String UserId) {
		boolean isRegisted  = true;
		
		if(isRegisted ) {
			throw new UserAlreadyRegisterdException("User is Already there ... " + UserId);
		}
		else {
			System.out.println("No user found");
		}
	}

	public static void main(String[] args) {
	
		UserRegistation userRegistation = new UserRegistation();
		userRegistation.registerUser("Sandeep@gmail.com");
	}

}
