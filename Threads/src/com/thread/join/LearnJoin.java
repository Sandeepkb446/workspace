package com.thread.join;

class Examination implements Runnable{
	
	void study() {
		System.out.println("Learn alll the subjects");
//		try {
//			Thread.sleep(2000);
//		} catch (InterruptedException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		System.out.println("Write well in the examination");
	}
		
	@Override
	public void run() {
		study();
	}
}

public class LearnJoin {

	public static void main(String[] args) throws InterruptedException {
		Thread  t1 = new Thread (new  Examination());
		t1.start();
//		t1.join();
		System.out.println("Scored good marks");

	}

}
