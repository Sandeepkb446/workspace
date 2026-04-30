package com.future;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

class AddTwoNum implements Callable<Integer>{
	public static int doCalculation(int a,int b) {
		int c = a+b;
		return c;
	}
	@Override
	public Integer call() throws Exception {
		// TODO Auto-generated method stub
		return doCalculation(50, 100);
}
}
public class FutureObjExp {

	public static void main(String[] args) throws Exception {
		
		ExecutorService ser = Executors.newCachedThreadPool();
		ExecutorService ser2 = Executors.newFixedThreadPool(40);
		Future<Integer> ftr = ser.submit(new AddTwoNum() );
		Future<Integer> ftr2 = ser2.submit(new AddTwoNum());
		System.out.println(ftr.get());  //call method returns FUTURE obj
		System.out.println(ftr2.get());  //call method returns FUTURE obj

		
	}
}
