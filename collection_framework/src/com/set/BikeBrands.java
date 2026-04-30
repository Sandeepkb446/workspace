package com.set;

import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class BikeBrands {

	public static void main(String[] args) {
		CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<String>();
		list.add("Hero");
		list.add("Honda");
		list.add("Suzuki");
		list.add("Tvs");
		
		Iterator itr = list.iterator();
		while (itr.hasNext()) {
			System.out.println(itr.next());
			list.add("bajaj");
		}
		System.out.println(list);
		
//		for (Iterator iterator = set.iterator(); iterator.hasNext();) {
//			String string = (String) iterator.next();
//			System.out.println(string);
//			set.add("Bajaj");
//		}
		
	}

}
