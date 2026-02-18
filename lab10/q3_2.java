import java.sql.*;
import java.util.*;
class delete{
    public static void main(String args[]) throws Exception{
        Class.forName("oracle.jdbc.driver.OracleDriver");
        Connection con=DriverManager.getConnection(
        "jdbc:oracle:thin:@localhost:1521:xe","system","anurag");
        System.out.println("Connected to Oracle Database");
        Statement st=con.createStatement();
        st.executeUpdate("DELETE FROM stud1 WHERE Roll=2205230");
        System.out.println("Record Updated");
        st.close();
        con.close();
    }
}
