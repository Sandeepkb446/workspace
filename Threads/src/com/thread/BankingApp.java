package com.thread;


class Account {
	int balance = 1000;
	
	public synchronized void credit(int _amount) {  //to avoid race condition
		int temp = balance;
		temp = temp+_amount;
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		balance = temp;
		
	}
	public  synchronized void debit(int _amount) {
		int temp = balance;
		temp = temp - _amount;
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		balance = temp;
		
	}
	public int getBalance() {
		return balance;
	}
	
	
}
class CreditThread extends Thread{
	Account acc;
	CreditThread(Account _acc){
		this.acc = _acc;
	}
	public void run() {
		for(int i = 0;i<5 ;i++) {
			System.out.println("Balance before  credit: " + acc.getBalance());
			acc.credit(100);
			System.out.println("Balance after credit: " + acc.getBalance());
		}
	}
}
class DebitThread extends Thread{
	Account acc;
	DebitThread(Account _acc){
		this.acc = _acc;
	}
	public void run() {
		for(int i = 0;i<5 ;i++) {
			System.out.println("Balance before  debit: " + acc.getBalance());
			acc.debit(100);
			System.out.println("Balance after debit: " + acc.getBalance());
		}
	}
}

public class BankingApp {

	public static void main(String[] args) {
		
		Account acc = new Account();
		CreditThread t1 = new CreditThread(acc);
		t1.start();
		DebitThread t2 = new DebitThread(acc);
		t2.start();
		

	}

}
