package com.overrideoverloading;

class PersioninOffice extends Person {
	@Override
	void behavior() {
		System.out.println("Person.behavior()");
	}
}
class PersioninHome extends Person{
	@Override
	void behavior() {
		System.out.println("PersioninHome.behavior()");
	}
}
class PersionWithFriends extends Person{
	@Override
	void behavior() {
		System.out.println("PersionWithFriends.behavior()");
	}
}

public class Person {
	
	void behavior() {
		System.out.println("Person.behavior()");
	}

	public static void main(String[] args) {
		
		Person  p1 = new  Person();
		p1.behavior();
		Person  p2 = new  PersionWithFriends();
		p2.behavior();
		Person  p3 = new  PersioninHome();
		p3.behavior();
		Person  p4 = new  PersioninOffice();
		p4.behavior();
		
	}

}
