package com.constructor;

public class Person {
	
	
	int age;
	String name;
	
	public Person(String _name , int _age) {
		
		this.name=_name;
		this.age=_age;
		
	}

	public static void main(String[] args) {
		
		Person p1 = new Person("Akash" , 32);
		System.out.println("Hi " + p1.name + " " + "You age is " + p1.age);
		Person p2 = new Person("Manoj" , 24);
		System.out.println("Hi " + p2.name + " " + "You age is " + p2.age);

	}

}

