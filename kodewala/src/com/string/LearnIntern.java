package com.string;

public class LearnIntern {

	public static void main(String[] args) {
	
			String s1 = "Asus";
			String s2 = "Vivobook";
			
			String s3 =new String ( "Vivobook");
			
			System.out.println(s2.equals(s3));   //checks only content
			System.out.println(s2==s3);    //checks both memory and content 
			
			
			s3 = s3.intern();
			System.out.println(s2.equals(s3));
			System.out.println(s2==s3);
	}

}
