import java.sql.*;
import java.util.Scanner;

class fetch {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Roll Number: ");
        int rollNo = scanner.nextInt();
        
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:xe", "system", "anurag"
            );
            System.out.println("Connected to Oracle Database");
            
            Statement stmt = con.createStatement();
            String query = "SELECT * FROM stud1 WHERE Roll = " + rollNo;  // Concatenation used
            
            ResultSet rs = stmt.executeQuery(query);
            
            if (rs.next()) {
                System.out.println("Roll: " + rs.getInt("Roll"));
                System.out.println("Name: " + rs.getString("Name"));
                System.out.println("Marks: " + rs.getInt("Marks"));
            } else {
                System.out.println("No record found for Roll Number: " + rollNo);
            }
            
            rs.close();
            stmt.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
}
