package com.list;

import java.util.ArrayList;
import java.util.Iterator;

public class LearnIterator {

	public static void main(String[] args) {
		ArrayList arr = new ArrayList<String>();
		arr.add("Adhar");
		arr.add("Pan");
		arr.add("Votor id");
		arr.add("Birth Certificate");
		
		Iterator<String>  ids = arr.iterator();
		
		int count = 0;
		while(ids.hasNext()) {
			String id = ids.next();
			System.out.println(count + "   "
					+ " "+ id);
			count ++;
		}
		

	}

}
