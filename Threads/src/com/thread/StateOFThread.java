package com.thread;

class ThreadInfo implements Runnable{

	@Override
	public void run() {   //overide th run method
		System.out.println("This is run menthod of thread");
	}
}
public class StateOFThread {
	public static void main(String[] args) {
		Thread t1 = new Thread(new ThreadInfo());      //creating a thead 
		t1.setName("T1");  //set the nme of the thread
		t1.start();    // strat the theead
		t1.start();
	}

}
