package com.streamapi;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortByLength {

	public static void main(String[] args) {
		List<String> list = Arrays.asList("hyd","ctc" , "bbsr" , "lucknow", "banglore");
		
		List<String> output =  list.stream().sorted(Comparator.comparingInt(w->w.length())).collect(Collectors.toList());
		
		System.out.println(output);
		
	}

}
