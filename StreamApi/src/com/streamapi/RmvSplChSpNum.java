package com.streamapi;

import java.util.Map;
import java.util.stream.Collectors;

public class RmvSplChSpNum {

	public static void main(String[] args) {
	String str = "aab cx1@cd";
	Map<Character , Long> filterdString = str.chars().filter(Character::isLetter).mapToObj(c->(char) c).collect(Collectors.groupingBy(c-> c ,Collectors.counting()));
	
	System.out.println(filterdString);

	}

}
