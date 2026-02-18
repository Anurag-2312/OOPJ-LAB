import General.Employee;
import Marketing.Sales;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

     System.out.print("Enter the employee id: ");
     int empId = sc.nextInt();
     sc.nextLine();
     System.out.print("Enter the employee name: ");
     String empName = sc.nextLine();
        
     Employee emp = new Sales(empId, empName);
        
     System.out.print("Enter the basic salary: ");
     double basicSalary = sc.nextDouble();
        
    double totalEarnings = emp.earnings(basicSalary);
        
     Sales salesEmp = (Sales) emp;  
        double travellingAllowance = salesEmp.tallowance(totalEarnings);
        
    System.out.println("The emp id of the employee is " + emp.getEmpId());
    System.out.println("The total earning is " + totalEarnings);
    System.out.println("The travelling allowance is " + travellingAllowance);
    }
}
