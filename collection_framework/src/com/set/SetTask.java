package com.set;

import java.util.HashSet;

public class SetTask {

	public static void main(String[] args) {
		HashSet<String> set = new HashSet<String>();
		HashSet<String> ans = new HashSet<String>();
		set.add("apple");
		set.add("ball");
		set.add("bat");
		set.add("dog");
		set.add("bus");
		set.add("eye");
		
		System.out.println(set);
		
		for (String ele : set) {
			if(ele.startsWith("b")) {
			ans.add(ele.toUpperCase() )	;
			}
		}
		System.out.println(ans);
	}

}
