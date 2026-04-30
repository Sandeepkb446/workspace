package com.thread.syncblock;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
	
class Order{
	ReentrantLock lock = new ReentrantLock();
	public void placeOrder() throws InterruptedException {
		
		synchronized (this) {
		System.out.println("Sync block :::::: ::    Your order id id " + 100 + Thread.currentThread().getName());
		System.out.println("Sync block :::::: ::    Your order id id " + 100 + Thread.currentThread().getName());
		System.out.println("Sync block :::::: ::    Your order id id " + 100 + Thread.currentThread().getName());
		  }
		lock.tryLock(100,TimeUnit.MILLISECONDS);
		System.out.println("We are placing the order" + Thread.currentThread().getName());
		System.out.println("Delivering in 2 days" + Thread.currentThread().getName());
		lock.unlock();
	   }
	
	public static void checkStatus() {
		synchronized (Order.class) {
			System.out.println("Order.placeOrder()" + Thread.currentThread().getName());
			System.out.println("Order.placeOrder()" + Thread.currentThread().getName());
			System.out.println("Order.placeOrder()" + Thread.currentThread().getName());
		}
	}
	
	
	
}
class OrderThread extends Thread{
	Order order ;
	public OrderThread(Order _order) {
		this.order = _order;
	}	
	public void run() {
		try {
			order.placeOrder();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		order.checkStatus();
	}
}
public class SysncBlockExp {
	public static void main(String[] args) {
		Order o1 = new Order();
		OrderThread ot = new OrderThread(o1);
		ot.start();
		
		OrderThread ot1 = new OrderThread(o1);
		ot1.start();

	}

}
