package com.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FindUnique {

	public static void main(String[] args) {
		List<String> names = Arrays.asList("Sandeep" , "Kumar" , "Sandeep","Manoj");
		
		List<String> uniquename = names.stream().distinct().collect(Collectors.toList());
		System.out.println(uniquename);
		

	}

}
