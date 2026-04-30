package com.constructor;

public class CreateConstructor {
	
	
		Integer x;

		public CreateConstructor(int x) {
			this.x = x;
			System.out.println("With Args " + x);
			
		}
		public CreateConstructor() {
			System.out.println();
			System.out.println("Constuctor Created Without Args");
		}

		public static void main(String args[]) {
			
			
			CreateConstructor con = new CreateConstructor(23);
			CreateConstructor con2 = new CreateConstructor();
			
			
		}
}
