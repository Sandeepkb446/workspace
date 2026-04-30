
package com.streamapi;

import java.util.stream.Collectors;

public class ToggleCase {

	public static void main(String[] args) {
		String str = "My name Is SanDeep";
		
		
		String rst = str.chars().mapToObj(c->{
			if(Character.isUpperCase(c))
				return String.valueOf(Character.toLowerCase((char) c));
			else if (Character.isLowerCase(c))
				return String.valueOf(Character.toUpperCase((char) c));
			else 
				return String.valueOf((char)c );
		}).collect(Collectors.joining());
		System.out.println(rst);
		

	}

}
