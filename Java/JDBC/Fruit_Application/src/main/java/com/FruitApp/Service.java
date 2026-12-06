package com.FruitApp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Service {

	private static String url = "jdbc:postgresql://localhost:5432/College";
	private static String usn = "postgres";
	private static String pwd = "123";
	static Scanner scn = new Scanner(System.in);
	
	public void insertData(Fruit f) throws ClassNotFoundException, SQLException {
		
	
	Class.forName("org.postgresql.Driver");
	Connection conn = DriverManager.getConnection(url,usn,pwd);
	String sql="INSERT INTO bag(name,taste)  VALUES(?,?)";
	PreparedStatement ps = conn.prepareStatement(sql);
	
	ps.setString(1, f.name);
	ps.setString(2, f.taste);
	
	ps.executeUpdate();
	
	ps.close();
	conn.close();
	
	}
	
}
