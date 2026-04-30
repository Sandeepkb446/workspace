package com.stringbuider;

public class EmailTemplate {

	public static void main(String[] args) {
		
		String FirstName= "Sandeep";
		String OrderNo = "8776358hsg";
		String Status= "Prosessing";
		
		StringBuilder sb = new StringBuilder(" Dear " );
		sb.append(FirstName + " , " +  "\n" );
		
		sb.append("Thank you for placing order  ->  Your OderId is :  " );
		sb.append(OrderNo + "\n");
		sb.append("Order Status  : " + Status + "\n\n");
		sb.append("Regards , "+  "\n"); 
		sb.append("Team Amazon");
		
		System.out.println(sb);
		

				
		

	}

}
