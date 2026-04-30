package com.flatmap;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class FlatMapExp {

	public static void main(String[] args) {
		List<List<Integer>> twodnums = Arrays.asList( Arrays.asList(2,5,9,10), Arrays.asList(6,5,17,20), Arrays.asList(1,8,29,41));
		
		
		List<Integer> output =  twodnums.stream()
				.flatMap(onednums -> onednums.stream())   //convert this 2d array to 1d array using flat map
				.filter(n->n%2==0)    //filtration
				.map(num-> num*10).collect(Collectors.toList());  //calculation based on requirement
		
		System.out.println(output);
	}

}
