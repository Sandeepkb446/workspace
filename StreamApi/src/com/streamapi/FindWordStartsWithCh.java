package com.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FindWordStartsWithCh {

	public static void main(String[] args) {
		List<String> list = Arrays.asList("hyd","ctc" , "bbsr"  , "lucknow", "bangalore");
		
		List outputoftolist = list.stream().filter(w->w.startsWith("b")).toList();
		
//		outputoftolist.add("Welcome");
		System.out.println("First Appraoch " + outputoftolist);
		List outputofcollect = list.stream().filter(w->w.startsWith("b")).collect(Collectors.toList());
		outputofcollect.add("Good Morning");
		System.out.println("Second Appraoch " + outputofcollect);
	}

}
