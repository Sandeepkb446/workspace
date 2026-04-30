package com.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FruitList {

	public static void main(String[] args) {
		List<String> fruits= Arrays.asList("apple" , "banana" ,"orange","blueberry","watemelon","kiwi");
		
		Stream<String> stream= fruits.stream();
		
//		Stream<String> filterdStream = stream.filter(w-> w.startsWith("b")).map(w->w.toUpperCase());
		Stream<String> filterdStream = stream.filter(w-> w.length()> 5);
		
		List<String> output = filterdStream.collect(Collectors.toList());
		System.out.println(output);
	}

}
