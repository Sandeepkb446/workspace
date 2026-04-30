package com.task;

public class ConvertStringToArr {
	public static void main(String[] args) {
		String str = "Kodewala";
		char[] arr = str.toCharArray();
		System.out.println(arr);
		for(char ch : arr) {
			System.out.print(" " + ch);
		}
	}
}
