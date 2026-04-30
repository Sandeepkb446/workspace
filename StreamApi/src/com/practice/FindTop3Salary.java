
package com.practice;

import java.util.HashMap;
import java.util.Map;

public class FindTop3Salary {

	public static void main(String[] args) {
		Map<String, Integer> salaryMap = new HashMap<>();
		  salaryMap.put("Sandeep", 30000);
	        salaryMap.put("Rahul", 45000);
	        salaryMap.put("Amit", 50000);
	        salaryMap.put("Priya", 60000);
	        salaryMap.put("Neha", 55000);
	        
	        salaryMap.entrySet().stream()
	        .sorted(Map.Entry.<String,Integer>comparingByValue()).limit(3).forEach(System.out::println);
	}

}
