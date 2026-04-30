package com.list;

import java.util.LinkedList;

class Products {
	
	public int id;
	public String name;
	public int price;
	
	public Products(int id, String name, int price) {
		this.id = id;
		this.name = name;
		this.price = price;
	}
}

public class ProductsList {

	public static void main(String[] args) {
		Products p1 = new Products(1, "Mobile", 12000);
		Products p2 = new Products(2, "TV", 10000);
		Products p3 = new Products(3, "Ac", 22000);
		
		
		LinkedList<Products> pdList =new  LinkedList<Products>();
		pdList.add(p1);
		pdList.add(p2);
		pdList.add(p3);
		
		for (Products products : pdList) {
			System.out.println(" Product ID : " +  products.id+ "  Name : " + products.name+ "   Price : " + products.price);
		}
	}

}
