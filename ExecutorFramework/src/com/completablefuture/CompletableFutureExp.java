package com.completablefuture;

import java.util.concurrent.CompletableFuture;

public class CompletableFutureExp {
	
	public static int calcIncome() {
		sleep();
		return 3500;
	}
	public static int calcExpenses() {
		sleep();
		return 2190;
	}
	public static void sleep() {
		try {
			Thread.sleep(10000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	public static void main(String[] args) {
		System.out.println("Task Started");
		Long startTime = System.currentTimeMillis();
		CompletableFuture<Integer> c1 = CompletableFuture.supplyAsync(()-> calcIncome());
		CompletableFuture<Integer> c2 = CompletableFuture.supplyAsync(() -> calcExpenses());
		CompletableFuture<Integer> combiationRes  = c1.thenCombine(c2, (a,b) -> a+ b);
		System.out.println(combiationRes.join());
		
		Long endTime = System.currentTimeMillis();
		System.out.println("Task Ended");
		System.out.println("Total time taken : " + startTime+endTime);
	}

}
