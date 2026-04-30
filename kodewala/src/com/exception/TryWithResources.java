package com.exception;

import java.io.BufferedReader;
import java.io.FileReader;

public class TryWithResources {

	
	public static void main(String[] args) {
	try(BufferedReader bufferedReader = new BufferedReader(new FileReader("data.txt"))){
	
	}
	catch(Exception e){
		e.printStackTrace();
	}

}
