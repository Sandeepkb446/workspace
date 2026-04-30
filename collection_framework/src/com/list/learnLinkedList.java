package com.list;

import java.util.LinkedList;

public class learnLinkedList {

	public static void main(String[] args) {
		LinkedList<String> states = new LinkedList<String>();
		states.add("Odisha");
		states.add("Karnataka");
		states.add("Tamilnadu");
		states.add("Telengana");
		states.add("Rajastan");
		
		
		states.add(3, "Maharastra");
		System.out.println(states);

	}

}
