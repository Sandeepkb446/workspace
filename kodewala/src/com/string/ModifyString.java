package com.string;

public class ModifyString {

	public static void main(String[] args) {
		
		String s1 = new String("Kodewala");
		String s2 = new String(" Academy");
		
		System.out.println(s2);     
		System.out.println(s2.hashCode());
		System.out.println(s1.hashCode());
		
		 s2 = s1.concat(s2);   //new object created  but old s2  is still there ....
		 
		 System.out.println(s2);
		System.out.println(s2.hashCode());
		
		String s5 = "Raju";
		String s6 = "Behera";
		
		s5 =s5.concat(s6);		
				
				
		
		
		
		
		
		
	}

}
