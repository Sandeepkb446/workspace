package com.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MergeTwoList {

	public static void main(String[] args) {
		List<String> list1 = Arrays.asList("I","am" , "from" );
		List<String> list2 = Arrays.asList( "banglore");
		
		List  mergelist = Stream.concat(list1.stream(), list2.stream()).collect(Collectors.toList());
		System.out.println(mergelist);
		

	}

}
