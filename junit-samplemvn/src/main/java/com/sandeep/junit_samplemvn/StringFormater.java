package com.sandeep.junit_samplemvn;

import java.util.ArrayList;
import java.util.List;

public class StringFormater 
{
	
	public List<String> formatString(String sen) {
	    String[] input = sen.split(" ");
	    List<String> output = new ArrayList<>();

	    for (String word : input) {
	        if (word.length() > 2) {   // skip < 2
	            try {
					output.add(word);
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
	        }
	    }
	    return output;
	}

}
