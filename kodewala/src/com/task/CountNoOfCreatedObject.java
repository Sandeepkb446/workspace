package com.task;

class Employee {
	
	
		String name ;
		int age;
		public static int countObj = 0;
		
		static {
			System.out.println("First static blocks are executed before main method  SIB");
			
		}
	
				{		
						
						System.out.println("When object created IIB blocks are executed ");
						countObj++;
						System.out.println(countObj);
				}
	
		public Employee( String _name , int  _age) {
			this.name = _name;
			this.age=_age;
	}
}

public class CountNoOfCreatedObject {

	public static void main(String[] args) {
		
		Employee emp = new Employee("Sonu" , 24);
		Employee emp1 = new Employee("Raju" , 21);
		Employee emp2 = new Employee("Rani" , 28);
		
	}

}
