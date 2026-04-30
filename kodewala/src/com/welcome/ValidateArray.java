package com.welcome;

public class ValidateArray {

	
	public static void main(String args[]) {
		
		int arr[]= {123,456,890, -111,-56,454,787,445,233};
		
		for (int i = 0; i<arr.length;i++) {
			
			if (arr[i]<0) {
				System.out.println("-Ve Num found");
				break;
			}
			else
				System.out.println("Positive num");
			
		}
	}
		
}