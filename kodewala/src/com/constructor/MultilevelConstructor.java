package com.constructor;

public class MultilevelConstructor {

	public static void main(String[] args) {
		
		Sbi sbi = new Sbi("Customer");
	}

}
class User {
	
	public User(String user) {
		System.out.println(user);
	}
}

class Banking extends User{
	public Banking(String name , String location) {
		super("Welcome To Banking Community");
		System.out.println("This is Banking class construction");
	}
	 
}

class Sbi extends Banking{
	
	public Sbi(String name) {
		super(name, "Blr");
		System.out.println("This is SBi constructor");
	}
	
	
}
