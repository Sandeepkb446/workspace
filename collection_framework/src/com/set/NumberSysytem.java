package com.set;

import java.util.HashSet;

public class NumberSysytem {

	public static void main(String[] args) {
		HashSet< String> nums = new HashSet<String>();
		nums.add("One");
		nums.add("Two");
		nums.add("Three");
		nums.add("Four");
		nums.add("Five");
		nums.add("Six");
		nums.add("Seven");
		nums.add("Eight");
		nums.add("Nine");
		nums.add("Ten");
		nums.add("Eleven");
		//nums.add("Twelve");
		
		System.out.println(nums);
		System.out.println("Five".hashCode());
		System.out.println("SIx".hashCode());
		
		
	}

}
