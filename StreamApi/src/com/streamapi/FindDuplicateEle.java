package com.streamapi;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;import java.util.stream.Collectors;

public class FindDuplicateEle {

	public static void main(String[] args) {
		List<String> list = Arrays.asList("blr","ctc" , "bbsr"  , "bbsr", "blr");
		
		Set<String > set = new HashSet<String>();
		List<String> outPutlist = list.stream().filter(e->!set.add(e)).collect(Collectors.toList());
		System.out.println(outPutlist);

	}

}
