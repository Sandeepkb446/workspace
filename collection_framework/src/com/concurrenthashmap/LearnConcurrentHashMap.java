package com.concurrenthashmap;

import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

public class LearnConcurrentHashMap {

	public static void main(String[] args) {
		ConcurrentHashMap<String, String> students = new ConcurrentHashMap<String, String>();
		
		students.put("1", "Sandeep");
		students.put("2", "Raju");
		students.put("3", "Narendra");
		students.put("4", "Sonu");
		
		System.out.println(students);
		
		
		
	}

}
