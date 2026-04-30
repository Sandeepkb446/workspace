package com.paralallstream;

import java.util.Arrays;
import java.util.List;

public class ParalallStreamExp {

	public static void main(String[] args) {
		List<String> list = Arrays.asList("Bmw","Audi" , "Jaguar"  , "RangeRover", "Tata");
		
		List ans = list.parallelStream().toList();
		System.out.println(ans);
	}

}
