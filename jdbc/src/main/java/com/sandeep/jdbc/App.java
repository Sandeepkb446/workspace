package com.sandeep.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class App 
{
    public static void main( String[] args )
    {
        try {
			jdbcCode();
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
    
  static  void jdbcCode() throws SQLException, ClassNotFoundException {
    	Class.forName("com.mysql.cj.jdbc.Driver");
    	Connection con =  DriverManager.getConnection("jdbc:mysql://localhost:3306/USER","root","2001");
    	
    	Statement  st = con.createStatement();
    	ResultSet rs = st.executeQuery("select * from employee limit 3");
    	
    	while (rs.next()) {
    		String department = rs.getString(1);
    		String email = rs.getString(2);
    		String name = rs.getString(3);
    		String phone = rs.getString(4);
    		int empid = rs.getInt(5);
    		int deptid = rs.getInt(6);
    		System.out.println("Dept  : " + department +" Email  : " +  email+ " Name : " + name +" Ph : " +  phone+ " Eid :"  + empid+ " Did" + deptid);
    		
    		
    	}
    	
    	
    }
}
