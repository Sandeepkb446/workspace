package com.interfaces;

interface IApp{
	void DoLogin();
	void DoLogout();
	
	static  void purchaseMembership() {
		System.out.println("IApp.purchaseMembership()  Price is 500-/ per month ...");
	}
	default void connectWithGmail() {
		System.out.println("IApp.connectWithGmail()");
	}
	
}

class User implements IApp{

	@Override
	public void DoLogin() {
	 System.out.println("User.DoLogin()");
	}

	@Override
	public void DoLogout() {
		System.out.println("User.DoLogout()");
	}

	public void purchaseMembership() {
		System.out.println("User.purchaseMembership()");
		
	}


	
}
class Admin implements IApp{

	@Override
	public void DoLogin() {
	System.out.println("Admin.DoLogin()");
	}

	@Override
	public void DoLogout() {
		System.out.println("Admin.DoLogout()");
	}
	
}

public class Application {

	public static void main(String[] args) {
		
		User user = new User();
		user.DoLogin();
		user.DoLogout();
		user.purchaseMembership();
		
		Admin admin = new Admin();
		admin.DoLogin();
		admin.DoLogout();
		admin.connectWithGmail();
	
	}

}
