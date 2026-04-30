package com.interfaces;


@FunctionalInterface
interface IAddTwoNumber{
	int add(int a, int b);
}

public class Addtion {

	public static void main(String[] args) {
		IAddTwoNumber iAddTwoNumber = (a,b) -> a+b;    //lambda expression
		int sum = iAddTwoNumber.add(5,7);
		System.out.println(sum);
	}

}
