package com.task;

public class WordWithOutVowel {

	public static void main(String[] args) {
		String[] fruits = {"Apple", "Mango","Kiwi", "Orange", "Xyz"};
		
		for(String fruit : fruits) {
			
			if (! fruit.contains("a") && ! fruit.contains("e") && !fruit.contains("i") &&  !fruit.contains("o") && !fruit.contains("u"))
					System.out.println(fruit);
			
		}
		
		

	}

}
