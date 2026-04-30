package com.practice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RepeatedChInList {

	public static void main(String[] args) {
		List<String> states = Arrays.asList("Odisha","Karnataka","Bihar","Gujurat");
		List<String> res = states.stream().map(s->s.chars()
				.distinct().mapToObj(c->String.valueOf( (char)c))
				.collect(Collectors.joining()))
				.collect(Collectors.toList());
		System.out.println(res);
	}

}
