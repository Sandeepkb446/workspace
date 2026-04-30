package com.thread;

class ThreadExp implements Runnable{
	@Override
	public void run() {
		for (int i = 0; i < 10; i++) {
			System.out.println("Number is  " + i + " By  " + Thread.currentThread().getName() );
		}
	}
}

public class PrintNumsUsingThread {
	public static void main(String[] args) {
		Thread t1 = new Thread(new ThreadExp());
		t1.setName("T1");
		t1.start();
		Thread t2 = new Thread(new ThreadExp());
		t2.setName("T2");
		t2.start();
	}

}
