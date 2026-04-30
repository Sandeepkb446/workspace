package com.hashcode;

public class Person {
	
	public String name ;
	
	public Person(String _name) {
		this.name =_name;
	}
	
	@Override
	public boolean equals(Object o) {
		Person p = (Person) o;
		return this.name.equals(o);
		
	}
	@Override
	public int hashCode() {
		return this.name.hashCode();
	}

	public static void main(String[] args) {
		
		Person p1 = new Person("Sandeep");
		Person p2 = new Person("Sandeep");
		
		System.out.println(p1.hashCode() + "  "+  p2.hashCode());
		
		
	}

}
