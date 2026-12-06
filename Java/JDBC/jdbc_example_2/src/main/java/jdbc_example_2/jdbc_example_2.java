package jdbc_example_2;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class jdbc_example_2 {

	private static String url = "jdbc:postgresql://localhost:5432/College";

	private static String usn = "postgre";

	private static String pswd = "123";

	public static void main(String[] args) throws ClassNotFoundException, SQLException {

		Class.forName("org.postgresql.Driver");

		Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/College", "postgres", "123");

		Statement stm = conn.createStatement();

		Scanner scn = new Scanner(System.in);
		System.out.println("Enter no of records ");
		int count = scn.nextInt();

		for (int i = 1; i <= count; i++) {
			System.out.println("Enter student Id ");
			int sid = scn.nextInt();
			
			scn.nextLine();

			System.out.println("Enter student name ");
			String sname = scn.nextLine();

			System.out.println("Enter gender ");
			String gender = scn.nextLine();

			System.out.println("Enter course name ");
			String course = scn.nextLine();

			System.out.println("Enter mobile number ");
			long mobile = scn.nextLong();

			String sql = "INSERT INTO STUDENT(sid,sname,gender,course,mobile) VALUES(" + sid + ",'" + sname + "','"
					+ gender + "','" + course + "'," + mobile + ")";
			
			//System.out.println(sql);
			int n=stm.executeUpdate(sql);
			
			if(n>0) {
				System.out.println("Record inserted successfully");
			}else {
				System.out.println("Record not inserted");
			}
			
		}
		//stm.close();
		conn.close();
		scn.close();
		
	}

}
