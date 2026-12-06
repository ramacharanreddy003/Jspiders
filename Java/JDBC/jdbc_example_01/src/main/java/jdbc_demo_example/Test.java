package jdbc_demo_example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Test {
	
	private static String url="jdbc:postgresql://localhost:5432/College";
	private static String usn="postgres";
	private static String pwd="123";

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("org.postgresql.Driver");
		
		Connection con= DriverManager.getConnection("jdbc:postgresql://localhost:5432/College", "postgres", "123");
		
		Statement stm = con.createStatement();
//		String sql = "INSERT INTO STUDENT(sid,sname,gender,course,mobile) VALUES(53837,'Shyam','Male','Data Science',9873645273)";
//		int n=stm.executeUpdate(sql);
		//String sql="SELECT *from STUDENT";
		
		String sql="DELETE FROM STUDENT WHERE sid=989";
		int n=stm.executeUpdate(sql);

       // ResultSet rs = stm.executeQuery(sql);
        
//        while (rs.next()) {
//
//            System.out.println("Student ID: " + rs.getInt("sid"));
//            System.out.println("Student Name: " + rs.getString("sname"));
//            System.out.println("Gender: " + rs.getString("gender"));
//            System.out.println("Course: " + rs.getString("course"));
//            System.out.println("Mobile: " + rs.getLong("mobile"));
//
//            System.out.println("----------------------");
//        }
		
		if(n>0) {
			System.out.println("Data inserted");
		}else {
			System.out.println("Data not saved");
		}
		stm.close();
		con.close();
		
		
		//insert 3 to 4 records
		
	}

}
