package com.set.treeset;

import java.util.Iterator;
import java.util.TreeSet;

public class Employee implements Comparable<Employee> {
	
	public String name;
	public int age;
	@Override
	public int compareTo(Employee o) {
		// TODO Auto-generated method stub
		return this.name.compareTo(o.name );
	}

	public Employee(String name, int age) {
	
		this.name = name;
		this.age = age;
		
	}

	public static void main(String[] args) {
		 
		Employee emp1 = new Employee("Sandeep", 23 );
		Employee emp2 = new Employee("Sonu", 33 );
		
		TreeSet< Employee> set = new TreeSet<Employee>();
		set.add(emp2);
		set.add(emp1);
		
//		for (Employee employee : set) {
//			System.out.println(employee.name  +   "    " + employee.age);
//		}
		
		Iterator<Employee> it = set.iterator();
		while (it.hasNext()) {
			Employee emps = it.next();
			System.out.println(emps.name);
		}
		
		
	}

	

}
