package com.streamapi;

import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

public class Task01 {

	public static void main(String[] args) {
		HashSet<String> set = new HashSet<String>();
		
		set.add("apple");
		set.add("ball");
		set.add("bat");
		set.add("dog");
		set.add("bus");
		set.add("eye");
		
		System.out.println(set);
		List<String > output= set.stream().filter(w-> w.startsWith("b")).map(w->w.toUpperCase()).collect(Collectors.toList());
		System.out.println("Using String api  :  " + output);
		
}}