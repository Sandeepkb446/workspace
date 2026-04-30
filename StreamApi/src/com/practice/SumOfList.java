package com.practice;

import java.util.Arrays;
import java.util.List;

public class SumOfList {

	public static void main(String[] args) {
//		List<Integer> nums =Arrays.asList(12,76,11,45,12);
		int[] num = {1,3,45,654,12,23};
		int res = Arrays.stream(num).reduce(0,Integer::sum);
		
		System.out.println(res);
		
//		int res = nums.stream().reduce(0,(a,b) -> a+b);
//		System.out.println(res);
	}

}
