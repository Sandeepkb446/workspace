package com.interfaces;

interface IUniversity{
	
	void followSyllabus();

	
	private   void publishResult() {
		System.out.println("IUniversity.publishResult()");
	}
	
	default void viewResultBySms() {
		System.out.println("You will recived by SMS " );
		 publishResult();
	}
	default void viewResultByGmail() {
		System.out.println("You will recived by Gmail " );
		publishResult();
	}
	
}

class Giet implements IUniversity{

	@Override
	public void followSyllabus() {
			System.out.println("Giet.followSyllabus()");
	}
	
}



public class College {

	public static void main(String[] args) {
		Giet giet = new Giet();
		giet.followSyllabus();
		giet.viewResultByGmail();

	}

}
