package com.set;
import java.util.HashSet;
import java.util.Set;

public class Account {
	
		public String name ;
		public String ifsc ;
		public String address ;

	public Account(String name, String ifsc, String address) {
		
			this.name = name;
			this.ifsc = ifsc;
			this.address = address;
		}
	
	public boolean equals(Object o) {
		Account acc = (Account) o;
		return this.name.equals(acc.name) && this.ifsc.equals(acc.ifsc) && this.address.equals(acc.address);
	}
	
	public int hashCode() {
		return 12345678;
	}
	
	public static void main(String[] args) {
		
		Set<Account > set = new HashSet<Account>();
		
		Account acc1 = new Account("Sandeep" , "HDFC1234", "Blr");
		Account acc2 = new Account("Sandeep" , "HDFC1234", "Blr");
		
		System.out.println(acc1.hashCode() + " "  + acc2.hashCode());
		set.add(acc1);
		set.add(acc2);
		
		System.out.println(set);
		System.out.println(acc1.hashCode() + " " + acc2.hashCode());
		
	}

}
