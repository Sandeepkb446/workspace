package com.thread.task;


class ThreadExp implements Runnable{
	@Override
	public void run() {
		for (int i = 0; i < 20; i++) {
			if (i%2==0) {
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				System.out.println("Even no is : " + i +  "   " +  Thread.currentThread().getName());
			}
		}
	}
}

public class PrintEvenNums {
	public static void main(String[] args) {
		Thread t1 = new Thread(new ThreadExp());
		t1.setName("T1");
		t1.start();
//		t1.run();
	
	}

}
