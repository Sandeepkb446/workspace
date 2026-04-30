package com.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class LazyAndEagarStream {

	public static void main(String[] args) {
		List<String> list = Arrays.asList("hyd","ctc" , "bbsr"  , "lucknow", "bangalore");
		
	Stream<String> filtered = list.stream().filter(w->w.startsWith("b"));
	 Stream<Object> uppercase = filtered.map(word->word.toUpperCase());
	 System.out.println(uppercase);
	 
	 List<Object> out = uppercase.collect(Collectors.toList());
	 System.out.println(out);
	
	}

}
