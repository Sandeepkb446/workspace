package com.streamapi;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class FindFirstNonRepeatingChar {

	public static void main(String[] args) {
		String name= "sandeep";
		

	//Optional <Character> output = name.chars().mapToObj(c -> (char) c).filter(ch -> name.indexOf(ch) == name.lastIndexOf(ch)).findFirst();
		
	Optional<Character> output = name.chars().mapToObj(c->(char) c).filter(ch-> name.indexOf(ch) == name.lastIndexOf(ch)).findFirst();	
		
		
	System.out.println(output.get());
	
	}

}
