import java.sql.*;

class createtable {
	public static void main(String args[]) throws Exception {
		Class.forName("oracle.jdbc.driver.OracleDriver");
		Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "System", "anurag");
		System.out.println("Connected to Oracle Database");
		Statement st = con.createStatement();
		st.execute("create table stud1(roll number(7), Name Varchar(30), marks number(3))");
		System.out.println("Table created");
		st.close();
		con.close();
	}
}