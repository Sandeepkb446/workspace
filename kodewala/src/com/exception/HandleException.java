package com.exception;

public class HandleException {

	public static void main(String[] args) {
		
		
		System.out.println("Programme Starts...");
		String name = null;
		
		try {
			String input = args[2];
		}
		 catch (ArrayIndexOutOfBoundsException e) {
				System.out.println("you r not passing args"  );
				e.printStackTrace();
			}
		try {
			
			int len =name.length();
			System.out.println(len);
		} catch (NullPointerException e) {
			System.out.println("Name is null"  );
			e.printStackTrace();
		}
		
		System.out.println("Programme Ends...");
	}

}
