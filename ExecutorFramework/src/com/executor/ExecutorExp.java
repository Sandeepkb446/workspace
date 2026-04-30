package com.executor;


import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class Task extends Thread{
	public void run() {
		System.out.println("Task is Executing" + Thread.currentThread().getName());
	}
}

public class ExecutorExp {

	public static void main(String[] args) {
			 
		ExecutorService exeservice = Executors.newFixedThreadPool(5);  // we are deciding how much thread we need
		ExecutorService exeservice2 = Executors.newCachedThreadPool()  ;// thread are dynamically created
		
		for (int i = 0; i < 10; i++) {
			exeservice.execute(new Task());
		}
		for (int i = 0; i < 10; i++) {
			exeservice2.execute(new Task());
		}

	}

}
