package com.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Map;
public class FindOccuranceOfWords {

	public static void main(String[] args) {
		List<String> names=  Arrays.asList("Sandeep","Manoj","Sandeep","Manoj","Rajib","Sujeet");
		
	// Map<String, Long> ans= 	names.stream().collect(Collectors.groupingBy(w->w, Collectors.counting()));
	Map<String , Long > ans = names.stream().collect(Collectors.groupingBy(w->w,Collectors.counting()));
	 System.out.println(ans);

	}

}
