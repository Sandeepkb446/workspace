package com.hashcode;

import java.util.HashSet;

public class Customer {
	
	public String name;
	public int id;
	public String address;

	public Customer(String name, int id, String address) {
		this.name = name;
		this.id = id;
		this.address = address;
	}
	public boolean equals(Object o) {
		Customer c = (Customer) o;
		return this.name.equals(c.name) &&  this.id== c.id  && this.address.equals(c.address)  ;
		
	}
	public int hashCode() {
		return 1234;
	}

	public static void main(String[] args) {
		
		HashSet<Customer > set =new HashSet<Customer>();
		Customer c1 = new Customer("Sandeep", 24, "Blr");
		Customer c2 = new Customer("Sandeep", 24, "Blr");
		Customer c3 = new Customer("Sandeep", 24, "Blr");
		System.out.println(c1.hashCode() + " " + c2.hashCode() + " " + c3.hashCode());
		set.add(c1);
		set.add(c2);
		set.add(c3);
		System.out.println(set);
		
	}

}
