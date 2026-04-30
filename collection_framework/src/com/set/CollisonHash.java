package com.set;

import java.util.HashSet;

class Person{
	@Override
	public int hashCode() {
		return  123456;
	}
}


 public class CollisonHash {

	public static void main(String[] args) {
		HashSet< Person >  set = new HashSet<Person>(64);
		
		Person p1 = new Person();
		System.out.println("p1 Hashcode  " + p1.hashCode());
		set.add(p1);
		
		Person p2 = new Person();
		System.out.println("p2 Hashcode  " + p2.hashCode());
		set.add(p2);
		
		Person p3= new Person();
		System.out.println("p3 Hashcode  " +p3.hashCode());
		set.add(p3);
		
		Person p4 = new Person();
		System.out.println("p4 Hashcode  " +p4.hashCode());
		set.add(p4);
		
		Person p5 = new Person();
		System.out.println("p5 Hashcode  " +p5.hashCode());
		set.add(p5);
		
		Person p6 = new Person();
		System.out.println("p6 Hashcode  " +p6.hashCode());
		set.add(p6);
		
		Person p7 = new Person();
		System.out.println("p7 Hashcode  " +p7.hashCode());
		set.add(p7);
		
		Person p8 = new Person();
		System.out.println("p8 Hashcode  " +p8.hashCode());
		set.add(p8);
	}

}
