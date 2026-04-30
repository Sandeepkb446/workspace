package com.interfaces;

class Person implements Cloneable{
	
	public String name;
	
	public Person(String _name){
		this.name= _name;
	}
	
	public Object clone() throws CloneNotSupportedException {
		return super.clone();
	}
}

public class CloneObject {

	public static void main(String[] args) throws CloneNotSupportedException {
		
		Person p1 = new Person("Sandeep");
		Person p2 = (Person) p1.clone();
		System.out.println(p1.name);
		System.out.println(p2.name);
	}

}
