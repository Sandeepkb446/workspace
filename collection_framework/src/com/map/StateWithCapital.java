package com.map;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class StateWithCapital {
	public static void main(String[] args) {
		HashMap<String , String> map = new HashMap<String, String>();
		map.put("Odisha" , "Bbsr");
		map.put("Odisha" , "Bbs");
		map.put("Karnataka" , "Blr");
		map.put("Teleganana" , "Hyd");
		map.put("Rajastan" , "Jaipur");
//		System.out.println(map);
		
//		Set<Entry <String , String>> entryset = map.entrySet();
//		Iterator<Entry <String , String>> itr = entryset.iterator();
//		while(itr.hasNext()) {
//			Entry <String , String> entry = itr.next() ;
//			System.out.println(entry);
//		}
		
		for(Map.Entry<String, String> entry :map.entrySet()){
			System.out.println(entry.getKey() + " : "+entry.getValue());
		}
		
		
		//map.forEach((key,value)-> System.out.println(key + " :" + value));
		
		
		
	}

}
