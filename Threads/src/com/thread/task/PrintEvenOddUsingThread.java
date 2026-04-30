package com.thread.task;
 class PrintEven implements Runnable {
	@Override
	public void run() {
		for (int i = 0; i < 20; i++) {
			if (i%2==0) {
				System.out.println("Even nums id : " + i);
			}		
		}
	}
}
 class PrintOdd implements Runnable{
		@Override
		public void run() {
			for (int i = 0; i < 20; i++) {
				if (i%2!=0) {
					System.out.println("Odd nums id : " + i);
				}		
			}	
		}
	}

public class PrintEvenOddUsingThread {

	public static void main(String[] args) {
		Thread t1 = new Thread(new PrintOdd());
		t1.start();
		Thread t2 = new Thread(new PrintEven());
		t2.start();
		

	}

}
