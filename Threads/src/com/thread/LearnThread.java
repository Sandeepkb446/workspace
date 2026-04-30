package com.thread;

class Test {
	
	public static void doSomthing() {
		String threadName = Thread.currentThread().getName();
		
		System.out.println("This is the current thread :  " + threadName);
	}
}


public class LearnThread {

	public static void main(String[] args) {
		System.out.println("Hello world");
		
		String threadName = Thread.currentThread().getName();
		
		System.out.println("This is the current thread :  " + threadName);
		
		Test.doSomthing();

	}

}
