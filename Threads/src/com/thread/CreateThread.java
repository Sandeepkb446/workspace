package com.thread;

class Mythread extends Thread{
	@Override
	public void run() {
		
		String threadName = Thread.currentThread().getName();
		System.out.println("This is the current thread :  " + threadName);
		
	}
}

public class CreateThread {

	public static void main(String[] args) {
		System.out.println("CreateThread.main()  Strated ");
		Mythread t1 = new Mythread();
		t1.setName("T1");
		t1.setPriority(1);
		t1.start();
		Mythread t2 = new Mythread();
		t2.setName("T2");
		t2.setPriority(2);
		t2.start();
		Mythread t3 = new Mythread();
		t3.setName("T3");
		t3.setPriority(3);
		t3.start();
		System.out.println("CreateThread.main() ended");
	}

}
