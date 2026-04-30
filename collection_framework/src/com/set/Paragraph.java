package com.set;

import java.util.HashSet;

public class Paragraph {

	public static void main(String[] args) {
		String sentence = " Code code code every day, code makes life better Learn code  write code share code, love code  Because code is life and life is full of code ";
		
		String[] words = sentence.split(" " );
		
		HashSet<String > set = new HashSet<String>();
		
		for (String word : words) {
			set.add(word);
		}
		
		for (String s : set) {
			System.out.print(" " + s);
		}
		;
		

	}

}
