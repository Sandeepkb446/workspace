package com.future;

class UserRegistration{
	
	 static void doRegistration()  {
		System.out.println("UserRegistration.doRegistration()");	
	}
	 static void verifyDetails()  {
		System.out.println("UserRegistration.verifyDetails()");
	}
}

public class VerifyUser {
	public static void sleep()  {
		try {
			Thread.sleep(10000);
		} catch (InterruptedException e) {
	
			e.printStackTrace();
		}
	}

	public static void main(String[] args) throws InterruptedException {
		System.out.println("Main method Start");
		UserRegistration.doRegistration();
		sleep();
		UserRegistration.verifyDetails();
		sleep();
		System.out.println("Main method end");
	}

}
