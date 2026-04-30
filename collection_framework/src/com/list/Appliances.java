package com.list;

import java.util.LinkedList;

public class Appliances {

	public static void main(String[] args) {
		LinkedList< String> items = new LinkedList<String>();
		
		items.add("Televisison");     // 46
		items.add("Aquaguard");  //45
		items.add("Remote");   //  39
		
			
		items.remove("Aquaguard");

		System.out.println(items);
	
	}

}
