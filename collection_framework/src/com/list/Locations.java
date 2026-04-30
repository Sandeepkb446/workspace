package com.list;

import java.util.ArrayList;

public class Locations {

	public static void main(String[] args) {
		ArrayList loc = new ArrayList<String>();
		loc.add("Btm Layout");
		loc.add("RR Nagar");
		loc.add("Mg Road");
		loc.add("Halasuru");
		loc.add("Indranagar");
		loc.add("Kormangla");
		loc.add("Silkboard");
		loc.add("Marathalli");
		loc.add("Electronic city");
		loc.add("Austin Town");
		loc.add("Hsr Layout");
		
		System.out.println(loc);
		System.out.println(loc.hashCode());
		loc.remove(10);
		System.out.println(loc);
		System.out.println(loc.hashCode());
	}

}
