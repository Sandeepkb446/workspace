package com.electric.items;

public class ElectronicItem {

	public static void main(String[] args) {
		
		
		
		String items[] = {"TV", "PHONE ", "AC", "BIKE" ,"AUDIO DEV" };
		int count = 0;
		
		for(int i = 0;i<items.length ;i++) {
			
			
			
			if(! items[i].startsWith("A")) {
				
				continue;
				
			}else {
				count += 1;
			}
			
		}
		System.out.println("Items name starts with A : " + count);
	}

}
