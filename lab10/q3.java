import java.sql.*;

class insert {
	public static void main(String args[]) throws Exception {
		Class.forName("oracle.jdbc.driver.OracleDriver");
		Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "System", "anurag");
		System.out.println("Connected to Oracle Database");
		Statement st = con.createStatement();
		st.execute("INSERT INTO stud1 VALUES(2205123,'Rakesh yadav',76)");
		st.execute("INSERT INTO stud1 VALUES(2205230,'Sanjiv kumar',82)");
		st.execute("INSERT INTO stud1 VALUES(2206345,'Pranab dutta',73)");
		st.execute("INSERT INTO stud1 VALUES(2206242,'ashish mukherjee',78)");
		st.execute("INSERT INTO stud1 VALUES(2205542,'suman singh',85)");
		System.out.println("Table created");
		st.close();
		con.close();
	}
}