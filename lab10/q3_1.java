import java.sql.*;
import java.util.*;
class update{
    public static void main(String args[]) throws Exception{
        Class.forName("oracle.jdbc.driver.OracleDriver");
        Connection con=DriverManager.getConnection(
        "jdbc:oracle:thin:@localhost:1521:xe","system","anurag");
        System.out.println("Connected to Oracle Database");
        Statement st=con.createStatement();
        st.executeUpdate("UPDATE stud1 SET marks=82 WHERE Roll=2206242");
        System.out.println("Record Updated");
        st.close();
        con.close();
    }
}
