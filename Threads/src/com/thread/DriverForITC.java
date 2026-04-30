package com.thread;

class Shared {
	int data;
	boolean isReady = false;
	
	public synchronized void produce(int n) throws InterruptedException {
		if (isReady) {
			System.out.println(" Produce is waiting a data to be cosumed...");
			wait();
			Thread.sleep(1000);
		}
		data = n;
		System.out.println(" Produced data... " + data + " and notifying the comsumer...");
		isReady = true;
		notify();        
	}
	public synchronized void consume() throws InterruptedException {
		if (!isReady) {
			System.out.println("Consumer is waiting for data to be produced...");
			wait();
			
			Thread.sleep(1000);
		}	
		System.out.println(" consuming data... " + data +" notifying the producer...");
		isReady = false;
		notify();
	}
}
// produce / generate the data
class Producer extends Thread {
	Shared sharedObj;
	Producer(Shared _sharedObj) {
		sharedObj = _sharedObj;
	}
	@Override
	public void run() {  
		for (int i = 0; i < 10; i++) {
			try {
				sharedObj.produce(i);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}

// consume / red the data
class Consumer extends Thread {

	Shared sharedObj;

	Consumer(Shared _sharedObj) {
		sharedObj = _sharedObj;
	}

	@Override
	public void run() {

		for (int i = 0; i < 10; i++) {
			try {
				
				sharedObj.consume();
			} catch (InterruptedException e) {

				e.printStackTrace();
			}
		}
	}
}

public class DriverForITC {

	public static void main(String[] args) {

		Shared shared = new Shared();

		Producer p1 = new Producer(shared);
		Consumer c1 = new Consumer(shared);

		p1.start();
		c1.start();

	}

}
