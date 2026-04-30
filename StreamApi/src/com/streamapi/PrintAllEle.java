package com.streamapi;

import java.util.Arrays;
import java.util.List;

public class PrintAllEle {

	public static void main(String[] args) {
		List<String> list = Arrays.asList("hyd","ctc" , "bbsr"  , "lucknow", "banglore");
		   list.stream().forEach(w -> System.out.print("  "+ w));

	}


}