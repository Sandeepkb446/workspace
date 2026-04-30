package com.streamapi;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class SecondHighestSalary {

	public static void main(String[] args) {
		
		List<Integer> salaries = Arrays.asList(10000,8000,120000,50000,24000,5000);
		//Optional<Integer>  secondHighestsal = salaries.stream().distinct().sorted((a,b)->b.compareTo(a)).skip(1).findFirst();
		Optional<Integer>  secondHighestsal  = salaries.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst();
		System.out.println(secondHighestsal.get());
		
		//highest to lowest salary print
		salaries.stream().distinct().sorted(Comparator.reverseOrder()).forEach(System.out::println);
		

	}

}
