package com.thread.task;

class PrintNumbers implements Runnable{

	@Override
	 public  void  run() {
		printNums();
		}
		public synchronized void  printNums() {
			for(int i= 1 ;i  <=5 ; i++) {
				System.out.println("The num is : " + i  + " Thread name is : " + Thread.currentThread().getName());
			}
	}	
}
public class PrintNumberUsingThread {

	public static void main(String[] args) {
		PrintNumbers pn = new PrintNumbers();
		Thread t1= new Thread (pn);
		t1.setName("T1");
		t1.start();
		Thread t2= new Thread (pn);
		t2.setName("T2");
		t2.start();
		Thread t3= new Thread (pn);
		t3.setName("T3");
		t3.start();
		Thread t4= new Thread (pn);
		t4.setName("T4");
		t4.start();

		PrintNumbers p1 = new PrintNumbers();
		p1.run();
		PrintNumbers p2 = new PrintNumbers();
		p2.run();
//	

	}

}
