package com.sandeep.jdbc_prepared_st;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class App 
{
    public static void main( String[] args )
    {
      try {
		crudWithPreparedSt();
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
    }
    public static void crudWithPreparedSt() throws SQLException, ClassNotFoundException {
    	Class.forName("com.mysql.cj.jdbc.Driver");
    	Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/USER", "root", "2001");
    	
//    	String query = "select name from employee where department= ? and name like ? " ; 
//    	PreparedStatement ps = con.prepareStatement(query);
//    	ps.setString(1, "hr");
//    	ps.setString(2, "r%");
//    	ResultSet rs = ps.executeQuery();
//    	while(rs.next()) {
//    		String Name = rs.getString(1);
//    		System.out.println(Name );
//    	}
//    	con.setAutoCommit(false);
    	String insertQuery = "insert into orders(item,status) values ( ? , ? )" ;
    	PreparedStatement ps = con.prepareStatement(insertQuery);    //faster as compare to statement
    	
    	for (int i = 1; i < 10; i++) {
			ps.setString(1, "Vivo");
			ps.setString(2, "paid");
			ps.addBatch();
		}
    	int[] records = ps.executeBatch();
    	//con.commit();
    	System.out.println("Record inserted : " + records.length);
    	
    	
    	
    	
    }
}
