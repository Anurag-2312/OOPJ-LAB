package General;

public class Employee {
    protected int empId;  
    private String empName;
	
public Employee(int empId, String empName) {
        this.empId = empId;
        this.empName = empName;
    }
public double earnings(double basicSalary) {
        double DA = 0.80 * basicSalary;  
        double HRA = 0.15 * basicSalary; 
        return basicSalary + DA + HRA; 
    }
public String getEmpName() {
        return empName;
    }
public int getEmpId() {
        return empId;
    }
}
