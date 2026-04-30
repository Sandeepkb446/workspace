package com.list;

import java.util.ArrayList;

public class Employee {
	public String name;
	public int age;
	public int salary ;
	
	public Employee(String name, int age, int salary) {
		this.name = name;
		this.age = age;
		this.salary = salary;
	}

	public static void main(String[] args) {
		Employee emp1 = new Employee("Sandeep" , 24, 10000);
		Employee emp2 = new Employee("Raju" , 22, 20000);
		Employee emp3 = new Employee("Sonu" , 28, 30000);
		
		ArrayList<Employee> empList = new ArrayList<Employee>();
		empList.add(emp1);
		empList.add(emp2);
		empList.add(emp3);
		
		for (Employee emp : empList) {
			System.out.println("Name : " + emp.name + ",  Age : "+ emp.age + ",  Salary : " + emp.salary );
		}
		
		
		
	}

}
