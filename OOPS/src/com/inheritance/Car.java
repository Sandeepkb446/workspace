package com.inheritance;

class Vehicle{
	
	public  String brandName  ;
	public String modelNo;
	
	static  void startEngine() {
		System.out.println("Press the start button and see what Happens..");
	}
}

public  class Car extends Vehicle {
	
	public static void main(String args[]) {
		
		Vehicle v = new Vehicle();
		v.startEngine();
	}
	
	
}


