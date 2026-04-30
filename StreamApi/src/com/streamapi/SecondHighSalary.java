package com.streamapi;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SecondHighSalary {

	public static void main(String[] args) {
		List<Integer> salary = Arrays.asList(30000,67770,11111,33333);
		
		Optional<Integer> sechighest = salary.stream().sorted((a,b)-> b.compareTo(a)).skip(1).findFirst();
		
		System.out.println(sechighest);
		
		
	}

}
