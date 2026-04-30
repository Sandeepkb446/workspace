package com.streamapi;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;



public class LongestWord {

	public static void main(String[] args) {
		List<String> list = Arrays.asList("hyd","ctc" , "bbsr"  , "lucknow", "bangalore");
		
		 Optional<String> output = list.stream().max(Comparator.comparingInt(s->s.length()));
		
		System.out.println(output.get());
	}
		

}
