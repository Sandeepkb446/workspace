package com.sandeep.junit_samplemvn;

import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class StringFormaterTests {
	
	static StringFormater formater = null;
	
	@BeforeAll
	public static void setupBefore() {
		formater = new StringFormater();
	}
	
	@Test
	public void formatStringforSpace() {
		
		List<String> res = formater.formatString("Today is a Holiday");
		
		assertEquals("Today", res.get(0));
		assertEquals("Holiday", res.get(1));
	}
	
	@Test
	public void formatStringForSplChars() {
		
		List<String> res = formater.formatString("Dont %%  forget to # Practice * ");
		
		assertEquals("Dont", res.get(0));
		assertEquals("forget", res.get(1));
		assertEquals("Practice", res.get(2));
	}
	
	@AfterAll
	public static void closeObj() {
		formater = null;
	}
}
