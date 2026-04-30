package com.sandeep.jdbc_transaction;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class App 
{
    public static void main( String[] args )
    {
        try {
			jdbcTxn();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
    
    public static void jdbcTxn() throws ClassNotFoundException, SQLException {
    	Class.forName("com.mysql.cj.jdbc.Driver");
    	Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/USER","root","2001");
    	con.setAutoCommit(false);
    	String orderUpdate = "update orders set status=? where oid=?";
    	
    	PreparedStatement ps = con.prepareStatement(orderUpdate);
    	ps.setString( 1,"placed");
    	ps.setInt(2, 30);
    	
    	int recordsUpd = ps.executeUpdate();
    	if (recordsUpd > 0) {
    		System.out.println("Order has been updated to  placed status");
    	}
    	String paymentUpdate = "update payment set status= ? where pid =?";
    	ps = con.prepareStatement(paymentUpdate);
    	ps.setString(1, "completed");
    	ps.setInt(2, 3);
    	
    	recordsUpd = ps.executeUpdate();
    	
    	if (recordsUpd > 0) {
    		System.out.println("Payment is successful");
    		ps = con.prepareStatement(orderUpdate);
    		ps.setString(1, "success");
    		ps.setInt(2, 30);
    		recordsUpd= ps.executeUpdate(); //3 
    		if (recordsUpd >0) {
    			System.out.println("order has been updated to succesful status");
    		}
    		
    	}
    	
    	con.commit();
    	
    	
    	
    	
    	
    			
    }
}
