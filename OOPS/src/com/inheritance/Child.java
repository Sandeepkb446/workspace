package com.inheritance;

class Parent{
	
	public void info() {
		System.out.println("This is parent class");
	}
}

public class Child extends Parent{

	@Override	
	public void info() {
		System.out.println("This is Child  class");
	}
		
	public static void main(String[] args) {
		Parent p1 = new Child();
		Parent p2 = new Parent();
		p1.info();   //this will call the child class method 
		p2.info();   //this will call the Parent class method 
		
	}

}
