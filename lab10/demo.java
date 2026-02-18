import java.sql.*;

class CreateTable {
	public static void main(String args[]) throws Exception {
		Class.forName("oracle.jdbc.driver.OracleDriver");
		Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "System", "anurag");
		System.out.println("Connected to Oracle Database");
		Statement st = con.createStatement();
		st.execute("create table stud(roll number(7), cgpa number(4,2), age number(2))");
		System.out.println("Table created");
		st.close();
		con.close();
	}
}