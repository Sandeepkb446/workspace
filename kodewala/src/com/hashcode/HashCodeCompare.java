package com.hashcode;

import java.util.HashSet;

class Student{
	String name;

	public Student(String _name) {
		this.name = _name;
	}
//	@Override
//	public boolean  equals(Object obj) {
//		Student s = (Student) obj;
//		return  this.name.equals(s.name);   //this checks contains which are passed in cons. parameter
//	}
//	@Override
//	public int hashCode() {
//		return this.name.hashCode();     //this check the hasCode of the object which is created by the JVM while creation..
//	}
	
}

public class HashCodeCompare {

	public static void main(String[] args) {
		Student stu1 = new Student("Sandeep");
		Student stu2 = new Student("Sandeep");
		System.out.println(stu1.equals(stu2));
		System.out.println(stu1.hashCode() + "    " +  stu2.hashCode());
		
		HashSet< Student> empset = new HashSet<Student>();
		empset.add(stu1);
		empset.add(stu2);
		System.out.println(empset);
		
	}

}
