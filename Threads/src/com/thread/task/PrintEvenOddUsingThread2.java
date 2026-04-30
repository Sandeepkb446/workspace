package com.thread.task;
 class PrintEven2 implements Runnable {
	@Override
	public void run() {
		for (int i = 0; i < 20; i++) {
			if (i%2==0) {
				System.out.println("Even nums id : " + i);
			}		
		}
	}
}
 class PrintOdd2 implements Runnable{
		@Override
		public void run() {
			for (int i = 0; i < 20; i++) {
				if (i%2!=0) {
					System.out.println("Odd nums id : " + i);
				}		
			}	
		}
	}

public class PrintEvenOddUsingThread2 {

	public static void main(String[] args) throws InterruptedException {
		Thread t1 = new Thread(new PrintOdd2());
		t1.start();
		Thread t2 = new Thread(new PrintEven2());
		t2.sleep(2000);
		t2.start();
		

	}

}
