package com.product;

public class FindInvalidProduct {

	public static void main(String[] args) {
		String products[] = {"apple","f","samsung","b","v"};
		
		for (int i = 0; i < products.length; i++) {
			
			if(products[i].length() < 2) {
				System.out.println( products[i] + "   is not a valid Product");
				break;
			}
			else {
				System.out.println(products[i] + " is a  Valid product");
				
			}
			
		}

	}

}

